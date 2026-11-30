// default package

import android.app.Activity;
import android.content.ComponentName;
import android.content.ContentProviderClient;
import android.content.Context;
import android.database.Cursor;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.RemoteException;
import android.text.Editable;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.Switch;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.ProfileStoriesView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ui4 implements xs7, po4, r9, xk5, z60, b94, cz7, u30, xg4, q12, qa9, bl0, yeb, ljc {
    public final /* synthetic */ byte a;
    public Object b;

    public ui4(byte b) {
        this.a = b;
        switch (b) {
            case 11:
                this.b = new LinkedHashMap(0, 0.75f, true);
                break;
            default:
                this.b = op5.p();
                break;
        }
    }

    @Override // ljc
    public final int A() {
        y99 y99Var = (y99) this.b;
        return y99Var.m - y99Var.D();
    }

    @Override // ljc
    public final View B(int i) {
        return ((y99) this.b).q(i);
    }

    @Override // bl0
    public final float B0() {
        return -1.0f;
    }

    @Override // ljc
    public final int C(View view) {
        return y99.x(view) + ((ViewGroup.MarginLayoutParams) ((z99) view.getLayoutParams())).rightMargin;
    }

    @Override // u30
    public final void C0(long j, int i, long j2) {
        th2 th2Var = ((pn6) this.b).b1;
        Handler handler = (Handler) th2Var.b;
        if (handler != null) {
            handler.post(new l30((Object) th2Var, i, j, j2, (byte) 0));
        }
    }

    @Override // u30
    public final void D() {
        f74 f74Var = ((pn6) this.b).Y;
        if (f74Var != null) {
            f74Var.a.j0 = true;
        }
    }

    @Override // bl0
    public final float D0() {
        return -1.0f;
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x025d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean E(MotionEvent motionEvent) {
        boolean z;
        MotionEvent motionEvent2;
        MotionEvent motionEvent3;
        boolean onFling;
        qv4 qv4Var;
        boolean z2;
        pv4 pv4Var = (pv4) this.b;
        int i = pv4.w;
        qv4 qv4Var2 = pv4Var.f;
        d1 d1Var = pv4Var.e;
        int action = motionEvent.getAction();
        VelocityTracker velocityTracker = pv4Var.v;
        if (velocityTracker == null) {
            velocityTracker = VelocityTracker.obtain();
            pv4Var.v = velocityTracker;
        }
        velocityTracker.addMovement(motionEvent);
        int i2 = action & ep7.d4;
        boolean z3 = i2 == 6;
        int actionIndex = z3 ? motionEvent.getActionIndex() : -1;
        int pointerCount = motionEvent.getPointerCount();
        float f = 0.0f;
        float f2 = 0.0f;
        for (int i3 = 0; i3 < pointerCount; i3++) {
            if (actionIndex != i3) {
                f = motionEvent.getX(i3) + f;
                f2 = motionEvent.getY(i3) + f2;
            }
        }
        float f3 = z3 ? pointerCount - 1 : pointerCount;
        float f4 = f / f3;
        float f5 = f2 / f3;
        if (i2 == 0) {
            if (pv4Var.g != null && qv4Var2.a()) {
                boolean hasMessages = d1Var.hasMessages(3);
                if (hasMessages) {
                    d1Var.removeMessages(3);
                }
                MotionEvent motionEvent4 = pv4Var.m;
                if (motionEvent4 != null && (motionEvent3 = pv4Var.n) != null && hasMessages && pv4Var.l && motionEvent.getEventTime() - motionEvent3.getEventTime() <= 220) {
                    int x = ((int) motionEvent4.getX()) - ((int) motionEvent.getX());
                    int y = ((int) motionEvent4.getY()) - ((int) motionEvent.getY());
                    if ((y * y) + (x * x) < pv4Var.b) {
                        pv4Var.o = true;
                        z = pv4Var.g.onDoubleTap(pv4Var.m) | pv4Var.g.onDoubleTapEvent(motionEvent);
                        pv4Var.p = f4;
                        pv4Var.r = f4;
                        pv4Var.q = f5;
                        pv4Var.s = f5;
                        motionEvent2 = pv4Var.m;
                        if (motionEvent2 != null) {
                            motionEvent2.recycle();
                        }
                        pv4Var.m = MotionEvent.obtain(motionEvent);
                        pv4Var.k = true;
                        pv4Var.l = true;
                        pv4Var.h = true;
                        pv4Var.j = false;
                        pv4Var.i = false;
                        if (pv4Var.t) {
                            d1Var.removeMessages(2);
                            d1Var.sendEmptyMessageAtTime(2, pv4Var.m.getDownTime() + i + pv4Var.u);
                        }
                        d1Var.sendEmptyMessageAtTime(1, pv4Var.m.getDownTime() + i);
                        return z | qv4Var2.onDown(motionEvent);
                    }
                }
                d1Var.sendEmptyMessageDelayed(3, 220L);
            }
            z = false;
            pv4Var.p = f4;
            pv4Var.r = f4;
            pv4Var.q = f5;
            pv4Var.s = f5;
            motionEvent2 = pv4Var.m;
            if (motionEvent2 != null) {
            }
            pv4Var.m = MotionEvent.obtain(motionEvent);
            pv4Var.k = true;
            pv4Var.l = true;
            pv4Var.h = true;
            pv4Var.j = false;
            pv4Var.i = false;
            if (pv4Var.t) {
            }
            d1Var.sendEmptyMessageAtTime(1, pv4Var.m.getDownTime() + i);
            return z | qv4Var2.onDown(motionEvent);
        }
        if (i2 == 1) {
            pv4Var.h = false;
            MotionEvent obtain = MotionEvent.obtain(motionEvent);
            if (pv4Var.o) {
                onFling = pv4Var.g.onDoubleTapEvent(motionEvent);
            } else {
                if (pv4Var.j) {
                    d1Var.removeMessages(3);
                    pv4Var.j = false;
                } else if (pv4Var.k) {
                    boolean onSingleTapUp = qv4Var2.onSingleTapUp(motionEvent);
                    if (pv4Var.i && (qv4Var = pv4Var.g) != null) {
                        qv4Var.onSingleTapConfirmed(motionEvent);
                    }
                    onFling = onSingleTapUp;
                } else {
                    VelocityTracker velocityTracker2 = pv4Var.v;
                    int pointerId = motionEvent.getPointerId(0);
                    velocityTracker2.computeCurrentVelocity(1000, pv4Var.d);
                    float yVelocity = velocityTracker2.getYVelocity(pointerId);
                    float xVelocity = velocityTracker2.getXVelocity(pointerId);
                    if (Math.abs(yVelocity) > pv4Var.c || Math.abs(xVelocity) > pv4Var.c) {
                        onFling = qv4Var2.onFling(pv4Var.m, motionEvent, xVelocity, yVelocity);
                    }
                }
                onFling = false;
            }
            MotionEvent motionEvent5 = pv4Var.n;
            if (motionEvent5 != null) {
                motionEvent5.recycle();
            }
            pv4Var.n = obtain;
            VelocityTracker velocityTracker3 = pv4Var.v;
            if (velocityTracker3 != null) {
                velocityTracker3.recycle();
                pv4Var.v = null;
            }
            pv4Var.o = false;
            pv4Var.i = false;
            d1Var.removeMessages(1);
            d1Var.removeMessages(2);
            return onFling;
        }
        if (i2 != 2) {
            if (i2 == 3) {
                d1Var.removeMessages(1);
                d1Var.removeMessages(2);
                d1Var.removeMessages(3);
                pv4Var.v.recycle();
                pv4Var.v = null;
                pv4Var.o = false;
                pv4Var.h = false;
                pv4Var.k = false;
                pv4Var.l = false;
                pv4Var.i = false;
                if (pv4Var.j) {
                    pv4Var.j = false;
                    return false;
                }
            } else if (i2 == 5) {
                pv4Var.p = f4;
                pv4Var.r = f4;
                pv4Var.q = f5;
                pv4Var.s = f5;
                d1Var.removeMessages(1);
                d1Var.removeMessages(2);
                d1Var.removeMessages(3);
                pv4Var.o = false;
                pv4Var.k = false;
                pv4Var.l = false;
                pv4Var.i = false;
                if (pv4Var.j) {
                    pv4Var.j = false;
                    return false;
                }
            } else if (i2 == 6) {
                pv4Var.p = f4;
                pv4Var.r = f4;
                pv4Var.q = f5;
                pv4Var.s = f5;
                pv4Var.v.computeCurrentVelocity(1000, pv4Var.d);
                int actionIndex2 = motionEvent.getActionIndex();
                int pointerId2 = motionEvent.getPointerId(actionIndex2);
                float xVelocity2 = pv4Var.v.getXVelocity(pointerId2);
                float yVelocity2 = pv4Var.v.getYVelocity(pointerId2);
                for (int i4 = 0; i4 < pointerCount; i4++) {
                    if (i4 != actionIndex2) {
                        int pointerId3 = motionEvent.getPointerId(i4);
                        if ((pv4Var.v.getYVelocity(pointerId3) * yVelocity2) + (pv4Var.v.getXVelocity(pointerId3) * xVelocity2) < 0.0f) {
                            pv4Var.v.clear();
                            return false;
                        }
                    }
                }
            }
        } else if (!pv4Var.j) {
            float f6 = pv4Var.p - f4;
            float f7 = pv4Var.q - f5;
            if (pv4Var.o) {
                return pv4Var.g.onDoubleTapEvent(motionEvent);
            }
            if (pv4Var.k) {
                int i5 = (int) (f4 - pv4Var.r);
                int i6 = (int) (f5 - pv4Var.s);
                int i7 = (i6 * i6) + (i5 * i5);
                if (i7 > pv4Var.a) {
                    z2 = qv4Var2.onScroll(pv4Var.m, motionEvent, f6, f7);
                    pv4Var.p = f4;
                    pv4Var.q = f5;
                    pv4Var.k = false;
                    d1Var.removeMessages(3);
                    d1Var.removeMessages(1);
                    d1Var.removeMessages(2);
                } else {
                    z2 = false;
                }
                if (i7 > pv4Var.a) {
                    pv4Var.l = false;
                }
                return z2;
            }
            if (Math.abs(f6) >= 1.0f || Math.abs(f7) >= 1.0f) {
                boolean onScroll = qv4Var2.onScroll(pv4Var.m, motionEvent, f6, f7);
                pv4Var.p = f4;
                pv4Var.q = f5;
                return onScroll;
            }
        }
        return false;
    }

    @Override // q12
    public final boolean E0() {
        return false;
    }

    @Override // po4
    public final Cursor F(Uri uri, String[] strArr, String[] strArr2) {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.b;
        if (contentProviderClient == null) {
            return null;
        }
        try {
            return contentProviderClient.query(uri, strArr, "query = ?", strArr2, null, null);
        } catch (RemoteException e) {
            Log.w("FontsProvider", "Unable to query the content provider", e);
            return null;
        }
    }

    @Override // cz7
    public final void G(float f) {
        switch (this.a) {
            case 12:
                ge8 ge8Var = (ge8) this.b;
                y88.e(ge8Var.a).k("-1", f);
                ge8Var.e.setBrushSize(f);
                break;
            default:
                ndb ndbVar = (ndb) this.b;
                y88.e(ndbVar.p1).k(String.valueOf(w01.a.indexOf(ndbVar.y0.getCurrentBrush())), f);
                yib yibVar = ndbVar.k1;
                yibVar.c = f;
                ndbVar.D0(yibVar, null, false);
                break;
        }
    }

    @Override // z60
    public final void H(int i, int i2) {
        vd5 vd5Var = (vd5) this.b;
        vd5Var.X = i;
        gl.W3(vd5Var.b);
    }

    public final void I(na9 na9Var, u29 u29Var, u29 u29Var2) {
        int i;
        int i2;
        boolean z;
        na9 U;
        int i3;
        RecyclerView recyclerView = (RecyclerView) this.b;
        recyclerView.b.l(na9Var);
        recyclerView.h(na9Var);
        na9Var.q(false);
        ooa ooaVar = (ooa) recyclerView.d0;
        ooaVar.getClass();
        int i4 = u29Var.b;
        int i5 = u29Var.c;
        View view = na9Var.a;
        if (u29Var2 == null) {
            i2 = view.getLeft();
            i = view.getTop();
        } else {
            int i6 = u29Var2.b;
            i = u29Var2.c;
            i2 = i6;
        }
        if (na9Var.j() || (i4 == i2 && i5 == i)) {
            int i7 = na9Var.h;
            int i8 = -1;
            if (i7 != -1) {
                for (int i9 = 0; i9 < recyclerView.getChildCount(); i9++) {
                    View childAt = recyclerView.getChildAt(i9);
                    if (childAt != null && (U = recyclerView.U(childAt)) != null && !U.j() && (i3 = U.h) >= 0 && i3 < i7 && i3 > i8) {
                        i8 = i3;
                    }
                }
            }
            na9Var.i = (na9Var.h - i8) + (i8 * 1000);
            ooaVar.s(na9Var, u29Var);
            z = true;
        } else {
            view.layout(i2, i, view.getWidth() + i2, view.getHeight() + i);
            z = ooaVar.r(na9Var, u29Var, i4, i5, i2, i);
        }
        if (z) {
            recyclerView.p0();
        }
    }

    public final byte J() {
        int read = ((j51) this.b).read();
        if (read >= 0) {
            return (byte) read;
        }
        throw new EOFException();
    }

    public final int K() {
        return ((J() & 255) << 24) | ((J() & 255) << 16) | ((J() & 255) << 8) | (J() & 255);
    }

    public final int L() {
        return ((J() & Byte.MAX_VALUE) << 21) | ((J() & Byte.MAX_VALUE) << 14) | ((J() & Byte.MAX_VALUE) << 7) | (J() & Byte.MAX_VALUE);
    }

    @Override // u30
    public final void M(og5 og5Var) {
        th2 th2Var = ((pn6) this.b).b1;
        Handler handler = (Handler) th2Var.b;
        if (handler != null) {
            handler.post(new m30(th2Var, og5Var, (byte) 1));
        }
    }

    public final void O(long j) {
        long j2 = 0;
        while (j2 < j) {
            long skip = ((j51) this.b).skip(j - j2);
            if (skip <= 0) {
                throw new EOFException();
            }
            j2 += skip;
        }
    }

    @Override // q12
    public final void O0(vq0 vq0Var) {
        vq0Var.run();
    }

    public final void P(na9 na9Var) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        y99 y99Var = recyclerView.y;
        View view = na9Var.a;
        wh2 wh2Var = recyclerView.b;
        vy6 vy6Var = y99Var.a;
        r29 r29Var = (r29) vy6Var.b;
        int indexOfChild = ((RecyclerView) r29Var.b).indexOfChild(view);
        if (indexOfChild >= 0) {
            if (((hh2) vy6Var.c).y(indexOfChild)) {
                vy6Var.A0(view);
            }
            r29Var.N(indexOfChild);
        }
        wh2Var.h(view);
    }

    @Override // bl0
    public final int Q1() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        ol0 ol0Var = profileActivity.M5;
        return pqb.p1(profileActivity.e2(), ol0Var.a(ol0Var.e));
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x003b, code lost:
    
        if (r2 == 1) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0040, code lost:
    
        if (r2 == 3) goto L18;
     */
    @Override // xs7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void S0(Object obj) {
        Integer num = (Integer) obj;
        xi4 xi4Var = (xi4) this.b;
        Handler handler = xi4Var.B0;
        i04 i04Var = xi4Var.C0;
        handler.removeCallbacks(i04Var);
        int intValue = num.intValue();
        if (xi4Var.G0 != null) {
            int i = xi4Var.D0.w;
            Context n = xi4Var.n();
            Drawable drawable = null;
            if (n == null) {
                Log.w("FingerprintFragment", "Unable to get asset. Context is null.");
            } else {
                int i2 = R.drawable.fingerprint_dialog_fp_icon;
                if (i != 0 || intValue != 1) {
                    if (i == 1 && intValue == 2) {
                        i2 = R.drawable.fingerprint_dialog_error;
                    } else {
                        if (i == 2) {
                        }
                        if (i == 1) {
                        }
                    }
                }
                drawable = n.getDrawable(i2);
            }
            if (drawable != null) {
                xi4Var.G0.setImageDrawable(drawable);
                if ((i != 0 || intValue != 1) && ((i == 1 && intValue == 2) || (i == 2 && intValue == 1))) {
                    vi4.a(drawable);
                }
                xi4Var.D0.w = intValue;
            }
        }
        int intValue2 = num.intValue();
        TextView textView = xi4Var.H0;
        if (textView != null) {
            textView.setTextColor(intValue2 == 2 ? xi4Var.E0 : xi4Var.F0);
        }
        handler.postDelayed(i04Var, 2000L);
    }

    @Override // q12
    public final void V() {
        gl.u1(((z28) this.b).fragmentView.findFocus());
    }

    @Override // bl0
    public final int X() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        ol0 ol0Var = profileActivity.M5;
        return en2.f(profileActivity.e2(), 553648127, ol0Var.a(ol0Var.c));
    }

    @Override // u30
    public final void Z() {
        ((pn6) this.b).u();
    }

    @Override // xg4
    public final boolean b() {
        return !((zn7) this.b).M;
    }

    @Override // ljc
    public final int c(View view) {
        return y99.w(view) - ((ViewGroup.MarginLayoutParams) ((z99) view.getLayoutParams())).leftMargin;
    }

    @Override // po4
    public final void close() {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.b;
        if (contentProviderClient != null) {
            contentProviderClient.release();
        }
    }

    @Override // u30
    public final void d(int i) {
        kj6 kj6Var;
        pn6 pn6Var = (pn6) this.b;
        if (Build.VERSION.SDK_INT >= 35 && (kj6Var = pn6Var.d1) != null) {
            kj6Var.d(i);
        }
        th2 th2Var = pn6Var.b1;
        Handler handler = (Handler) th2Var.b;
        if (handler != null) {
            handler.post(new yd((Object) th2Var, i, (byte) 4));
        }
    }

    @Override // z60
    public final void dismiss() {
        ((vd5) this.b).x.d(true);
    }

    @Override // xg4
    public final void e() {
        ((zn7) this.b).v();
    }

    @Override // xg4
    public final boolean g(ah4 ah4Var) {
        return false;
    }

    @Override // cz7
    public final float get() {
        switch (this.a) {
            case 12:
                ge8 ge8Var = (ge8) this.b;
                w01 currentBrush = ge8Var.e.getCurrentBrush();
                int i = ge8Var.a;
                return currentBrush == null ? y88.e(i).i : y88.e(i).f("-1", currentBrush.c());
            default:
                ndb ndbVar = (ndb) this.b;
                w01 currentBrush2 = ndbVar.y0.getCurrentBrush();
                int i2 = ndbVar.p1;
                return currentBrush2 == null ? y88.e(i2).i : y88.e(i2).f(String.valueOf(w01.a.indexOf(currentBrush2)), currentBrush2.c());
        }
    }

    @Override // u30
    public final void h(boolean z) {
        th2 th2Var = ((pn6) this.b).b1;
        Handler handler = (Handler) th2Var.b;
        if (handler != null) {
            handler.post(new odc((byte) 3, th2Var, z));
        }
    }

    @Override // u30
    public final void h0(Exception exc) {
        bid.d("MediaCodecAudioRenderer", "Audio sink error", exc);
        th2 th2Var = ((pn6) this.b).b1;
        Handler handler = (Handler) th2Var.b;
        if (handler != null) {
            handler.post(new j30(th2Var, exc, (byte) 1));
        }
    }

    @Override // xg4
    public final boolean i() {
        return false;
    }

    @Override // yeb
    public final boolean j(long j, int i, int i2, int i3, zeb zebVar) {
        ImageReceiver imageReceiver;
        ox8 ox8Var;
        ox8 ox8Var2;
        zebVar.b = null;
        zebVar.c = null;
        qs8 qs8Var = (qs8) this.b;
        ns8 ns8Var = qs8Var.h;
        ArrayList arrayList = qs8Var.x;
        if (qs8Var.O < 0.2f) {
            zebVar.b = ns8Var.getImageReceiver();
            zebVar.c = null;
            zebVar.a = ns8Var;
            zebVar.h = 0.0f;
            zebVar.i = gl.q.y;
            zebVar.g = (View) qs8Var.getParent();
            zebVar.d = qs8Var.E;
            zebVar.n = true;
            return true;
        }
        int i4 = 0;
        while (true) {
            if (i4 >= arrayList.size()) {
                imageReceiver = null;
                ox8Var = null;
                ox8Var2 = null;
                break;
            }
            ox8 ox8Var3 = (ox8) arrayList.get(i4);
            if (ox8Var3.e < 1.0f || ox8Var3.a != i2) {
                i4++;
            } else {
                int i5 = i4 - 1;
                int i6 = i4 - 2;
                ox8 d = ProfileStoriesView.d(i5 >= 0 ? (ox8) arrayList.get(i5) : null, i6 >= 0 ? (ox8) arrayList.get(i6) : null, ox8Var3);
                imageReceiver = ox8Var3.b;
                ox8Var2 = d;
                ox8Var = ox8Var3;
            }
        }
        if (imageReceiver == null) {
            return false;
        }
        zebVar.c = imageReceiver;
        zebVar.b = null;
        zebVar.a = qs8Var;
        zebVar.h = 0.0f;
        zebVar.i = gl.q.y;
        zebVar.g = (View) qs8Var.getParent();
        if (ox8Var == null || ox8Var2 == null) {
            zebVar.f = null;
            return true;
        }
        zebVar.f = new wg(this, new RectF(ox8Var.m), ox8Var, new RectF(ox8Var2.m), ox8Var2);
        return true;
    }

    @Override // r9
    public final void k(Object obj) {
        q9 q9Var = (q9) obj;
        hr4 hr4Var = (hr4) this.b;
        dr4 dr4Var = (dr4) hr4Var.F.pollLast();
        if (dr4Var == null) {
            Log.w("FragmentManager", "No Activities were started for result for " + this);
            return;
        }
        String str = dr4Var.a;
        int i = dr4Var.b;
        eq4 p = hr4Var.c.p(str);
        if (p != null) {
            p.x(i, q9Var.a, q9Var.b);
            return;
        }
        Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str);
    }

    @Override // u30
    public final void l0() {
        ((pn6) this.b).l1 = true;
    }

    @Override // ljc
    public final int m() {
        return ((y99) this.b).C();
    }

    @Override // bl0
    public final int m0() {
        return 0;
    }

    @Override // bl0
    public final float m1() {
        return 0.0f;
    }

    @Override // u30
    public final void n(long j) {
        pn6 pn6Var = (pn6) this.b;
        pn6Var.o1 = true;
        th2 th2Var = pn6Var.b1;
        Handler handler = (Handler) th2Var.b;
        if (handler != null) {
            handler.post(new jt((Object) th2Var, j, (byte) 2));
        }
    }

    @Override // qa9
    public final void n0(View view, boolean z) {
        if (z == ((jb8) this.b).Y && (view instanceof ba8)) {
            ba8 ba8Var = (ba8) view;
            ba8Var.y.c(ba8Var);
        }
    }

    @Override // q12
    public final boolean o() {
        return false;
    }

    @Override // bl0
    public final int o1() {
        return 0;
    }

    @Override // xg4
    public final int q(int i) {
        return 0;
    }

    @Override // qa9
    public final void r(boolean z) {
        vl5 vl5Var;
        jb8 jb8Var = (jb8) this.b;
        jb8Var.X = z ? (byte) 1 : (byte) 0;
        if (z) {
            vl5Var = ((e) jb8Var).parentLayout;
            vl5Var.getView().requestDisallowInterceptTouchEvent(true);
        }
        jb8Var.L.h1(true);
    }

    @Override // xg4
    public final void s(yg4 yg4Var, boolean z) {
        kr1 kr1Var = ((zn7) this.b).w;
        if (kr1Var != null) {
            kr1Var.F(yg4Var.a);
        }
    }

    @Override // qa9
    public final boolean s0(int i) {
        jb8 jb8Var = (jb8) this.b;
        hp6 hp6Var = jb8Var.K;
        return jb8Var.b.containsKey(hp6Var != null ? Integer.valueOf(((rp6) hp6Var.e.get(i)).C) : ((vp6) jb8Var.f.get(i)).B);
    }

    @Override // b94
    public final void t(int i, float f, float f2, c94 c94Var) {
        ((e86) this.b).h(f);
    }

    public final String toString() {
        switch (this.a) {
            case 8:
                pfb pfbVar = pfb.e;
                StringBuffer stringBuffer = new StringBuffer("execution(");
                stringBuffer.append(((ha) this.b).m());
                stringBuffer.append(")");
                return stringBuffer.toString();
            case 15:
                return "ProviderMetadata{ componentName=" + ((ComponentName) this.b).flattenToShortString() + " }";
            default:
                return super.toString();
        }
    }

    @Override // u30
    public final void u(og5 og5Var) {
        th2 th2Var = ((pn6) this.b).b1;
        Handler handler = (Handler) th2Var.b;
        if (handler != null) {
            handler.post(new m30(th2Var, og5Var, (byte) 0));
        }
    }

    public final void v() {
        vc9 vc9Var = ((xc9) this.b).d;
        if (vc9Var != null) {
            uc9 uc9Var = vc9Var.s;
            if (uc9Var != null) {
                vc9Var.cancelRunnable(uc9Var);
                vc9Var.s = null;
            }
            uc9 uc9Var2 = new uc9(vc9Var, (byte) 2);
            vc9Var.s = uc9Var2;
            vc9Var.postRunnable(uc9Var2, 1L);
        }
    }

    @Override // b94
    public final void v0(float f, int i) {
        ((e86) this.b).h(f);
    }

    @Override // qa9
    public final boolean w(int i) {
        return ((jb8) this.b).M.d(i) == 0;
    }

    @Override // u30
    public final void w0() {
        f74 f74Var = ((pn6) this.b).Y;
        if (f74Var != null) {
            f74Var.a();
        }
    }

    @Override // yeb
    public final void x(long j, int i, v78 v78Var) {
        qs8 qs8Var = (qs8) this.b;
        int i2 = ProfileStoriesView.t0;
        qs8Var.f(true, false);
        v78Var.run();
    }

    @Override // bl0
    public final int x0() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        ol0 ol0Var = profileActivity.M5;
        return en2.f(profileActivity.e2(), 352321535, ol0Var.a(ol0Var.d));
    }

    @Override // bl0
    public final int x1() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        ol0 ol0Var = profileActivity.M5;
        return pqb.p1(profileActivity.e2(), ol0Var.a(ol0Var.b));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0355, code lost:
    
        if (r7.equals("HOME") == false) goto L167;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [android.view.ViewGroup, android.widget.LinearLayout] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ViewGroup y(Activity activity, int i) {
        boolean z;
        String str;
        n98 n98Var;
        fl flVar;
        int i2;
        String str2;
        p98 p98Var = (p98) this.b;
        ArrayList arrayList = p98Var.F1;
        ArrayList arrayList2 = p98Var.G1;
        boolean z2 = i != 0;
        if (z2) {
            n98 n98Var2 = new n98(activity);
            TextView textView = new TextView(activity);
            n98Var2.a = textView;
            int i3 = pqb.G6;
            int i4 = p98.I1;
            kqb kqbVar = p98Var.J0;
            boolean z3 = p98Var.D1;
            nrb.X(textView, i3, kqbVar);
            textView.setTextSize(1, 16.0f);
            textView.setSingleLine(false);
            textView.setGravity((sc6.a0 ? 5 : 3) | 48);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            boolean z4 = sc6.a0;
            n98Var2.addView(textView, que.d(-1, -1.0f, (z4 ? 5 : 3) | 48, z4 ? z3 ? 17 : 64 : 72.0f, 10.0f, z4 ? 72.0f : z3 ? 17 : 64, 0.0f));
            TextView textView2 = new TextView(activity);
            n98Var2.b = textView2;
            nrb.X(textView2, pqb.z6, p98Var.J0);
            km8.w(textView2, 1, 13.0f, 1, 1);
            textView2.setSingleLine(true);
            textView2.setGravity(sc6.a0 ? 5 : 3);
            boolean z5 = sc6.a0;
            n98Var2.addView(textView2, que.d(-2, -2.0f, z5 ? 5 : 3, z5 ? z3 ? 17 : 64 : 72.0f, 35.0f, z5 ? 72.0f : z3 ? 17 : 64, 0.0f));
            ImageView imageView = new ImageView(activity);
            n98Var2.c = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            nrb.s(imageView, pqb.m6, p98Var.J0, PorterDuff.Mode.MULTIPLY);
            boolean z6 = sc6.a0;
            n98Var2.addView(imageView, que.d(-2, -2.0f, (z6 ? 5 : 3) | 48, z6 ? 0.0f : 20.0f, 20.0f, z6 ? 20.0f : 0.0f, 0.0f));
            n98Var = n98Var2;
            if (!z3) {
                Switch r8 = new Switch(activity, null);
                n98Var2.d = r8;
                int i5 = pqb.M6;
                int i6 = pqb.N6;
                int i7 = pqb.d6;
                r8.d(i5, i6, i7, i7);
                n98Var2.addView(r8, que.d(37, 40.0f, (sc6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
                n98Var = n98Var2;
            }
        } else {
            ?? o98Var = new o98(activity);
            o98Var.setOrientation(1);
            TLRPC.TL_userContact_old2 tL_userContact_old2 = p98Var.H1;
            if (arrayList2.size() == 1 && arrayList.size() == 0) {
                str = ((fl) arrayList2.get(0)).c(true);
                z = false;
            } else {
                TLRPC.UserStatus userStatus = tL_userContact_old2.status;
                if (userStatus == null || userStatus.expires == 0) {
                    z = true;
                    str = null;
                } else {
                    str = sc6.d0(p98Var.a, tL_userContact_old2, null, null);
                    z = true;
                }
            }
            rb0 rb0Var = new rb0((kqb) null);
            rb0Var.s(gl.M(30.0f));
            rb0Var.q(tL_userContact_old2);
            de0 de0Var = new de0(activity);
            de0Var.setRoundRadius(gl.M(40.0f));
            de0Var.g(tL_userContact_old2, rb0Var);
            o98Var.addView(de0Var, que.t(80, 80, 49, 0, 32, 0, 0));
            TextView textView3 = new TextView(activity);
            km8.v(textView3, 1, 17.0f);
            nrb.X(textView3, pqb.j5, p98Var.J0);
            textView3.setSingleLine(true);
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            textView3.setEllipsize(truncateAt);
            textView3.setText(uv2.m(0, tL_userContact_old2.first_name, tL_userContact_old2.last_name));
            o98Var.addView(textView3, que.t(-2, -2, 49, 10, 10, 10, str != null ? 0 : 27));
            n98Var = o98Var;
            if (str != null) {
                TextView textView4 = new TextView(activity);
                textView4.setTextSize(1, 14.0f);
                nrb.X(textView4, pqb.r5, p98Var.J0);
                textView4.setSingleLine(true);
                textView4.setEllipsize(truncateAt);
                textView4.setText(str);
                o98Var.addView(textView4, que.t(-2, -2, 49, 10, 3, 10, z ? 27 : 11));
                n98Var = o98Var;
            }
        }
        if (z2) {
            n98 n98Var3 = n98Var;
            int i8 = p98Var.z1;
            char c = 2;
            if (i < i8 || i >= p98Var.A1) {
                flVar = (fl) arrayList.get(i - p98Var.B1);
                int i9 = flVar.c;
                if (i9 == 1) {
                    i2 = R.drawable.msg_mention;
                } else if (i9 == 2) {
                    i2 = R.drawable.msg_location;
                } else if (i9 == 3) {
                    i2 = R.drawable.msg_link;
                } else {
                    if (i9 != 4) {
                        if (i9 == 5) {
                            i2 = R.drawable.msg_calendar2;
                        } else if (i9 == 6) {
                            i2 = "ORG".equalsIgnoreCase(flVar.a(true)) ? R.drawable.msg_work : R.drawable.msg_jobtitle;
                        }
                    }
                    i2 = R.drawable.msg_info;
                }
            } else {
                flVar = (fl) arrayList2.get(i - i8);
                i2 = R.drawable.msg_calls;
            }
            boolean z7 = i != p98Var.y1 - 1;
            n98Var3.a.setText(flVar.c(true));
            TextView textView5 = n98Var3.b;
            int i10 = flVar.c;
            if (i10 == 4) {
                str2 = sc6.M0(2131751744, null);
            } else if (i10 == 3) {
                str2 = sc6.M0(2131751738, null);
            } else if (i10 == 5) {
                str2 = sc6.M0(2131751760, null);
            } else if (i10 == 6) {
                str2 = "ORG".equalsIgnoreCase(flVar.a(true)) ? sc6.M0(2131751749, null) : sc6.M0(2131751748, null);
            } else {
                int indexOf = flVar.b.indexOf(58);
                if (indexOf < 0) {
                    str2 = "";
                } else {
                    String substring = flVar.b.substring(0, indexOf);
                    if (flVar.c != 20) {
                        String[] split = substring.split(";");
                        for (int i11 = 0; i11 < split.length; i11++) {
                            if (split[i11].indexOf(61) < 0) {
                                substring = split[i11];
                            }
                        }
                        if (substring.startsWith("X-")) {
                            substring = substring.substring(2);
                        }
                        switch (substring.hashCode()) {
                            case -2015525726:
                                if (substring.equals("MOBILE")) {
                                    c = 0;
                                    break;
                                }
                                c = 65535;
                                break;
                            case 2064738:
                                if (substring.equals("CELL")) {
                                    c = 1;
                                    break;
                                }
                                c = 65535;
                                break;
                            case 2223327:
                                break;
                            case 2464291:
                                if (substring.equals("PREF")) {
                                    c = 3;
                                    break;
                                }
                                c = 65535;
                                break;
                            case 2670353:
                                if (substring.equals("WORK")) {
                                    c = 4;
                                    break;
                                }
                                c = 65535;
                                break;
                            case 75532016:
                                if (substring.equals("OTHER")) {
                                    c = 5;
                                    break;
                                }
                                c = 65535;
                                break;
                            default:
                                c = 65535;
                                break;
                        }
                        switch (c) {
                            case 0:
                            case 1:
                                substring = sc6.M0(2131747010, null);
                                break;
                            case 2:
                                substring = sc6.M0(2131747012, null);
                                break;
                            case 3:
                                substring = sc6.M0(2131747011, null);
                                break;
                            case 4:
                                substring = sc6.M0(2131747000, null);
                                break;
                            case 5:
                                substring = sc6.M0(2131747001, null);
                                break;
                        }
                    } else {
                        substring = substring.substring(2).split(";")[0];
                    }
                    str2 = substring.substring(0, 1).toUpperCase() + substring.substring(1).toLowerCase();
                }
            }
            textView5.setText(str2);
            Switch r2 = n98Var3.d;
            if (r2 != null) {
                r2.c(flVar.d, false);
            }
            n98Var3.c.setImageResource(i2);
            n98Var3.e = z7;
            n98Var3.setWillNotDraw(!z7);
        }
        return n98Var;
    }

    @Override // u30
    public final void z() {
        ((pn6) this.b).n1 = true;
    }

    @Override // q12
    public final void z0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        s12 s12Var;
        z28 z28Var = (z28) this.b;
        if (z28Var.getParentActivity() == null || (s12Var = z28Var.S0) == null) {
            return;
        }
        if (i != 8) {
            if (i != 7) {
                s12Var.I(i);
                z28Var.H1(i);
                return;
            }
            s12Var.a(true);
        }
        HashMap<Object, Object> selectedPhotos = z28Var.S0.d2.getSelectedPhotos();
        ArrayList<Object> selectedPhotosOrder = z28Var.S0.d2.getSelectedPhotosOrder();
        if (selectedPhotos.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i4 = 0; i4 < selectedPhotosOrder.size(); i4++) {
            rp6 rp6Var = (rp6) selectedPhotos.get(selectedPhotosOrder.get(i4));
            daa daaVar = new daa();
            String str = rp6Var.h;
            if (str != null) {
                daaVar.c = str;
            } else {
                daaVar.c = rp6Var.I;
            }
            arrayList.add(daaVar);
            rp6Var.e();
        }
        z28Var.I1(arrayList);
    }

    @Override // z60
    public final void N() {
    }

    @Override // q12
    public final void R() {
    }

    @Override // xg4
    public final void a(float f) {
    }

    @Override // q12
    public final void e0(Object obj) {
    }

    @Override // yeb
    public final void f(boolean z) {
    }

    @Override // q12
    public final void i0(TLRPC.User user) {
    }

    @Override // xg4
    public final void l(int i) {
    }

    public /* synthetic */ ui4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ ui4(byte b, boolean z) {
        this.a = b;
    }

    public ui4(Context context, Uri uri) {
        this.a = (byte) 1;
        this.b = context.getContentResolver().acquireUnstableContentProviderClient(uri);
    }

    public ui4(Context context, qv4 qv4Var) {
        this.a = (byte) 3;
        this.b = new pv4(context, qv4Var);
    }

    @Override // xg4
    public final void p(int i, int i2) {
    }

    @Override // q12
    public final void f0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
