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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class do4 implements e4a, lq4, r9, ub6, uda, c64, ay4, so6, b1a, okb, lb1, fd1, pja, o7, je8, tlc, f2d, klc {
    public final /* synthetic */ byte a;
    public final Object b;

    public do4(Context context, o17 o17Var) {
        this.a = (byte) 16;
        n17 n17Var = ((e17) o17Var.b).c;
        DesugarCollections.synchronizedSet(new HashSet());
        if (Build.VERSION.SDK_INT >= 29) {
            this.b = new xs6(context, n17Var);
        } else {
            this.b = new ws6(context, n17Var);
        }
    }

    @Override // lq4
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

    @Override // ub6
    public final void B(int i, int i2) {
        ((sc9) this.b).p(i, i2);
    }

    @Override // ay4
    public final void C() {
        rr1 rr1Var = (rr1) this.b;
        View view = rr1Var.a;
        if (view != null) {
            view.setPressed(false);
            rr1Var.a.setSelected(false);
        }
        View view2 = rr1Var.n;
        if (view2 == null || rr1Var.d) {
            return;
        }
        view2.callOnClick();
        rr1Var.d = true;
    }

    @Override // b1a
    public final boolean C1(int i) {
        return true;
    }

    @Override // pja
    public final boolean D() {
        ((ob8) this.b).K0();
        return true;
    }

    @Override // b1a
    public final bm6 D0() {
        return null;
    }

    @Override // okb
    public final void E(byte[] bArr, int i, int i2, nkb nkbVar, lv2 lv2Var) {
        m63 a;
        d38 d38Var = (d38) this.b;
        d38Var.L(i2 + i, bArr);
        d38Var.N(i);
        ArrayList arrayList = new ArrayList();
        while (d38Var.a() > 0) {
            v2f.e("Incomplete Mp4Webvtt Top Level box header found.", d38Var.a() >= 8);
            int m = d38Var.m() - 8;
            if (d38Var.m() == 1987343459) {
                CharSequence charSequence = null;
                l63 l63Var = null;
                while (m > 0) {
                    v2f.e("Incomplete vtt cue box header found.", m >= 8);
                    int m2 = d38Var.m();
                    int m3 = d38Var.m();
                    int i3 = m2 - 8;
                    byte[] bArr2 = d38Var.a;
                    int i4 = d38Var.b;
                    String str = hic.a;
                    String str2 = new String(bArr2, i4, i3, StandardCharsets.UTF_8);
                    d38Var.O(i3);
                    m = (m - 8) - i3;
                    if (m3 == 1937011815) {
                        h6d h6dVar = new h6d();
                        i6d.e(str2, h6dVar);
                        l63Var = h6dVar.a();
                    } else if (m3 == 1885436268) {
                        charSequence = i6d.f(null, str2.trim(), Collections.EMPTY_LIST);
                    }
                }
                if (charSequence == null) {
                    charSequence = "";
                }
                if (l63Var != null) {
                    l63Var.a = charSequence;
                    l63Var.b = null;
                    a = l63Var.a();
                } else {
                    Pattern pattern = i6d.a;
                    h6d h6dVar2 = new h6d();
                    h6dVar2.c = charSequence;
                    a = h6dVar2.a().a();
                }
                arrayList.add(a);
            } else {
                d38Var.O(m);
            }
        }
        lv2Var.accept(new p63(-9223372036854775807L, -9223372036854775807L, arrayList));
    }

    @Override // f2d
    public final void F(Canvas canvas, t1d t1dVar) {
        Paint paint = (Paint) this.b;
        paint.setColor(t1dVar.j);
        paint.setAlpha(t1dVar.a);
        canvas.drawRect(t1dVar.b, paint);
    }

    @Override // fd1
    public final long G() {
        wdb wdbVar = ((sgb) this.b).f2;
        if (wdbVar == null) {
            return 0L;
        }
        return (long) (wdbVar.Z * wdbVar.h0);
    }

    @Override // fd1
    public final void H(ld1 ld1Var) {
        ((sgb) this.b).c0(ld1Var);
    }

    @Override // lb1
    public final boolean I(String str, eb1 eb1Var) {
        byte b = this.a;
        return false;
    }

    @Override // okb
    public final int K() {
        return 2;
    }

    @Override // c64
    public final k64 L() {
        return ((kh8) this.b).M0;
    }

    @Override // fd1
    public final void M(long j) {
        u84 u84Var;
        dhb dhbVar = ((sgb) this.b).a2;
        if (dhbVar != null) {
            mlc mlcVar = dhbVar.e;
            if (mlcVar == null || ((u84Var = mlcVar.d) != null && u84Var.c0())) {
                dhbVar.m(j);
            }
        }
    }

    @Override // fd1
    public final void N(k64 k64Var) {
        ((sgb) this.b).D0(k64Var);
    }

    public final String P(Object obj) {
        StringWriter stringWriter = new StringWriter();
        try {
            s06 s06Var = (s06) this.b;
            y06 y06Var = new y06(stringWriter, s06Var.a, s06Var.b, s06Var.c, s06Var.d);
            y06Var.h(obj);
            y06Var.j();
            y06Var.b.flush();
        } catch (IOException unused) {
        }
        return stringWriter.toString();
    }

    public final ClipDescription Q() {
        return ((du5) this.b).getDescription();
    }

    public final void T() {
        sk5 sk5Var = (sk5) this.b;
        int i = sk5Var.I - 1;
        sk5Var.I = i;
        if (i > 0) {
            return;
        }
        int i2 = 0;
        for (rl5 rl5Var : sk5Var.K) {
            rl5Var.g();
            i2 += rl5Var.Z.a;
        }
        r7c[] r7cVarArr = new r7c[i2];
        int i3 = 0;
        for (rl5 rl5Var2 : sk5Var.K) {
            rl5Var2.g();
            int i4 = rl5Var2.Z.a;
            int i5 = 0;
            while (i5 < i4) {
                rl5Var2.g();
                r7cVarArr[i3] = rl5Var2.Z.a(i5);
                i5++;
                i3++;
            }
        }
        sk5Var.J = new s7c(r7cVarArr);
        sk5Var.H.a(sk5Var);
    }

    @Override // lb1
    public final String V() {
        byte b = this.a;
        return null;
    }

    @Override // ub6
    public final void X(int i, int i2) {
        ((sc9) this.b).q(i, i2);
    }

    @Override // b1a
    public final void X1(ArrayList arrayList) {
        q57 q57Var = (q57) this.b;
        String str = q57Var.a0;
        if (str != null) {
            q57Var.U(str, q57Var.d0, q57Var.e0, q57Var.c0, q57Var.b0);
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
        dy4 dy4Var;
        boolean z2;
        cy4 cy4Var = (cy4) this.b;
        int i = cy4.w;
        dy4 dy4Var2 = cy4Var.f;
        d1 d1Var = cy4Var.e;
        int action = motionEvent.getAction();
        VelocityTracker velocityTracker = cy4Var.v;
        if (velocityTracker == null) {
            velocityTracker = VelocityTracker.obtain();
            cy4Var.v = velocityTracker;
        }
        velocityTracker.addMovement(motionEvent);
        int i2 = action & es7.d4;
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
            if (cy4Var.g != null && dy4Var2.a()) {
                boolean hasMessages = d1Var.hasMessages(3);
                if (hasMessages) {
                    d1Var.removeMessages(3);
                }
                MotionEvent motionEvent4 = cy4Var.m;
                if (motionEvent4 != null && (motionEvent3 = cy4Var.n) != null && hasMessages && cy4Var.l && motionEvent.getEventTime() - motionEvent3.getEventTime() <= 220) {
                    int x = ((int) motionEvent4.getX()) - ((int) motionEvent.getX());
                    int y = ((int) motionEvent4.getY()) - ((int) motionEvent.getY());
                    if ((y * y) + (x * x) < cy4Var.b) {
                        cy4Var.o = true;
                        z = cy4Var.g.onDoubleTap(cy4Var.m) | cy4Var.g.onDoubleTapEvent(motionEvent);
                        cy4Var.p = f4;
                        cy4Var.r = f4;
                        cy4Var.q = f5;
                        cy4Var.s = f5;
                        motionEvent2 = cy4Var.m;
                        if (motionEvent2 != null) {
                            motionEvent2.recycle();
                        }
                        cy4Var.m = MotionEvent.obtain(motionEvent);
                        cy4Var.k = true;
                        cy4Var.l = true;
                        cy4Var.h = true;
                        cy4Var.j = false;
                        cy4Var.i = false;
                        if (cy4Var.t) {
                            d1Var.removeMessages(2);
                            d1Var.sendEmptyMessageAtTime(2, cy4Var.m.getDownTime() + i + cy4Var.u);
                        }
                        d1Var.sendEmptyMessageAtTime(1, cy4Var.m.getDownTime() + i);
                        return z | dy4Var2.onDown(motionEvent);
                    }
                }
                d1Var.sendEmptyMessageDelayed(3, 220L);
            }
            z = false;
            cy4Var.p = f4;
            cy4Var.r = f4;
            cy4Var.q = f5;
            cy4Var.s = f5;
            motionEvent2 = cy4Var.m;
            if (motionEvent2 != null) {
            }
            cy4Var.m = MotionEvent.obtain(motionEvent);
            cy4Var.k = true;
            cy4Var.l = true;
            cy4Var.h = true;
            cy4Var.j = false;
            cy4Var.i = false;
            if (cy4Var.t) {
            }
            d1Var.sendEmptyMessageAtTime(1, cy4Var.m.getDownTime() + i);
            return z | dy4Var2.onDown(motionEvent);
        }
        if (i2 == 1) {
            cy4Var.h = false;
            MotionEvent obtain = MotionEvent.obtain(motionEvent);
            if (cy4Var.o) {
                onFling = cy4Var.g.onDoubleTapEvent(motionEvent);
            } else {
                if (cy4Var.j) {
                    d1Var.removeMessages(3);
                    cy4Var.j = false;
                } else if (cy4Var.k) {
                    boolean onSingleTapUp = dy4Var2.onSingleTapUp(motionEvent);
                    if (cy4Var.i && (dy4Var = cy4Var.g) != null) {
                        dy4Var.onSingleTapConfirmed(motionEvent);
                    }
                    onFling = onSingleTapUp;
                } else {
                    VelocityTracker velocityTracker2 = cy4Var.v;
                    int pointerId = motionEvent.getPointerId(0);
                    velocityTracker2.computeCurrentVelocity(1000, cy4Var.d);
                    float yVelocity = velocityTracker2.getYVelocity(pointerId);
                    float xVelocity = velocityTracker2.getXVelocity(pointerId);
                    if (Math.abs(yVelocity) > cy4Var.c || Math.abs(xVelocity) > cy4Var.c) {
                        onFling = dy4Var2.onFling(cy4Var.m, motionEvent, xVelocity, yVelocity);
                    }
                }
                onFling = false;
            }
            MotionEvent motionEvent5 = cy4Var.n;
            if (motionEvent5 != null) {
                motionEvent5.recycle();
            }
            cy4Var.n = obtain;
            VelocityTracker velocityTracker3 = cy4Var.v;
            if (velocityTracker3 != null) {
                velocityTracker3.recycle();
                cy4Var.v = null;
            }
            cy4Var.o = false;
            cy4Var.i = false;
            d1Var.removeMessages(1);
            d1Var.removeMessages(2);
            return onFling;
        }
        if (i2 != 2) {
            if (i2 == 3) {
                d1Var.removeMessages(1);
                d1Var.removeMessages(2);
                d1Var.removeMessages(3);
                cy4Var.v.recycle();
                cy4Var.v = null;
                cy4Var.o = false;
                cy4Var.h = false;
                cy4Var.k = false;
                cy4Var.l = false;
                cy4Var.i = false;
                if (cy4Var.j) {
                    cy4Var.j = false;
                    return false;
                }
            } else if (i2 == 5) {
                cy4Var.p = f4;
                cy4Var.r = f4;
                cy4Var.q = f5;
                cy4Var.s = f5;
                d1Var.removeMessages(1);
                d1Var.removeMessages(2);
                d1Var.removeMessages(3);
                cy4Var.o = false;
                cy4Var.k = false;
                cy4Var.l = false;
                cy4Var.i = false;
                if (cy4Var.j) {
                    cy4Var.j = false;
                    return false;
                }
            } else if (i2 == 6) {
                cy4Var.p = f4;
                cy4Var.r = f4;
                cy4Var.q = f5;
                cy4Var.s = f5;
                cy4Var.v.computeCurrentVelocity(1000, cy4Var.d);
                int actionIndex2 = motionEvent.getActionIndex();
                int pointerId2 = motionEvent.getPointerId(actionIndex2);
                float xVelocity2 = cy4Var.v.getXVelocity(pointerId2);
                float yVelocity2 = cy4Var.v.getYVelocity(pointerId2);
                for (int i4 = 0; i4 < pointerCount; i4++) {
                    if (i4 != actionIndex2) {
                        int pointerId3 = motionEvent.getPointerId(i4);
                        if ((cy4Var.v.getYVelocity(pointerId3) * yVelocity2) + (cy4Var.v.getXVelocity(pointerId3) * xVelocity2) < 0.0f) {
                            cy4Var.v.clear();
                            return false;
                        }
                    }
                }
            }
        } else if (!cy4Var.j) {
            float f6 = cy4Var.p - f4;
            float f7 = cy4Var.q - f5;
            if (cy4Var.o) {
                return cy4Var.g.onDoubleTapEvent(motionEvent);
            }
            if (cy4Var.k) {
                int i5 = (int) (f4 - cy4Var.r);
                int i6 = (int) (f5 - cy4Var.s);
                int i7 = (i6 * i6) + (i5 * i5);
                if (i7 > cy4Var.a) {
                    z2 = dy4Var2.onScroll(cy4Var.m, motionEvent, f6, f7);
                    cy4Var.p = f4;
                    cy4Var.q = f5;
                    cy4Var.k = false;
                    d1Var.removeMessages(3);
                    d1Var.removeMessages(1);
                    d1Var.removeMessages(2);
                } else {
                    z2 = false;
                }
                if (i7 > cy4Var.a) {
                    cy4Var.l = false;
                }
                return z2;
            }
            if (Math.abs(f6) >= 1.0f || Math.abs(f7) >= 1.0f) {
                boolean onScroll = dy4Var2.onScroll(cy4Var.m, motionEvent, f6, f7);
                cy4Var.p = f4;
                cy4Var.q = f5;
                return onScroll;
            }
        }
        return false;
    }

    @Override // o7
    public final void Z() {
        ke8 ke8Var = (ke8) this.b;
        ke8Var.R.setText(qf6.M0(ke8Var.Z ? 2131745058 : 2131745057, null));
        ke8Var.R.setIcon(ke8Var.Z ? R.drawable.msg_media : R.drawable.msg_list);
    }

    @Override // b1a
    public final bm6 a1() {
        return null;
    }

    @Override // je8
    public final void b() {
        se8 se8Var = (se8) this.b;
        se8Var.a.c0();
        se8Var.b.c0();
    }

    public final cy6 c() {
        cy6 cy6Var = (cy6) this.b;
        if (cy6Var.a == null) {
            pf6.i("media cannot be null.");
            return null;
        }
        if (!Double.isNaN(cy6Var.d) && cy6Var.d < 0.0d) {
            pf6.i("startTime cannot be negative or NaN.");
            return null;
        }
        if (Double.isNaN(cy6Var.e)) {
            pf6.i("playbackDuration cannot be NaN.");
            return null;
        }
        if (!Double.isNaN(cy6Var.f) && cy6Var.f >= 0.0d) {
            return cy6Var;
        }
        pf6.i("preloadTime cannot be negative or Nan.");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // lq4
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

    @Override // so6
    public final Object d(Object obj, Object obj2) {
        return ((xu4) this.b).apply(obj2);
    }

    @Override // fd1
    public final void f(boolean z) {
        dhb dhbVar = ((sgb) this.b).a2;
        if (dhbVar != null) {
            dhbVar.x(-8713, z);
        }
    }

    @Override // tlc
    public final void g(float f) {
        qh8 qh8Var;
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        if (photoViewer.G2 != null || ((qh8Var = photoViewer.g0) != null && qh8Var.y)) {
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

    @Override // e4a
    public final CharSequence getContentDescription() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                eo4 eo4Var = (eo4) obj;
                float f = eo4Var.b;
                return String.valueOf(Math.round((eo4Var.a.getProgress() * (eo4Var.c - f)) + f));
            default:
                StringBuilder sb = new StringBuilder();
                n83 n83Var = (n83) obj;
                sb.append((Object) n83Var.a.getText());
                sb.append(" ");
                sb.append((Object) n83Var.b.getText());
                return sb.toString();
        }
    }

    @Override // r9
    public final void h(Object obj) {
        q9 q9Var = (q9) obj;
        dt4 dt4Var = (dt4) this.b;
        zs4 zs4Var = (zs4) dt4Var.F.pollFirst();
        if (zs4Var == null) {
            Log.w("FragmentManager", "No IntentSenders were started for " + this);
            return;
        }
        String str = zs4Var.a;
        int i = zs4Var.b;
        as4 n = dt4Var.c.n(str);
        if (n != null) {
            n.x(i, q9Var.a, q9Var.b);
            return;
        }
        Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str);
    }

    @Override // tlc
    public final void i(float f) {
        ch8 ch8Var;
        ch8 ch8Var2;
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        qh8 qh8Var = photoViewer.g0;
        if (qh8Var != null && qh8Var.y && (ch8Var2 = photoViewer.s3) != null) {
            int i = photoViewer.q3.h - ulc.S;
            ch8Var2.O = qh8Var;
            if (ch8Var2.a0 != 0) {
                ch8Var2.a0 = 0L;
                ch8Var2.g0 = null;
                ch8Var2.f0 = null;
                ch8Var2.e0 = null;
                ch8Var2.b(-1);
            }
            if (i != 0) {
                ch8Var2.r = i;
                int i2 = ((int) (i * f)) / 5;
                if (ch8Var2.n != i2) {
                    ch8Var2.n = i2;
                }
            }
            ch8Var2.E = pl.h0((int) (((long) (qh8Var.getVideoDuration() * f)) / 1000), false, false);
            ch8Var2.F = (int) Math.ceil(ch8Var2.G.measureText(r0));
            ch8Var2.invalidate();
            if (ch8Var2.f != null) {
                Utilities.e.a(ch8Var2.f);
            }
            double videoDuration = (f * qh8Var.getVideoDuration()) / 1000.0d;
            ch8Var2.P = videoDuration;
            String b = qh8Var.b((int) videoDuration);
            if (b != null) {
                ch8Var2.R.e0(b, null, null, null, 0L);
            }
        } else if (photoViewer.G2 != null && (ch8Var = photoViewer.s3) != null) {
            ch8Var.e(photoViewer.S4, f, photoViewer.q3.h - ulc.S);
        }
        ((PhotoViewer) this.b).l2(true);
        ((PhotoViewer) this.b).R2();
    }

    @Override // e4a
    public final int i0() {
        byte b = this.a;
        return 0;
    }

    @Override // c64
    public final void j() {
        ((kh8) this.b).v0(null, true);
    }

    @Override // fd1
    public final FrameLayout k() {
        return ((sgb) this.b).G1;
    }

    @Override // fd1
    public final stb l() {
        return ((sgb) this.b).A1;
    }

    @Override // fd1
    public final ld1 m() {
        sgb sgbVar = (sgb) this.b;
        sgbVar.j2 = true;
        return sgbVar.g0();
    }

    @Override // ub6
    public final void m0(int i, int i2) {
        ((sc9) this.b).n(i, i2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0069  */
    @Override // e4a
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
                eo4 eo4Var = (eo4) obj;
                float f2 = eo4Var.b;
                float z2 = en4.z(eo4Var.c, f2, f, f2);
                eo4Var.d = z2;
                if (z) {
                    fo foVar = eo4Var.e;
                    foVar.getClass();
                    foVar.c(null, z2);
                }
                eo4Var.invalidate();
                break;
            default:
                n83 n83Var = (n83) obj;
                if (f > 0.25f) {
                    float f3 = f - 0.25f;
                    if (f3 >= 0.25f) {
                        float f4 = f3 - 0.25f;
                        if (f4 > 0.25f) {
                            i = (int) ((((f4 - 0.25f) / 0.25f) * 1.9922944E9f) + 1.048576E8f);
                            long j = i;
                            n83Var.b.setText(qf6.a0("AutodownloadSizeLimitUpTo", null, 2131753757, pl.j0(j, false, false)));
                            n83Var.d = j;
                            uqb[] uqbVarArr = n83Var.h;
                            AnimatorSet[] animatorSetArr = n83Var.n;
                            i2 = n83Var.e;
                            i3 = n83Var.r.videosRow;
                            if (i2 != i3) {
                                n83Var.f.setText(qf6.a0("AutoDownloadPreloadVideoInfo", null, 2131753795, pl.j0(j, false, false)));
                                boolean z3 = i > 2097152;
                                if (z3 != uqbVarArr[0].isEnabled()) {
                                    ArrayList arrayList = new ArrayList();
                                    uqbVarArr[0].e(arrayList, z3);
                                    AnimatorSet animatorSet = animatorSetArr[0];
                                    if (animatorSet != null) {
                                        animatorSet.cancel();
                                        animatorSetArr[0] = null;
                                    }
                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                    animatorSetArr[0] = animatorSet2;
                                    animatorSet2.playTogether(arrayList);
                                    animatorSetArr[0].addListener(new fi2(n83Var, (byte) 6));
                                    animatorSetArr[0].setDuration(150L);
                                    animatorSetArr[0].start();
                                    break;
                                }
                            }
                        } else {
                            B = a10.B(f4, 0.25f, 9.437184E7f, 1.048576E7f);
                        }
                    } else {
                        B = a10.B(f3, 0.25f, 9437184.0f, 1048576.0f);
                    }
                } else {
                    B = a10.B(f, 0.25f, 536576.0f, 512000.0f);
                }
                i = (int) B;
                long j2 = i;
                n83Var.b.setText(qf6.a0("AutodownloadSizeLimitUpTo", null, 2131753757, pl.j0(j2, false, false)));
                n83Var.d = j2;
                uqb[] uqbVarArr2 = n83Var.h;
                AnimatorSet[] animatorSetArr2 = n83Var.n;
                i2 = n83Var.e;
                i3 = n83Var.r.videosRow;
                if (i2 != i3) {
                }
                break;
        }
    }

    @Override // b1a
    public final void o(int i) {
        ((q57) this.b).f();
    }

    @Override // lb1
    public final void onDismiss() {
        byte b = this.a;
    }

    @Override // ay4
    public final boolean onDown(MotionEvent motionEvent) {
        rr1 rr1Var = (rr1) this.b;
        View view = rr1Var.a;
        if (view != null) {
            view.setPressed(true);
            rr1Var.a.setSelected(true);
            rr1Var.a.drawableHotspotChanged(motionEvent.getX(), motionEvent.getY());
        }
        return true;
    }

    @Override // ay4
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    @Override // ay4
    public final void onLongPress(MotionEvent motionEvent) {
        rr1 rr1Var = (rr1) this.b;
        cw1 cw1Var = rr1Var.x;
        if (rr1Var.a != null) {
            cw1Var.i9 = de0.b(cw1Var, rr1Var.w, cw1Var.l6, cw1Var.c(), cw1Var.Da);
            m8 m8Var = cw1Var.i9;
            if (m8Var != null) {
                rr1Var.b = m8Var;
                m8Var.setOnDismissListener(new x6(rr1Var, (byte) 3));
                cw1Var.A0.G0();
                cw1Var.C0.R = false;
                ImageView imageView = rr1Var.w;
                cw1Var.Nb(imageView);
                cw1Var.y6(false, imageView != cw1Var.y1, 0.3f);
                cw1Var.G7(false);
                nt1 nt1Var = cw1Var.O3;
                if (nt1Var != null) {
                    nt1Var.d(1, true);
                }
                UndoView undoView = cw1Var.N3;
                if (undoView != null) {
                    undoView.d(1, true);
                }
                os1 os1Var = cw1Var.a0;
                if (os1Var == null || os1Var.getEditField() == null) {
                    return;
                }
                cw1Var.a0.getEditField().setAllowDrawCursor(false);
            }
        }
    }

    @Override // ay4
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    @Override // ay4
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        View view;
        rr1 rr1Var = (rr1) this.b;
        if (rr1Var.e || (view = rr1Var.a) == null) {
            return false;
        }
        view.callOnClick();
        rr1Var.e = true;
        return true;
    }

    @Override // klc
    public final void onStateChanged(boolean z, int i) {
        tr8 tr8Var = (tr8) this.b;
        sr8 sr8Var = tr8Var.M;
        pl.r(sr8Var);
        mlc mlcVar = tr8Var.E;
        if (mlcVar == null || !mlcVar.c0()) {
            return;
        }
        pl.e3(sr8Var);
    }

    @Override // klc
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override // klc
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        ((tr8) this.b).h();
    }

    @Override // fd1
    public final ld1 p() {
        x18 x18Var = ((sgb) this.b).L0;
        for (int i = 0; i < x18Var.getChildCount(); i++) {
            if (x18Var.getChildAt(i) instanceof ld1) {
                return (ld1) x18Var.getChildAt(i);
            }
        }
        return null;
    }

    @Override // ub6
    public final void q(int i, int i2) {
        ((sc9) this.b).j(i, i2);
    }

    @Override // fd1
    public final long r() {
        dhb dhbVar = ((sgb) this.b).a2;
        if (dhbVar != null) {
            return dhbVar.getCurrentPosition();
        }
        return 0L;
    }

    @Override // okb
    public final /* synthetic */ ekb s(int i, int i2, byte[] bArr) {
        return ep9.c(this, bArr, i2);
    }

    @Override // uda
    public final void t(vda vdaVar) {
        sk5 sk5Var = (sk5) this.b;
        sk5Var.H.t(sk5Var);
    }

    @Override // je8
    public final void v(String str) {
        ((se8) this.b).m0(str);
    }

    @Override // lb1
    public final void v0(hm7 hm7Var) {
        switch (this.a) {
            case 20:
                break;
            default:
                b68 b68Var = (b68) this.b;
                if (!TextUtils.isEmpty(hm7Var.b)) {
                    b68Var.Z[0].setText(hm7Var.b);
                }
                if (!TextUtils.isEmpty(hm7Var.d)) {
                    b68Var.Z[1].setText(hm7Var.d);
                }
                if (!TextUtils.isEmpty(hm7Var.c)) {
                    b68Var.Z[2].setText(hm7Var.c);
                }
                int i = hm7Var.n;
                if (i != 0) {
                    if (i == 1) {
                        b68Var.x = "male";
                        b68Var.Z[4].setText(qf6.M0(2131747222, null));
                    } else if (i == 2) {
                        b68Var.x = "female";
                        b68Var.Z[4].setText(qf6.M0(2131747283, null));
                    }
                }
                if (!TextUtils.isEmpty(hm7Var.m)) {
                    String str = hm7Var.m;
                    b68Var.s = str;
                    String str2 = (String) b68Var.Z0.get(str);
                    if (str2 != null) {
                        b68Var.Z[5].setText(str2);
                    }
                }
                if (!TextUtils.isEmpty(hm7Var.l)) {
                    String str3 = hm7Var.l;
                    b68Var.w = str3;
                    String str4 = (String) b68Var.Z0.get(str3);
                    if (str4 != null) {
                        b68Var.Z[6].setText(str4);
                    }
                }
                int i2 = hm7Var.k;
                if (i2 > 0 && hm7Var.j > 0 && hm7Var.i > 0) {
                    b68Var.Z[3].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i2), Integer.valueOf(hm7Var.j), Integer.valueOf(hm7Var.i)));
                    break;
                }
                break;
        }
    }

    @Override // lb1
    public final void w(String str) {
        switch (this.a) {
            case 20:
                String c = l11.c(str);
                if (!TextUtils.isEmpty(c)) {
                    ah7.s1(((up7) this.b).a).a2().a(c, null, new zm0((byte) 19));
                    break;
                } else {
                    pl.e3(new sk6((byte) 6));
                    break;
                }
        }
    }

    @Override // e4a
    public final void x() {
        byte b = this.a;
    }

    @Override // fd1
    public final FrameLayout y() {
        return (sgb) this.b;
    }

    @Override // fd1
    public final long z() {
        wdb wdbVar = ((sgb) this.b).f2;
        if (wdbVar == null) {
            return 0L;
        }
        return (long) (wdbVar.a0 * wdbVar.h0);
    }

    @Override // klc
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

    private final void e(hm7 hm7Var) {
    }

    @Override // o7
    public final void J() {
    }

    @Override // klc
    public final void onRenderedFirstFrame(ck ckVar) {
    }

    @Override // klc
    public final void onSeekFinished(ck ckVar) {
    }

    @Override // klc
    public final void onSeekStarted(ck ckVar) {
    }

    @Override // okb
    public final void reset() {
    }

    @Override // pja
    public final void u() {
    }

    public do4(MediaInfo mediaInfo) {
        this.a = (byte) 17;
        cy6 cy6Var = new cy6(mediaInfo, 0, true, Double.NaN, Double.POSITIVE_INFINITY, 0.0d, null, null);
        if (mediaInfo != null) {
            this.b = cy6Var;
        } else {
            pf6.i("media cannot be null.");
            throw null;
        }
    }

    public do4(JSONObject jSONObject) {
        this.a = (byte) 17;
        this.b = new cy6(jSONObject);
    }

    @Override // klc
    public final void onError(mlc mlcVar, Exception exc) {
    }

    public do4(byte b) {
        this.a = b;
        switch (b) {
            case 28:
                this.b = new Paint();
                break;
            default:
                this.b = new d38();
                break;
        }
    }

    public do4(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.a = (byte) 8;
        if (Build.VERSION.SDK_INT >= 25) {
            this.b = new cu5(uri, clipDescription, uri2);
        } else {
            this.b = new oo3((Object) uri, (Object) clipDescription, (Object) uri2, (byte) 12);
        }
    }

    public do4(Context context, Uri uri) {
        this.a = (byte) 1;
        this.b = context.getContentResolver().acquireUnstableContentProviderClient(uri);
    }

    public do4(Context context, dy4 dy4Var) {
        this.a = (byte) 3;
        this.b = new cy4(context, dy4Var);
    }

    public /* synthetic */ do4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // klc
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }
}
