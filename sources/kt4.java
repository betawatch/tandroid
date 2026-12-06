// default package

import android.animation.AnimatorSet;
import android.content.ClipDescription;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.TextureView;
import android.view.VelocityTracker;
import android.view.View;
import android.widget.ImageView;
import com.google.android.gms.cast.MediaInfo;
import j$.util.DesugarCollections;
import java.io.IOException;
import java.io.StringWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.regex.Pattern;
import org.json.JSONObject;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class kt4 implements t9, jc6, mfa, oy4, ip6, w5a, t2a, jmb, qb1, z19, uk8, d63, yf8, nmc, c31, dm0, l35 {
    public final /* synthetic */ byte a;
    public final Object b;

    public kt4(Context context, e27 e27Var) {
        this.a = (byte) 14;
        d27 d27Var = ((u17) e27Var.b).c;
        DesugarCollections.synchronizedSet(new HashSet());
        if (Build.VERSION.SDK_INT >= 29) {
            this.b = new nt6(context, d27Var);
        } else {
            this.b = new mt6(context, d27Var);
        }
    }

    @Override // oy4
    public final void A() {
        wr1 wr1Var = (wr1) this.b;
        View view = wr1Var.a;
        if (view != null) {
            view.setPressed(false);
            wr1Var.a.setSelected(false);
        }
        View view2 = wr1Var.n;
        if (view2 == null || wr1Var.d) {
            return;
        }
        view2.callOnClick();
        wr1Var.d = true;
    }

    @Override // l35
    public final void B(float f, float f2, float f3, float f4, Canvas canvas) {
        kz8 kz8Var = (kz8) this.b;
        RectF rectF = kz8Var.q;
        m35 m35Var = kz8Var.h;
        if (kz8Var.b == null) {
            return;
        }
        m35Var.b.set(kz8Var.f);
        rectF.set(f, f2, f3, f4);
        m35Var.a(0.0f, 0.0f, 1.0f, canvas, rectF);
    }

    @Override // qb1
    public final void C(String str) {
        String c = q11.c(str);
        if (TextUtils.isEmpty(c)) {
            ul.e3(new hl6((byte) 6));
        } else {
            qh7.s1(((kq7) this.b).a).a2().a(c, null, new en0((byte) 19));
        }
    }

    @Override // t2a
    public final qm6 C0() {
        return null;
    }

    @Override // jc6
    public final void D(int i, int i2) {
        ((ie9) this.b).n(i, i2, null);
    }

    @Override // dm0
    public final int D0() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        rm0 rm0Var = profileActivity.a6;
        return qo2.f(profileActivity.m2(), 352321535, rm0Var.a(rm0Var.d));
    }

    @Override // dm0
    public final int D1() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        rm0 rm0Var = profileActivity.a6;
        return svb.r1(profileActivity.m2(), rm0Var.a(rm0Var.b));
    }

    public final ClipDescription E() {
        return ((ru5) this.b).getDescription();
    }

    @Override // dm0
    public final float E0() {
        return -1.0f;
    }

    public final void F() {
        fl5 fl5Var = (fl5) this.b;
        int i = fl5Var.I - 1;
        fl5Var.I = i;
        if (i > 0) {
            return;
        }
        int i2 = 0;
        for (em5 em5Var : fl5Var.K) {
            em5Var.f();
            i2 += em5Var.Z.a;
        }
        l9c[] l9cVarArr = new l9c[i2];
        int i3 = 0;
        for (em5 em5Var2 : fl5Var.K) {
            em5Var2.f();
            int i4 = em5Var2.Z.a;
            int i5 = 0;
            while (i5 < i4) {
                em5Var2.f();
                l9cVarArr[i3] = em5Var2.Z.a(i5);
                i5++;
                i3++;
            }
        }
        fl5Var.J = new m9c(l9cVarArr);
        fl5Var.H.a(fl5Var);
    }

    @Override // d63
    public final void F0() {
        ye8 ye8Var = ((ze8) this.b).a;
        if (ye8Var != null) {
            PhotoViewer photoViewer = ((kh8) ye8Var).a;
            if (photoViewer.d2 == 1) {
                photoViewer.H2 = true;
                photoViewer.B2();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x025d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean G(MotionEvent motionEvent) {
        boolean z;
        MotionEvent motionEvent2;
        MotionEvent motionEvent3;
        boolean onFling;
        ry4 ry4Var;
        boolean z2;
        qy4 qy4Var = (qy4) this.b;
        int i = qy4.w;
        ry4 ry4Var2 = qy4Var.f;
        d1 d1Var = qy4Var.e;
        int action = motionEvent.getAction();
        VelocityTracker velocityTracker = qy4Var.v;
        if (velocityTracker == null) {
            velocityTracker = VelocityTracker.obtain();
            qy4Var.v = velocityTracker;
        }
        velocityTracker.addMovement(motionEvent);
        int i2 = action & yt7.d4;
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
            if (qy4Var.g != null && ry4Var2.a()) {
                boolean hasMessages = d1Var.hasMessages(3);
                if (hasMessages) {
                    d1Var.removeMessages(3);
                }
                MotionEvent motionEvent4 = qy4Var.m;
                if (motionEvent4 != null && (motionEvent3 = qy4Var.n) != null && hasMessages && qy4Var.l && motionEvent.getEventTime() - motionEvent3.getEventTime() <= 220) {
                    int x = ((int) motionEvent4.getX()) - ((int) motionEvent.getX());
                    int y = ((int) motionEvent4.getY()) - ((int) motionEvent.getY());
                    if ((y * y) + (x * x) < qy4Var.b) {
                        qy4Var.o = true;
                        z = qy4Var.g.onDoubleTap(qy4Var.m) | qy4Var.g.onDoubleTapEvent(motionEvent);
                        qy4Var.p = f4;
                        qy4Var.r = f4;
                        qy4Var.q = f5;
                        qy4Var.s = f5;
                        motionEvent2 = qy4Var.m;
                        if (motionEvent2 != null) {
                            motionEvent2.recycle();
                        }
                        qy4Var.m = MotionEvent.obtain(motionEvent);
                        qy4Var.k = true;
                        qy4Var.l = true;
                        qy4Var.h = true;
                        qy4Var.j = false;
                        qy4Var.i = false;
                        if (qy4Var.t) {
                            d1Var.removeMessages(2);
                            d1Var.sendEmptyMessageAtTime(2, qy4Var.m.getDownTime() + i + qy4Var.u);
                        }
                        d1Var.sendEmptyMessageAtTime(1, qy4Var.m.getDownTime() + i);
                        return z | ry4Var2.onDown(motionEvent);
                    }
                }
                d1Var.sendEmptyMessageDelayed(3, 220L);
            }
            z = false;
            qy4Var.p = f4;
            qy4Var.r = f4;
            qy4Var.q = f5;
            qy4Var.s = f5;
            motionEvent2 = qy4Var.m;
            if (motionEvent2 != null) {
            }
            qy4Var.m = MotionEvent.obtain(motionEvent);
            qy4Var.k = true;
            qy4Var.l = true;
            qy4Var.h = true;
            qy4Var.j = false;
            qy4Var.i = false;
            if (qy4Var.t) {
            }
            d1Var.sendEmptyMessageAtTime(1, qy4Var.m.getDownTime() + i);
            return z | ry4Var2.onDown(motionEvent);
        }
        if (i2 == 1) {
            qy4Var.h = false;
            MotionEvent obtain = MotionEvent.obtain(motionEvent);
            if (qy4Var.o) {
                onFling = qy4Var.g.onDoubleTapEvent(motionEvent);
            } else {
                if (qy4Var.j) {
                    d1Var.removeMessages(3);
                    qy4Var.j = false;
                } else if (qy4Var.k) {
                    boolean onSingleTapUp = ry4Var2.onSingleTapUp(motionEvent);
                    if (qy4Var.i && (ry4Var = qy4Var.g) != null) {
                        ry4Var.onSingleTapConfirmed(motionEvent);
                    }
                    onFling = onSingleTapUp;
                } else {
                    VelocityTracker velocityTracker2 = qy4Var.v;
                    int pointerId = motionEvent.getPointerId(0);
                    velocityTracker2.computeCurrentVelocity(1000, qy4Var.d);
                    float yVelocity = velocityTracker2.getYVelocity(pointerId);
                    float xVelocity = velocityTracker2.getXVelocity(pointerId);
                    if (Math.abs(yVelocity) > qy4Var.c || Math.abs(xVelocity) > qy4Var.c) {
                        onFling = ry4Var2.onFling(qy4Var.m, motionEvent, xVelocity, yVelocity);
                    }
                }
                onFling = false;
            }
            MotionEvent motionEvent5 = qy4Var.n;
            if (motionEvent5 != null) {
                motionEvent5.recycle();
            }
            qy4Var.n = obtain;
            VelocityTracker velocityTracker3 = qy4Var.v;
            if (velocityTracker3 != null) {
                velocityTracker3.recycle();
                qy4Var.v = null;
            }
            qy4Var.o = false;
            qy4Var.i = false;
            d1Var.removeMessages(1);
            d1Var.removeMessages(2);
            return onFling;
        }
        if (i2 != 2) {
            if (i2 == 3) {
                d1Var.removeMessages(1);
                d1Var.removeMessages(2);
                d1Var.removeMessages(3);
                qy4Var.v.recycle();
                qy4Var.v = null;
                qy4Var.o = false;
                qy4Var.h = false;
                qy4Var.k = false;
                qy4Var.l = false;
                qy4Var.i = false;
                if (qy4Var.j) {
                    qy4Var.j = false;
                    return false;
                }
            } else if (i2 == 5) {
                qy4Var.p = f4;
                qy4Var.r = f4;
                qy4Var.q = f5;
                qy4Var.s = f5;
                d1Var.removeMessages(1);
                d1Var.removeMessages(2);
                d1Var.removeMessages(3);
                qy4Var.o = false;
                qy4Var.k = false;
                qy4Var.l = false;
                qy4Var.i = false;
                if (qy4Var.j) {
                    qy4Var.j = false;
                    return false;
                }
            } else if (i2 == 6) {
                qy4Var.p = f4;
                qy4Var.r = f4;
                qy4Var.q = f5;
                qy4Var.s = f5;
                qy4Var.v.computeCurrentVelocity(1000, qy4Var.d);
                int actionIndex2 = motionEvent.getActionIndex();
                int pointerId2 = motionEvent.getPointerId(actionIndex2);
                float xVelocity2 = qy4Var.v.getXVelocity(pointerId2);
                float yVelocity2 = qy4Var.v.getYVelocity(pointerId2);
                for (int i4 = 0; i4 < pointerCount; i4++) {
                    if (i4 != actionIndex2) {
                        int pointerId3 = motionEvent.getPointerId(i4);
                        if ((qy4Var.v.getYVelocity(pointerId3) * yVelocity2) + (qy4Var.v.getXVelocity(pointerId3) * xVelocity2) < 0.0f) {
                            qy4Var.v.clear();
                            return false;
                        }
                    }
                }
            }
        } else if (!qy4Var.j) {
            float f6 = qy4Var.p - f4;
            float f7 = qy4Var.q - f5;
            if (qy4Var.o) {
                return qy4Var.g.onDoubleTapEvent(motionEvent);
            }
            if (qy4Var.k) {
                int i5 = (int) (f4 - qy4Var.r);
                int i6 = (int) (f5 - qy4Var.s);
                int i7 = (i6 * i6) + (i5 * i5);
                if (i7 > qy4Var.a) {
                    z2 = ry4Var2.onScroll(qy4Var.m, motionEvent, f6, f7);
                    qy4Var.p = f4;
                    qy4Var.q = f5;
                    qy4Var.k = false;
                    d1Var.removeMessages(3);
                    d1Var.removeMessages(1);
                    d1Var.removeMessages(2);
                } else {
                    z2 = false;
                }
                if (i7 > qy4Var.a) {
                    qy4Var.l = false;
                }
                return z2;
            }
            if (Math.abs(f6) >= 1.0f || Math.abs(f7) >= 1.0f) {
                boolean onScroll = ry4Var2.onScroll(qy4Var.m, motionEvent, f6, f7);
                qy4Var.p = f4;
                qy4Var.q = f5;
                return onScroll;
            }
        }
        return false;
    }

    @Override // dm0
    public final float G0() {
        return -1.0f;
    }

    @Override // qb1
    public final boolean L(String str, jb1 jb1Var) {
        return false;
    }

    @Override // dm0
    public final int U() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        rm0 rm0Var = profileActivity.a6;
        return qo2.f(profileActivity.m2(), 553648127, rm0Var.a(rm0Var.c));
    }

    @Override // t2a
    public final qm6 V0() {
        return null;
    }

    @Override // t2a
    public final void W1(ArrayList arrayList) {
        g67 g67Var = (g67) this.b;
        String str = g67Var.a0;
        if (str != null) {
            g67Var.U(str, g67Var.d0, g67Var.e0, g67Var.c0, g67Var.b0);
        }
    }

    @Override // d63
    public final void X() {
        ye8 ye8Var = ((ze8) this.b).a;
        if (ye8Var != null) {
            ((kh8) ye8Var).a.f0.invalidate();
        }
    }

    @Override // dm0
    public final int a2() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        rm0 rm0Var = profileActivity.a6;
        return svb.r1(profileActivity.m2(), rm0Var.a(rm0Var.e));
    }

    @Override // uk8
    public final void b(k97 k97Var) {
        ((ujb) ((dd8) this.b).q1).f(true);
    }

    @Override // c31
    public final void c(d31 d31Var, n21 n21Var, ys0 ys0Var, o62 o62Var) {
        ((qk8) this.b).g(true, n21Var, ys0Var, o62Var);
    }

    @Override // qb1
    public final String c0() {
        return null;
    }

    public final sy6 d() {
        sy6 sy6Var = (sy6) this.b;
        if (sy6Var.a == null) {
            eg6.i("media cannot be null.");
            return null;
        }
        if (!Double.isNaN(sy6Var.d) && sy6Var.d < 0.0d) {
            eg6.i("startTime cannot be negative or NaN.");
            return null;
        }
        if (Double.isNaN(sy6Var.e)) {
            eg6.i("playbackDuration cannot be NaN.");
            return null;
        }
        if (!Double.isNaN(sy6Var.f) && sy6Var.f >= 0.0d) {
            return sy6Var;
        }
        eg6.i("preloadTime cannot be negative or Nan.");
        return null;
    }

    @Override // yf8
    public final void e() {
        hg8 hg8Var = (hg8) this.b;
        hg8Var.a.c0();
        hg8Var.b.c0();
    }

    @Override // jc6
    public final void f(int i, int i2) {
        ((ie9) this.b).j(i, i2);
    }

    @Override // w5a
    public final CharSequence getContentDescription() {
        StringBuilder sb = new StringBuilder();
        r83 r83Var = (r83) this.b;
        sb.append((Object) r83Var.a.getText());
        sb.append(" ");
        sb.append((Object) r83Var.b.getText());
        return sb.toString();
    }

    @Override // z19
    public final void h() {
        ((cw7) this.b).a();
    }

    @Override // w5a
    public final int h0() {
        return 0;
    }

    @Override // ip6
    public final Object i(Object obj, Object obj2) {
        return ((kv4) this.b).apply(obj2);
    }

    @Override // nmc
    public final void invalidate() {
        ((PhotoViewer) this.b).f0.invalidate();
    }

    @Override // t9
    public final void j(Object obj) {
        s9 s9Var = (s9) obj;
        pt4 pt4Var = (pt4) this.b;
        lt4 lt4Var = (lt4) pt4Var.F.pollFirst();
        if (lt4Var == null) {
            Log.w("FragmentManager", "No IntentSenders were started for " + this);
            return;
        }
        String str = lt4Var.a;
        int i = lt4Var.b;
        ks4 n = pt4Var.c.n(str);
        if (n != null) {
            n.x(i, s9Var.a, s9Var.b);
            return;
        }
        Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str);
    }

    @Override // d63
    public final void j0(boolean z) {
        ((ze8) this.b).c.setAspectLock(z);
    }

    @Override // uk8
    public final TextureView k() {
        return null;
    }

    @Override // jc6
    public final void l(int i, int i2) {
        ((ie9) this.b).p(i, i2);
    }

    @Override // uk8
    public final void m(k97 k97Var) {
        ((ujb) ((dd8) this.b).q1).f(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0064  */
    @Override // w5a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n(boolean z, float f) {
        int i;
        float B;
        int i2;
        int i3;
        r83 r83Var = (r83) this.b;
        if (f <= 0.25f) {
            B = f10.B(f, 0.25f, 536576.0f, 512000.0f);
        } else {
            float f2 = f - 0.25f;
            if (f2 < 0.25f) {
                B = f10.B(f2, 0.25f, 9437184.0f, 1048576.0f);
            } else {
                float f3 = f2 - 0.25f;
                if (f3 > 0.25f) {
                    i = (int) ((((f3 - 0.25f) / 0.25f) * 1.9922944E9f) + 1.048576E8f);
                    long j = i;
                    r83Var.b.setText(fg6.a0("AutodownloadSizeLimitUpTo", null, 2131753757, ul.j0(j, false, false)));
                    r83Var.d = j;
                    osb[] osbVarArr = r83Var.h;
                    AnimatorSet[] animatorSetArr = r83Var.n;
                    i2 = r83Var.e;
                    i3 = r83Var.r.videosRow;
                    if (i2 != i3) {
                        r83Var.f.setText(fg6.a0("AutoDownloadPreloadVideoInfo", null, 2131753795, ul.j0(j, false, false)));
                        boolean z2 = i > 2097152;
                        if (z2 != osbVarArr[0].isEnabled()) {
                            ArrayList arrayList = new ArrayList();
                            osbVarArr[0].e(arrayList, z2);
                            AnimatorSet animatorSet = animatorSetArr[0];
                            if (animatorSet != null) {
                                animatorSet.cancel();
                                animatorSetArr[0] = null;
                            }
                            AnimatorSet animatorSet2 = new AnimatorSet();
                            animatorSetArr[0] = animatorSet2;
                            animatorSet2.playTogether(arrayList);
                            animatorSetArr[0].addListener(new ji2(r83Var, (byte) 6));
                            animatorSetArr[0].setDuration(150L);
                            animatorSetArr[0].start();
                            return;
                        }
                        return;
                    }
                    return;
                }
                B = f10.B(f3, 0.25f, 9.437184E7f, 1.048576E7f);
            }
        }
        i = (int) B;
        long j2 = i;
        r83Var.b.setText(fg6.a0("AutodownloadSizeLimitUpTo", null, 2131753757, ul.j0(j2, false, false)));
        r83Var.d = j2;
        osb[] osbVarArr2 = r83Var.h;
        AnimatorSet[] animatorSetArr2 = r83Var.n;
        i2 = r83Var.e;
        i3 = r83Var.r.videosRow;
        if (i2 != i3) {
        }
    }

    @Override // jmb
    public final /* synthetic */ zlb o(int i, int i2, byte[] bArr) {
        return to9.c(this, bArr, i2);
    }

    @Override // oy4
    public final boolean onDown(MotionEvent motionEvent) {
        wr1 wr1Var = (wr1) this.b;
        View view = wr1Var.a;
        if (view != null) {
            view.setPressed(true);
            wr1Var.a.setSelected(true);
            wr1Var.a.drawableHotspotChanged(motionEvent.getX(), motionEvent.getY());
        }
        return true;
    }

    @Override // oy4
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    @Override // oy4
    public final void onLongPress(MotionEvent motionEvent) {
        wr1 wr1Var = (wr1) this.b;
        gw1 gw1Var = wr1Var.x;
        if (wr1Var.a != null) {
            gw1Var.i9 = ie0.b(gw1Var, wr1Var.w, gw1Var.l6, gw1Var.c(), gw1Var.Da);
            o8 o8Var = gw1Var.i9;
            if (o8Var != null) {
                wr1Var.b = o8Var;
                o8Var.setOnDismissListener(new z6(wr1Var, (byte) 3));
                gw1Var.A0.G0();
                gw1Var.C0.R = false;
                ImageView imageView = wr1Var.w;
                gw1Var.Ob(imageView);
                gw1Var.y6(false, imageView != gw1Var.y1, 0.3f);
                gw1Var.G7(false);
                rt1 rt1Var = gw1Var.O3;
                if (rt1Var != null) {
                    rt1Var.d(1, true);
                }
                UndoView undoView = gw1Var.N3;
                if (undoView != null) {
                    undoView.d(1, true);
                }
                ts1 ts1Var = gw1Var.a0;
                if (ts1Var == null || ts1Var.getEditField() == null) {
                    return;
                }
                gw1Var.a0.getEditField().setAllowDrawCursor(false);
            }
        }
    }

    @Override // oy4
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    @Override // oy4
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        View view;
        wr1 wr1Var = (wr1) this.b;
        if (wr1Var.e || (view = wr1Var.a) == null) {
            return false;
        }
        view.callOnClick();
        wr1Var.e = true;
        return true;
    }

    @Override // t2a
    public final void p(int i) {
        ((g67) this.b).f();
    }

    @Override // mfa
    public final void q(nfa nfaVar) {
        fl5 fl5Var = (fl5) this.b;
        fl5Var.H.q(fl5Var);
    }

    @Override // dm0
    public final float q1() {
        return 0.0f;
    }

    @Override // yf8
    public final void r(String str) {
        ((hg8) this.b).m0(str);
    }

    @Override // dm0
    public final int r1() {
        return 0;
    }

    @Override // jmb
    public final void s(byte[] bArr, int i, int i2, imb imbVar, ov2 ov2Var) {
        p63 a;
        r48 r48Var = (r48) this.b;
        r48Var.L(i2 + i, bArr);
        r48Var.N(i);
        ArrayList arrayList = new ArrayList();
        while (r48Var.a() > 0) {
            u4f.e("Incomplete Mp4Webvtt Top Level box header found.", r48Var.a() >= 8);
            int m = r48Var.m() - 8;
            if (r48Var.m() == 1987343459) {
                CharSequence charSequence = null;
                o63 o63Var = null;
                while (m > 0) {
                    u4f.e("Incomplete vtt cue box header found.", m >= 8);
                    int m2 = r48Var.m();
                    int m3 = r48Var.m();
                    int i3 = m2 - 8;
                    byte[] bArr2 = r48Var.a;
                    int i4 = r48Var.b;
                    String str = dkc.a;
                    String str2 = new String(bArr2, i4, i3, StandardCharsets.UTF_8);
                    r48Var.O(i3);
                    m = (m - 8) - i3;
                    if (m3 == 1937011815) {
                        d8d d8dVar = new d8d();
                        e8d.e(str2, d8dVar);
                        o63Var = d8dVar.a();
                    } else if (m3 == 1885436268) {
                        charSequence = e8d.f(null, str2.trim(), Collections.EMPTY_LIST);
                    }
                }
                if (charSequence == null) {
                    charSequence = "";
                }
                if (o63Var != null) {
                    o63Var.a = charSequence;
                    o63Var.b = null;
                    a = o63Var.a();
                } else {
                    Pattern pattern = e8d.a;
                    d8d d8dVar2 = new d8d();
                    d8dVar2.c = charSequence;
                    a = d8dVar2.a().a();
                }
                arrayList.add(a);
            } else {
                r48Var.O(m);
            }
        }
        ov2Var.accept(new s63(-9223372036854775807L, -9223372036854775807L, arrayList));
    }

    @Override // dm0
    public final int s0() {
        return 0;
    }

    @Override // t2a
    public final boolean s1(int i) {
        return true;
    }

    @Override // jc6
    public final void t(int i, int i2) {
        ((ie9) this.b).q(i, i2);
    }

    @Override // jmb
    public final int u() {
        return 2;
    }

    @Override // c31
    public final void v(d31 d31Var, n21 n21Var, o21 o21Var, yw ywVar) {
        ((qk8) this.b).g(false, n21Var, o21Var, ywVar);
    }

    public final void w(Runnable runnable) {
        Runnable runnable2 = (Runnable) ((HashMap) this.b).remove(runnable);
        if (runnable2 != null) {
            ul.r(runnable2);
        }
    }

    public final void y() {
        HashMap hashMap = (HashMap) this.b;
        Iterator it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            ul.r((Runnable) ((Map.Entry) it.next()).getValue());
        }
        hashMap.clear();
    }

    public final String z(Object obj) {
        StringWriter stringWriter = new StringWriter();
        try {
            g16 g16Var = (g16) this.b;
            m16 m16Var = new m16(stringWriter, g16Var.a, g16Var.b, g16Var.c, g16Var.d);
            m16Var.h(obj);
            m16Var.j();
            m16Var.b.flush();
        } catch (IOException unused) {
        }
        return stringWriter.toString();
    }

    @Override // d63
    public final void z0(boolean z) {
        ye8 ye8Var = ((ze8) this.b).a;
        if (ye8Var != null) {
            ((kh8) ye8Var).b(z);
        }
    }

    @Override // z19
    public final void g(kw7 kw7Var) {
    }

    @Override // qb1
    public final void onDismiss() {
    }

    @Override // jmb
    public final void reset() {
    }

    @Override // qb1
    public final void w0(ym7 ym7Var) {
    }

    @Override // w5a
    public final void x() {
    }

    public kt4(MediaInfo mediaInfo) {
        this.a = (byte) 15;
        sy6 sy6Var = new sy6(mediaInfo, 0, true, Double.NaN, Double.POSITIVE_INFINITY, 0.0d, null, null);
        if (mediaInfo != null) {
            this.b = sy6Var;
        } else {
            eg6.i("media cannot be null.");
            throw null;
        }
    }

    public kt4(JSONObject jSONObject) {
        this.a = (byte) 15;
        this.b = new sy6(jSONObject);
    }

    public kt4(byte b) {
        this.a = b;
        switch (b) {
            case 26:
                this.b = new HashMap();
                break;
            default:
                this.b = new r48();
                break;
        }
    }

    public kt4(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.a = (byte) 6;
        if (Build.VERSION.SDK_INT >= 25) {
            this.b = new qu5(uri, clipDescription, uri2);
        } else {
            this.b = new uo3((Object) uri, (Object) clipDescription, (Object) uri2, (byte) 12);
        }
    }

    public kt4(Context context, ry4 ry4Var) {
        this.a = (byte) 1;
        this.b = new qy4(context, ry4Var);
    }

    public /* synthetic */ kt4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
