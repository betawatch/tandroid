// default package

import android.animation.AnimatorSet;
import android.content.ClipDescription;
import android.content.ContentProviderClient;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.SurfaceTexture;
import android.net.Uri;
import android.os.Build;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.google.android.gms.cast.MediaInfo;
import j$.util.DesugarCollections;
import java.io.IOException;
import java.io.StringWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.regex.Pattern;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class bo4 implements d4a, jq4, r9, sb6, tda, b64, yx4, qo6, a1a, nkb, kb1, ed1, oja, o7, ie8, slc, e2d, jlc {
    public final /* synthetic */ byte a;
    public final Object b;

    public bo4(Context context, m17 m17Var) {
        this.a = (byte) 16;
        l17 l17Var = ((c17) m17Var.b).c;
        DesugarCollections.synchronizedSet(new HashSet());
        if (Build.VERSION.SDK_INT >= 29) {
            this.b = new vs6(context, l17Var);
        } else {
            this.b = new us6(context, l17Var);
        }
    }

    @Override // jq4
    public final Cursor A(Uri uri, String[] strArr, String[] strArr2) {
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

    @Override // sb6
    public final void B(int i, int i2) {
        ((rc9) this.b).p(i, i2);
    }

    @Override // yx4
    public final void C() {
        qr1 qr1Var = (qr1) this.b;
        View view = qr1Var.a;
        if (view != null) {
            view.setPressed(false);
            qr1Var.a.setSelected(false);
        }
        View view2 = qr1Var.n;
        if (view2 == null || qr1Var.d) {
            return;
        }
        view2.callOnClick();
        qr1Var.d = true;
    }

    @Override // a1a
    public final boolean C1(int i) {
        return true;
    }

    @Override // oja
    public final boolean D() {
        ((nb8) this.b).K0();
        return true;
    }

    @Override // a1a
    public final zl6 D0() {
        return null;
    }

    @Override // nkb
    public final void E(byte[] bArr, int i, int i2, mkb mkbVar, kv2 kv2Var) {
        l63 a;
        c38 c38Var = (c38) this.b;
        c38Var.L(i2 + i, bArr);
        c38Var.N(i);
        ArrayList arrayList = new ArrayList();
        while (c38Var.a() > 0) {
            v2f.e("Incomplete Mp4Webvtt Top Level box header found.", c38Var.a() >= 8);
            int m = c38Var.m() - 8;
            if (c38Var.m() == 1987343459) {
                CharSequence charSequence = null;
                k63 k63Var = null;
                while (m > 0) {
                    v2f.e("Incomplete vtt cue box header found.", m >= 8);
                    int m2 = c38Var.m();
                    int m3 = c38Var.m();
                    int i3 = m2 - 8;
                    byte[] bArr2 = c38Var.a;
                    int i4 = c38Var.b;
                    String str = gic.a;
                    String str2 = new String(bArr2, i4, i3, StandardCharsets.UTF_8);
                    c38Var.O(i3);
                    m = (m - 8) - i3;
                    if (m3 == 1937011815) {
                        g6d g6dVar = new g6d();
                        h6d.e(str2, g6dVar);
                        k63Var = g6dVar.a();
                    } else if (m3 == 1885436268) {
                        charSequence = h6d.f(null, str2.trim(), Collections.EMPTY_LIST);
                    }
                }
                if (charSequence == null) {
                    charSequence = "";
                }
                if (k63Var != null) {
                    k63Var.a = charSequence;
                    k63Var.b = null;
                    a = k63Var.a();
                } else {
                    Pattern pattern = h6d.a;
                    g6d g6dVar2 = new g6d();
                    g6dVar2.c = charSequence;
                    a = g6dVar2.a().a();
                }
                arrayList.add(a);
            } else {
                c38Var.O(m);
            }
        }
        kv2Var.accept(new o63(-9223372036854775807L, -9223372036854775807L, arrayList));
    }

    @Override // e2d
    public final void F(Canvas canvas, s1d s1dVar) {
        Paint paint = (Paint) this.b;
        paint.setColor(s1dVar.j);
        paint.setAlpha(s1dVar.a);
        canvas.drawRect(s1dVar.b, paint);
    }

    @Override // ed1
    public final long G() {
        vdb vdbVar = ((rgb) this.b).f2;
        if (vdbVar == null) {
            return 0L;
        }
        return (long) (vdbVar.Z * vdbVar.h0);
    }

    @Override // ed1
    public final void H(kd1 kd1Var) {
        ((rgb) this.b).c0(kd1Var);
    }

    @Override // kb1
    public final boolean I(String str, db1 db1Var) {
        byte b = this.a;
        return false;
    }

    @Override // nkb
    public final int K() {
        return 2;
    }

    @Override // b64
    public final j64 L() {
        return ((jh8) this.b).M0;
    }

    @Override // ed1
    public final void M(long j) {
        t84 t84Var;
        chb chbVar = ((rgb) this.b).a2;
        if (chbVar != null) {
            llc llcVar = chbVar.e;
            if (llcVar == null || ((t84Var = llcVar.d) != null && t84Var.c0())) {
                chbVar.m(j);
            }
        }
    }

    @Override // ed1
    public final void N(j64 j64Var) {
        ((rgb) this.b).D0(j64Var);
    }

    public final String P(Object obj) {
        StringWriter stringWriter = new StringWriter();
        try {
            q06 q06Var = (q06) this.b;
            w06 w06Var = new w06(stringWriter, q06Var.a, q06Var.b, q06Var.c, q06Var.d);
            w06Var.h(obj);
            w06Var.j();
            w06Var.b.flush();
        } catch (IOException unused) {
        }
        return stringWriter.toString();
    }

    public final ClipDescription Q() {
        return ((bu5) this.b).getDescription();
    }

    public final void T() {
        qk5 qk5Var = (qk5) this.b;
        int i = qk5Var.I - 1;
        qk5Var.I = i;
        if (i > 0) {
            return;
        }
        int i2 = 0;
        for (pl5 pl5Var : qk5Var.K) {
            pl5Var.g();
            i2 += pl5Var.Z.a;
        }
        q7c[] q7cVarArr = new q7c[i2];
        int i3 = 0;
        for (pl5 pl5Var2 : qk5Var.K) {
            pl5Var2.g();
            int i4 = pl5Var2.Z.a;
            int i5 = 0;
            while (i5 < i4) {
                pl5Var2.g();
                q7cVarArr[i3] = pl5Var2.Z.a(i5);
                i5++;
                i3++;
            }
        }
        qk5Var.J = new r7c(q7cVarArr);
        qk5Var.H.a(qk5Var);
    }

    @Override // kb1
    public final String V() {
        byte b = this.a;
        return null;
    }

    @Override // sb6
    public final void X(int i, int i2) {
        ((rc9) this.b).q(i, i2);
    }

    @Override // a1a
    public final void X1(ArrayList arrayList) {
        o57 o57Var = (o57) this.b;
        String str = o57Var.a0;
        if (str != null) {
            o57Var.U(str, o57Var.d0, o57Var.e0, o57Var.c0, o57Var.b0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x025d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean Y(MotionEvent motionEvent) {
        boolean z;
        MotionEvent motionEvent2;
        MotionEvent motionEvent3;
        boolean onFling;
        by4 by4Var;
        boolean z2;
        ay4 ay4Var = (ay4) this.b;
        int i = ay4.w;
        by4 by4Var2 = ay4Var.f;
        d1 d1Var = ay4Var.e;
        int action = motionEvent.getAction();
        VelocityTracker velocityTracker = ay4Var.v;
        if (velocityTracker == null) {
            velocityTracker = VelocityTracker.obtain();
            ay4Var.v = velocityTracker;
        }
        velocityTracker.addMovement(motionEvent);
        int i2 = action & ds7.d4;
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
            if (ay4Var.g != null && by4Var2.a()) {
                boolean hasMessages = d1Var.hasMessages(3);
                if (hasMessages) {
                    d1Var.removeMessages(3);
                }
                MotionEvent motionEvent4 = ay4Var.m;
                if (motionEvent4 != null && (motionEvent3 = ay4Var.n) != null && hasMessages && ay4Var.l && motionEvent.getEventTime() - motionEvent3.getEventTime() <= 220) {
                    int x = ((int) motionEvent4.getX()) - ((int) motionEvent.getX());
                    int y = ((int) motionEvent4.getY()) - ((int) motionEvent.getY());
                    if ((y * y) + (x * x) < ay4Var.b) {
                        ay4Var.o = true;
                        z = ay4Var.g.onDoubleTap(ay4Var.m) | ay4Var.g.onDoubleTapEvent(motionEvent);
                        ay4Var.p = f4;
                        ay4Var.r = f4;
                        ay4Var.q = f5;
                        ay4Var.s = f5;
                        motionEvent2 = ay4Var.m;
                        if (motionEvent2 != null) {
                            motionEvent2.recycle();
                        }
                        ay4Var.m = MotionEvent.obtain(motionEvent);
                        ay4Var.k = true;
                        ay4Var.l = true;
                        ay4Var.h = true;
                        ay4Var.j = false;
                        ay4Var.i = false;
                        if (ay4Var.t) {
                            d1Var.removeMessages(2);
                            d1Var.sendEmptyMessageAtTime(2, ay4Var.m.getDownTime() + i + ay4Var.u);
                        }
                        d1Var.sendEmptyMessageAtTime(1, ay4Var.m.getDownTime() + i);
                        return z | by4Var2.onDown(motionEvent);
                    }
                }
                d1Var.sendEmptyMessageDelayed(3, 220L);
            }
            z = false;
            ay4Var.p = f4;
            ay4Var.r = f4;
            ay4Var.q = f5;
            ay4Var.s = f5;
            motionEvent2 = ay4Var.m;
            if (motionEvent2 != null) {
            }
            ay4Var.m = MotionEvent.obtain(motionEvent);
            ay4Var.k = true;
            ay4Var.l = true;
            ay4Var.h = true;
            ay4Var.j = false;
            ay4Var.i = false;
            if (ay4Var.t) {
            }
            d1Var.sendEmptyMessageAtTime(1, ay4Var.m.getDownTime() + i);
            return z | by4Var2.onDown(motionEvent);
        }
        if (i2 == 1) {
            ay4Var.h = false;
            MotionEvent obtain = MotionEvent.obtain(motionEvent);
            if (ay4Var.o) {
                onFling = ay4Var.g.onDoubleTapEvent(motionEvent);
            } else {
                if (ay4Var.j) {
                    d1Var.removeMessages(3);
                    ay4Var.j = false;
                } else if (ay4Var.k) {
                    boolean onSingleTapUp = by4Var2.onSingleTapUp(motionEvent);
                    if (ay4Var.i && (by4Var = ay4Var.g) != null) {
                        by4Var.onSingleTapConfirmed(motionEvent);
                    }
                    onFling = onSingleTapUp;
                } else {
                    VelocityTracker velocityTracker2 = ay4Var.v;
                    int pointerId = motionEvent.getPointerId(0);
                    velocityTracker2.computeCurrentVelocity(1000, ay4Var.d);
                    float yVelocity = velocityTracker2.getYVelocity(pointerId);
                    float xVelocity = velocityTracker2.getXVelocity(pointerId);
                    if (Math.abs(yVelocity) > ay4Var.c || Math.abs(xVelocity) > ay4Var.c) {
                        onFling = by4Var2.onFling(ay4Var.m, motionEvent, xVelocity, yVelocity);
                    }
                }
                onFling = false;
            }
            MotionEvent motionEvent5 = ay4Var.n;
            if (motionEvent5 != null) {
                motionEvent5.recycle();
            }
            ay4Var.n = obtain;
            VelocityTracker velocityTracker3 = ay4Var.v;
            if (velocityTracker3 != null) {
                velocityTracker3.recycle();
                ay4Var.v = null;
            }
            ay4Var.o = false;
            ay4Var.i = false;
            d1Var.removeMessages(1);
            d1Var.removeMessages(2);
            return onFling;
        }
        if (i2 != 2) {
            if (i2 == 3) {
                d1Var.removeMessages(1);
                d1Var.removeMessages(2);
                d1Var.removeMessages(3);
                ay4Var.v.recycle();
                ay4Var.v = null;
                ay4Var.o = false;
                ay4Var.h = false;
                ay4Var.k = false;
                ay4Var.l = false;
                ay4Var.i = false;
                if (ay4Var.j) {
                    ay4Var.j = false;
                    return false;
                }
            } else if (i2 == 5) {
                ay4Var.p = f4;
                ay4Var.r = f4;
                ay4Var.q = f5;
                ay4Var.s = f5;
                d1Var.removeMessages(1);
                d1Var.removeMessages(2);
                d1Var.removeMessages(3);
                ay4Var.o = false;
                ay4Var.k = false;
                ay4Var.l = false;
                ay4Var.i = false;
                if (ay4Var.j) {
                    ay4Var.j = false;
                    return false;
                }
            } else if (i2 == 6) {
                ay4Var.p = f4;
                ay4Var.r = f4;
                ay4Var.q = f5;
                ay4Var.s = f5;
                ay4Var.v.computeCurrentVelocity(1000, ay4Var.d);
                int actionIndex2 = motionEvent.getActionIndex();
                int pointerId2 = motionEvent.getPointerId(actionIndex2);
                float xVelocity2 = ay4Var.v.getXVelocity(pointerId2);
                float yVelocity2 = ay4Var.v.getYVelocity(pointerId2);
                for (int i4 = 0; i4 < pointerCount; i4++) {
                    if (i4 != actionIndex2) {
                        int pointerId3 = motionEvent.getPointerId(i4);
                        if ((ay4Var.v.getYVelocity(pointerId3) * yVelocity2) + (ay4Var.v.getXVelocity(pointerId3) * xVelocity2) < 0.0f) {
                            ay4Var.v.clear();
                            return false;
                        }
                    }
                }
            }
        } else if (!ay4Var.j) {
            float f6 = ay4Var.p - f4;
            float f7 = ay4Var.q - f5;
            if (ay4Var.o) {
                return ay4Var.g.onDoubleTapEvent(motionEvent);
            }
            if (ay4Var.k) {
                int i5 = (int) (f4 - ay4Var.r);
                int i6 = (int) (f5 - ay4Var.s);
                int i7 = (i6 * i6) + (i5 * i5);
                if (i7 > ay4Var.a) {
                    z2 = by4Var2.onScroll(ay4Var.m, motionEvent, f6, f7);
                    ay4Var.p = f4;
                    ay4Var.q = f5;
                    ay4Var.k = false;
                    d1Var.removeMessages(3);
                    d1Var.removeMessages(1);
                    d1Var.removeMessages(2);
                } else {
                    z2 = false;
                }
                if (i7 > ay4Var.a) {
                    ay4Var.l = false;
                }
                return z2;
            }
            if (Math.abs(f6) >= 1.0f || Math.abs(f7) >= 1.0f) {
                boolean onScroll = by4Var2.onScroll(ay4Var.m, motionEvent, f6, f7);
                ay4Var.p = f4;
                ay4Var.q = f5;
                return onScroll;
            }
        }
        return false;
    }

    @Override // o7
    public final void Z() {
        je8 je8Var = (je8) this.b;
        je8Var.R.setText(of6.M0(je8Var.Z ? 2131745061 : 2131745060, null));
        je8Var.R.setIcon(je8Var.Z ? R.drawable.msg_media : R.drawable.msg_list);
    }

    @Override // a1a
    public final zl6 a1() {
        return null;
    }

    @Override // ie8
    public final void b() {
        re8 re8Var = (re8) this.b;
        re8Var.a.c0();
        re8Var.b.c0();
    }

    public final ay6 c() {
        ay6 ay6Var = (ay6) this.b;
        if (ay6Var.a == null) {
            nf6.i("media cannot be null.");
            return null;
        }
        if (!Double.isNaN(ay6Var.d) && ay6Var.d < 0.0d) {
            nf6.i("startTime cannot be negative or NaN.");
            return null;
        }
        if (Double.isNaN(ay6Var.e)) {
            nf6.i("playbackDuration cannot be NaN.");
            return null;
        }
        if (!Double.isNaN(ay6Var.f) && ay6Var.f >= 0.0d) {
            return ay6Var;
        }
        nf6.i("preloadTime cannot be negative or Nan.");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jq4
    public final void close() {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.b;
        if (contentProviderClient != 0) {
            if (contentProviderClient instanceof AutoCloseable) {
                contentProviderClient.close();
            } else if (contentProviderClient instanceof ExecutorService) {
                a3.h((ExecutorService) contentProviderClient);
            } else {
                contentProviderClient.release();
            }
        }
    }

    @Override // qo6
    public final Object d(Object obj, Object obj2) {
        return ((vu4) this.b).apply(obj2);
    }

    @Override // ed1
    public final void f(boolean z) {
        chb chbVar = ((rgb) this.b).a2;
        if (chbVar != null) {
            chbVar.x(-8713, z);
        }
    }

    @Override // slc
    public final void g(float f) {
        ph8 ph8Var;
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        if (photoViewer.G2 != null || ((ph8Var = photoViewer.g0) != null && ph8Var.y)) {
            if (!photoViewer.H8 && photoViewer.X7.getVisibility() == 0) {
                f = ((photoViewer.Y7.getRightProgress() - photoViewer.Y7.getLeftProgress()) * f) + photoViewer.Y7.getLeftProgress();
            }
            if (photoViewer.z0() == -9223372036854775807L) {
                photoViewer.a3 = f;
            } else {
                photoViewer.C1((int) (f * r0));
            }
            photoViewer.l2(false);
            photoViewer.u3 = false;
        }
    }

    @Override // d4a
    public final CharSequence getContentDescription() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                co4 co4Var = (co4) obj;
                float f = co4Var.b;
                return String.valueOf(Math.round((co4Var.a.getProgress() * (co4Var.c - f)) + f));
            default:
                StringBuilder sb = new StringBuilder();
                m83 m83Var = (m83) obj;
                sb.append((Object) m83Var.a.getText());
                sb.append(" ");
                sb.append((Object) m83Var.b.getText());
                return sb.toString();
        }
    }

    @Override // r9
    public final void h(Object obj) {
        q9 q9Var = (q9) obj;
        bt4 bt4Var = (bt4) this.b;
        xs4 xs4Var = (xs4) bt4Var.F.pollFirst();
        if (xs4Var == null) {
            Log.w("FragmentManager", "No IntentSenders were started for " + this);
            return;
        }
        String str = xs4Var.a;
        int i = xs4Var.b;
        yr4 n = bt4Var.c.n(str);
        if (n != null) {
            n.x(i, q9Var.a, q9Var.b);
            return;
        }
        Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str);
    }

    @Override // slc
    public final void i(float f) {
        bh8 bh8Var;
        bh8 bh8Var2;
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        ph8 ph8Var = photoViewer.g0;
        if (ph8Var != null && ph8Var.y && (bh8Var2 = photoViewer.s3) != null) {
            int i = photoViewer.q3.h - tlc.S;
            bh8Var2.O = ph8Var;
            if (bh8Var2.a0 != 0) {
                bh8Var2.a0 = 0L;
                bh8Var2.g0 = null;
                bh8Var2.f0 = null;
                bh8Var2.e0 = null;
                bh8Var2.b(-1);
            }
            if (i != 0) {
                bh8Var2.r = i;
                int i2 = ((int) (i * f)) / 5;
                if (bh8Var2.n != i2) {
                    bh8Var2.n = i2;
                }
            }
            bh8Var2.E = ol.h0((int) (((long) (ph8Var.getVideoDuration() * f)) / 1000), false, false);
            bh8Var2.F = (int) Math.ceil(bh8Var2.G.measureText(r0));
            bh8Var2.invalidate();
            if (bh8Var2.f != null) {
                Utilities.e.a(bh8Var2.f);
            }
            double videoDuration = (f * ph8Var.getVideoDuration()) / 1000.0d;
            bh8Var2.P = videoDuration;
            String b = ph8Var.b((int) videoDuration);
            if (b != null) {
                bh8Var2.R.e0(b, null, null, null, 0L);
            }
        } else if (photoViewer.G2 != null && (bh8Var = photoViewer.s3) != null) {
            bh8Var.e(photoViewer.S4, f, photoViewer.q3.h - tlc.S);
        }
        ((PhotoViewer) this.b).l2(true);
        ((PhotoViewer) this.b).R2();
    }

    @Override // d4a
    public final int i0() {
        byte b = this.a;
        return 0;
    }

    @Override // b64
    public final void j() {
        ((jh8) this.b).v0(null, true);
    }

    @Override // ed1
    public final FrameLayout k() {
        return ((rgb) this.b).G1;
    }

    @Override // ed1
    public final rtb l() {
        return ((rgb) this.b).A1;
    }

    @Override // ed1
    public final kd1 m() {
        rgb rgbVar = (rgb) this.b;
        rgbVar.j2 = true;
        return rgbVar.g0();
    }

    @Override // sb6
    public final void m0(int i, int i2) {
        ((rc9) this.b).n(i, i2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0069  */
    @Override // d4a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n(boolean z, float f) {
        int i;
        float B;
        int i2;
        int i3;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                co4 co4Var = (co4) obj;
                float f2 = co4Var.b;
                float A = ig4.A(co4Var.c, f2, f, f2);
                co4Var.d = A;
                if (z) {
                    eo eoVar = co4Var.e;
                    eoVar.getClass();
                    eoVar.b(null, A);
                }
                co4Var.invalidate();
                break;
            default:
                m83 m83Var = (m83) obj;
                if (f > 0.25f) {
                    float f3 = f - 0.25f;
                    if (f3 >= 0.25f) {
                        float f4 = f3 - 0.25f;
                        if (f4 > 0.25f) {
                            i = (int) ((((f4 - 0.25f) / 0.25f) * 1.9922944E9f) + 1.048576E8f);
                            long j = i;
                            m83Var.b.setText(of6.a0("AutodownloadSizeLimitUpTo", null, 2131753757, ol.j0(j, false, false)));
                            m83Var.d = j;
                            tqb[] tqbVarArr = m83Var.h;
                            AnimatorSet[] animatorSetArr = m83Var.n;
                            i2 = m83Var.e;
                            i3 = m83Var.r.videosRow;
                            if (i2 != i3) {
                                m83Var.f.setText(of6.a0("AutoDownloadPreloadVideoInfo", null, 2131753795, ol.j0(j, false, false)));
                                boolean z2 = i > 2097152;
                                if (z2 != tqbVarArr[0].isEnabled()) {
                                    ArrayList arrayList = new ArrayList();
                                    tqbVarArr[0].e(arrayList, z2);
                                    AnimatorSet animatorSet = animatorSetArr[0];
                                    if (animatorSet != null) {
                                        animatorSet.cancel();
                                        animatorSetArr[0] = null;
                                    }
                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                    animatorSetArr[0] = animatorSet2;
                                    animatorSet2.playTogether(arrayList);
                                    animatorSetArr[0].addListener(new ei2(m83Var, (byte) 6));
                                    animatorSetArr[0].setDuration(150L);
                                    animatorSetArr[0].start();
                                    break;
                                }
                            }
                        } else {
                            B = z00.B(f4, 0.25f, 9.437184E7f, 1.048576E7f);
                        }
                    } else {
                        B = z00.B(f3, 0.25f, 9437184.0f, 1048576.0f);
                    }
                } else {
                    B = z00.B(f, 0.25f, 536576.0f, 512000.0f);
                }
                i = (int) B;
                long j2 = i;
                m83Var.b.setText(of6.a0("AutodownloadSizeLimitUpTo", null, 2131753757, ol.j0(j2, false, false)));
                m83Var.d = j2;
                tqb[] tqbVarArr2 = m83Var.h;
                AnimatorSet[] animatorSetArr2 = m83Var.n;
                i2 = m83Var.e;
                i3 = m83Var.r.videosRow;
                if (i2 != i3) {
                }
                break;
        }
    }

    @Override // a1a
    public final void o(int i) {
        ((o57) this.b).f();
    }

    @Override // kb1
    public final void onDismiss() {
        byte b = this.a;
    }

    @Override // yx4
    public final boolean onDown(MotionEvent motionEvent) {
        qr1 qr1Var = (qr1) this.b;
        View view = qr1Var.a;
        if (view != null) {
            view.setPressed(true);
            qr1Var.a.setSelected(true);
            qr1Var.a.drawableHotspotChanged(motionEvent.getX(), motionEvent.getY());
        }
        return true;
    }

    @Override // yx4
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    @Override // yx4
    public final void onLongPress(MotionEvent motionEvent) {
        qr1 qr1Var = (qr1) this.b;
        bw1 bw1Var = qr1Var.x;
        if (qr1Var.a != null) {
            bw1Var.i9 = ce0.b(bw1Var, qr1Var.w, bw1Var.l6, bw1Var.c(), bw1Var.Da);
            m8 m8Var = bw1Var.i9;
            if (m8Var != null) {
                qr1Var.b = m8Var;
                m8Var.setOnDismissListener(new x6(qr1Var, (byte) 3));
                bw1Var.A0.G0();
                bw1Var.C0.R = false;
                ImageView imageView = qr1Var.w;
                bw1Var.Nb(imageView);
                bw1Var.y6(false, imageView != bw1Var.y1, 0.3f);
                bw1Var.G7(false);
                mt1 mt1Var = bw1Var.O3;
                if (mt1Var != null) {
                    mt1Var.d(1, true);
                }
                UndoView undoView = bw1Var.N3;
                if (undoView != null) {
                    undoView.d(1, true);
                }
                ns1 ns1Var = bw1Var.a0;
                if (ns1Var == null || ns1Var.getEditField() == null) {
                    return;
                }
                bw1Var.a0.getEditField().setAllowDrawCursor(false);
            }
        }
    }

    @Override // yx4
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    @Override // yx4
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        View view;
        qr1 qr1Var = (qr1) this.b;
        if (qr1Var.e || (view = qr1Var.a) == null) {
            return false;
        }
        view.callOnClick();
        qr1Var.e = true;
        return true;
    }

    @Override // jlc
    public final void onStateChanged(boolean z, int i) {
        sr8 sr8Var = (sr8) this.b;
        rr8 rr8Var = sr8Var.M;
        ol.r(rr8Var);
        llc llcVar = sr8Var.E;
        if (llcVar == null || !llcVar.c0()) {
            return;
        }
        ol.d3(rr8Var);
    }

    @Override // jlc
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override // jlc
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        ((sr8) this.b).h();
    }

    @Override // ed1
    public final kd1 p() {
        w18 w18Var = ((rgb) this.b).L0;
        for (int i = 0; i < w18Var.getChildCount(); i++) {
            if (w18Var.getChildAt(i) instanceof kd1) {
                return (kd1) w18Var.getChildAt(i);
            }
        }
        return null;
    }

    @Override // sb6
    public final void q(int i, int i2) {
        ((rc9) this.b).j(i, i2);
    }

    @Override // ed1
    public final long r() {
        chb chbVar = ((rgb) this.b).a2;
        if (chbVar != null) {
            return chbVar.getCurrentPosition();
        }
        return 0L;
    }

    @Override // nkb
    public final /* synthetic */ dkb s(int i, int i2, byte[] bArr) {
        return cn9.c(this, bArr, i2);
    }

    @Override // tda
    public final void t(uda udaVar) {
        qk5 qk5Var = (qk5) this.b;
        qk5Var.H.t(qk5Var);
    }

    @Override // ie8
    public final void v(String str) {
        ((re8) this.b).m0(str);
    }

    @Override // kb1
    public final void v0(gm7 gm7Var) {
        switch (this.a) {
            case 20:
                break;
            default:
                a68 a68Var = (a68) this.b;
                if (!TextUtils.isEmpty(gm7Var.b)) {
                    a68Var.Z[0].setText(gm7Var.b);
                }
                if (!TextUtils.isEmpty(gm7Var.d)) {
                    a68Var.Z[1].setText(gm7Var.d);
                }
                if (!TextUtils.isEmpty(gm7Var.c)) {
                    a68Var.Z[2].setText(gm7Var.c);
                }
                int i = gm7Var.n;
                if (i != 0) {
                    if (i == 1) {
                        a68Var.x = "male";
                        a68Var.Z[4].setText(of6.M0(2131747222, null));
                    } else if (i == 2) {
                        a68Var.x = "female";
                        a68Var.Z[4].setText(of6.M0(2131747283, null));
                    }
                }
                if (!TextUtils.isEmpty(gm7Var.m)) {
                    String str = gm7Var.m;
                    a68Var.s = str;
                    String str2 = (String) a68Var.Z0.get(str);
                    if (str2 != null) {
                        a68Var.Z[5].setText(str2);
                    }
                }
                if (!TextUtils.isEmpty(gm7Var.l)) {
                    String str3 = gm7Var.l;
                    a68Var.w = str3;
                    String str4 = (String) a68Var.Z0.get(str3);
                    if (str4 != null) {
                        a68Var.Z[6].setText(str4);
                    }
                }
                int i2 = gm7Var.k;
                if (i2 > 0 && gm7Var.j > 0 && gm7Var.i > 0) {
                    a68Var.Z[3].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i2), Integer.valueOf(gm7Var.j), Integer.valueOf(gm7Var.i)));
                    break;
                }
                break;
        }
    }

    @Override // kb1
    public final void w(String str) {
        switch (this.a) {
            case 20:
                String c = k11.c(str);
                if (!TextUtils.isEmpty(c)) {
                    yg7.s1(((tp7) this.b).a).a2().a(c, null, new ym0((byte) 19));
                    break;
                } else {
                    ol.d3(new qk6((byte) 6));
                    break;
                }
        }
    }

    @Override // d4a
    public final void x() {
        byte b = this.a;
    }

    @Override // ed1
    public final FrameLayout y() {
        return (rgb) this.b;
    }

    @Override // ed1
    public final long z() {
        vdb vdbVar = ((rgb) this.b).f2;
        if (vdbVar == null) {
            return 0L;
        }
        return (long) (vdbVar.a0 * vdbVar.h0);
    }

    @Override // jlc
    public final void onRenderedFirstFrame() {
    }

    private final void O(String str) {
    }

    private final void R() {
    }

    private final void S() {
    }

    private final void U() {
    }

    private final void W() {
    }

    private final void e(gm7 gm7Var) {
    }

    @Override // o7
    public final void J() {
    }

    @Override // jlc
    public final void onRenderedFirstFrame(bk bkVar) {
    }

    @Override // jlc
    public final void onSeekFinished(bk bkVar) {
    }

    @Override // jlc
    public final void onSeekStarted(bk bkVar) {
    }

    @Override // nkb
    public final void reset() {
    }

    @Override // oja
    public final void u() {
    }

    public bo4(MediaInfo mediaInfo) {
        this.a = (byte) 17;
        ay6 ay6Var = new ay6(mediaInfo, 0, true, Double.NaN, Double.POSITIVE_INFINITY, 0.0d, null, null);
        if (mediaInfo != null) {
            this.b = ay6Var;
        } else {
            nf6.i("media cannot be null.");
            throw null;
        }
    }

    public bo4(JSONObject jSONObject) {
        this.a = (byte) 17;
        this.b = new ay6(jSONObject);
    }

    @Override // jlc
    public final void onError(llc llcVar, Exception exc) {
    }

    public bo4(byte b) {
        this.a = b;
        switch (b) {
            case 28:
                this.b = new Paint();
                break;
            default:
                this.b = new c38();
                break;
        }
    }

    public bo4(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.a = (byte) 8;
        if (Build.VERSION.SDK_INT >= 25) {
            this.b = new au5(uri, clipDescription, uri2);
        } else {
            this.b = new no3((Object) uri, (Object) clipDescription, (Object) uri2, (byte) 12);
        }
    }

    public bo4(Context context, Uri uri) {
        this.a = (byte) 1;
        this.b = context.getContentResolver().acquireUnstableContentProviderClient(uri);
    }

    public bo4(Context context, by4 by4Var) {
        this.a = (byte) 3;
        this.b = new ay4(context, by4Var);
    }

    public /* synthetic */ bo4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // jlc
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }
}
