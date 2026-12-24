// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.WindowManager;
import android.widget.FrameLayout;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class dn5 extends FrameLayout {
    public float a;
    public float b;
    public boolean c;
    public AnimatorSet d;
    public final cn5 e;
    public final xs3 f;
    public final /* synthetic */ float h;
    public final /* synthetic */ fn5 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dn5(fn5 fn5Var, Context context, float f) {
        super(context);
        this.n = fn5Var;
        this.h = f;
        this.e = new cn5(this);
        this.f = new xs3((byte) 14);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        Point point = cn.q;
        int i3 = point.x;
        fn5 fn5Var = this.n;
        if (i3 == fn5Var.N && fn5Var.O == point.y) {
            return;
        }
        fn5Var.N = i3;
        fn5Var.O = point.y;
        if (fn5Var.P < 0.0f) {
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("groupcallpipconfig", 0);
            this.n.P = sharedPreferences.getFloat("relativeX", 1.0f);
            this.n.Q = sharedPreferences.getFloat("relativeY", 0.4f);
        }
        fn5 fn5Var2 = fn5.i0;
        if (fn5Var2 != null) {
            fn5 fn5Var3 = this.n;
            float f = fn5Var3.P;
            float f2 = fn5Var3.Q;
            float f3 = -cn.M(36.0f);
            fn5Var2.s.x = (int) rl4.z(point.x - (2.0f * f3), cn.M(105.0f), f, f3);
            fn5Var2.s.y = (int) ((point.y - cn.M(105.0f)) * f2);
            fn5Var2.i();
            dn5 dn5Var = fn5Var2.a;
            if (dn5Var.getParent() != null) {
                fn5Var2.n.updateViewLayout(dn5Var, fn5Var2.s);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0024, code lost:
    
        if (r5 != 3) goto L65;
     */
    /* JADX WARN: Removed duplicated region for block: B:39:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0196  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float f;
        boolean z;
        boolean z2;
        fn5 fn5Var;
        fn5 fn5Var2;
        kn5 kn5Var;
        ValueAnimator valueAnimator;
        boolean z3 = false;
        if (fn5.i0 == null) {
            return false;
        }
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        ViewParent parent = getParent();
        int action = motionEvent.getAction();
        if (action == 0) {
            getLocationOnScreen(this.n.L);
            fn5 fn5Var3 = this.n;
            int i = fn5Var3.L[0];
            WindowManager.LayoutParams layoutParams = fn5Var3.s;
            fn5Var3.V = i - layoutParams.x;
            fn5Var3.W = r5[1] - layoutParams.y;
            this.a = rawX;
            this.b = rawY;
            System.currentTimeMillis();
            cn.h3(this.e, 300L);
            fn5 fn5Var4 = this.n;
            WindowManager.LayoutParams layoutParams2 = fn5Var4.s;
            fn5Var4.T = layoutParams2.x;
            fn5Var4.U = layoutParams2.y;
            fn5Var4.c0 = true;
            fn5Var4.a();
            return true;
        }
        if (action != 1) {
            if (action == 2) {
                float f2 = rawX - this.a;
                float f3 = rawY - this.b;
                if (!this.n.b0) {
                    float f4 = (f3 * f3) + (f2 * f2);
                    float f5 = this.h;
                    if (f4 > f5 * f5) {
                        if (parent != null) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        }
                        cn.r(this.e);
                        fn5 fn5Var5 = this.n;
                        fn5Var5.b0 = true;
                        fn5Var5.g(true);
                        this.n.f(false);
                        this.a = rawX;
                        this.b = rawY;
                        f2 = 0.0f;
                        f3 = 0.0f;
                    }
                }
                fn5 fn5Var6 = this.n;
                if (fn5Var6.b0) {
                    fn5Var6.T += f2;
                    fn5Var6.U += f3;
                    this.a = rawX;
                    this.b = rawY;
                    fn5Var6.j();
                    float measuredWidth = (getMeasuredWidth() / 2.0f) + this.n.T;
                    float measuredHeight = (getMeasuredHeight() / 2.0f) + this.n.U;
                    float measuredWidth2 = (r1.b.getMeasuredWidth() / 2.0f) + (r1.S - this.n.V);
                    float measuredHeight2 = (r5.b.getMeasuredHeight() / 2.0f) + (r5.R - this.n.W);
                    float f6 = measuredWidth - measuredWidth2;
                    float f7 = measuredHeight - measuredHeight2;
                    float f8 = (f7 * f7) + (f6 * f6);
                    if (f8 < cn.M(80.0f) * cn.M(80.0f)) {
                        f = 0.0f;
                        this.n.Z.setRemoveAngle((((measuredWidth <= measuredWidth2 || measuredHeight >= measuredHeight2) && (measuredWidth >= measuredWidth2 || measuredHeight >= measuredHeight2)) ? 90.0d : 270.0d) - Math.toDegrees(Math.atan(f6 / f7)));
                        if (f8 < cn.M(50.0f) * cn.M(50.0f)) {
                            z = true;
                        } else {
                            z = false;
                            z2 = true;
                            fn5Var = this.n;
                            if (!fn5Var.K && fn5Var.f0 != z) {
                                fn5Var.f0 = z;
                                valueAnimator = fn5Var.h0;
                                if (valueAnimator != null) {
                                    valueAnimator.removeAllListeners();
                                    fn5Var.h0.cancel();
                                }
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(fn5Var.g0, !z ? 1.0f : f);
                                fn5Var.h0 = ofFloat;
                                ofFloat.addUpdateListener(new nh4((Object) fn5Var, (byte) 19));
                                fn5Var.h0.addListener(new yp4((byte) 4, fn5Var, z));
                                fn5Var.h0.setDuration(250L);
                                fn5Var.h0.setInterpolator(m93.f);
                                fn5Var.h0.start();
                            }
                            fn5Var2 = this.n;
                            kn5Var = fn5Var2.Z;
                            if (fn5Var2.I != z2) {
                                fn5Var2.I = z2;
                                fn5Var2.c.invalidate();
                                if (!fn5Var2.K) {
                                    fn5Var2.x.L(z2 ? 33 : 0);
                                    fn5Var2.a0.d();
                                }
                                if (z2) {
                                    try {
                                        kn5Var.performHapticFeedback(3, 2);
                                    } catch (Exception unused) {
                                    }
                                }
                            }
                            if (kn5Var.s != z2) {
                                kn5Var.invalidate();
                            }
                            kn5Var.s = z2;
                        }
                    } else {
                        f = 0.0f;
                        z = false;
                    }
                    z2 = z;
                    fn5Var = this.n;
                    if (!fn5Var.K) {
                        fn5Var.f0 = z;
                        valueAnimator = fn5Var.h0;
                        if (valueAnimator != null) {
                        }
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(fn5Var.g0, !z ? 1.0f : f);
                        fn5Var.h0 = ofFloat2;
                        ofFloat2.addUpdateListener(new nh4((Object) fn5Var, (byte) 19));
                        fn5Var.h0.addListener(new yp4((byte) 4, fn5Var, z));
                        fn5Var.h0.setDuration(250L);
                        fn5Var.h0.setInterpolator(m93.f);
                        fn5Var.h0.start();
                    }
                    fn5Var2 = this.n;
                    kn5Var = fn5Var2.Z;
                    if (fn5Var2.I != z2) {
                    }
                    if (kn5Var.s != z2) {
                    }
                    kn5Var.s = z2;
                }
            }
            return true;
        }
        cn.r(this.f);
        cn.r(this.e);
        fn5 fn5Var7 = this.n;
        if (!fn5Var7.I) {
            fn5Var7.c0 = false;
            fn5Var7.a();
            if (this.c) {
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().setMicMute(true, false, false);
                    try {
                        performHapticFeedback(3, 2);
                    } catch (Exception unused2) {
                    }
                }
                this.c = false;
            } else {
                if (motionEvent.getAction() == 1 && !this.n.b0) {
                    if (VoIPService.getSharedInstance() == null) {
                        return false;
                    }
                    this.n.f(!r0.y);
                    return false;
                }
                z3 = false;
            }
            if (parent != null && this.n.b0) {
                parent.requestDisallowInterceptTouchEvent(z3);
                Point point = cn.q;
                int i2 = point.x;
                int i3 = point.y;
                float f9 = this.n.s.x;
                float measuredWidth3 = getMeasuredWidth() + f9;
                float f10 = this.n.s.y;
                float measuredHeight3 = getMeasuredHeight() + f10;
                this.d = new AnimatorSet();
                float f11 = -cn.M(36.0f);
                if (f9 < f11) {
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(this.n.s.x, f11);
                    ofFloat3.addUpdateListener(this.n.X);
                    this.d.playTogether(ofFloat3);
                    f9 = f11;
                } else if (measuredWidth3 > i2 - f11) {
                    float measuredWidth4 = (i2 - getMeasuredWidth()) - f11;
                    ValueAnimator ofFloat4 = ValueAnimator.ofFloat(this.n.s.x, measuredWidth4);
                    ofFloat4.addUpdateListener(this.n.X);
                    this.d.playTogether(ofFloat4);
                    f9 = measuredWidth4;
                }
                int M = cn.M(36.0f) + i3;
                if (f10 < cn.m - cn.M(36.0f)) {
                    float f12 = this.n.s.y;
                    f10 = cn.m - cn.M(36.0f);
                    ValueAnimator ofFloat5 = ValueAnimator.ofFloat(f12, f10);
                    ofFloat5.addUpdateListener(this.n.Y);
                    this.d.playTogether(ofFloat5);
                } else if (measuredHeight3 > M) {
                    float f13 = this.n.s.y;
                    f10 = M - getMeasuredHeight();
                    ValueAnimator ofFloat6 = ValueAnimator.ofFloat(f13, f10);
                    ofFloat6.addUpdateListener(this.n.Y);
                    this.d.playTogether(ofFloat6);
                }
                this.d.setDuration(150L).setInterpolator(m93.f);
                this.d.start();
                fn5 fn5Var8 = this.n;
                if (fn5Var8.P >= 0.0f) {
                    float[] fArr = fn5Var8.M;
                    float f14 = point.x;
                    float f15 = point.y;
                    float f16 = -cn.M(36.0f);
                    fArr[0] = (f9 - f16) / ((f14 - (f16 * 2.0f)) - cn.M(105.0f));
                    fArr[1] = f10 / (f15 - cn.M(105.0f));
                    fArr[0] = Math.min(1.0f, Math.max(0.0f, fArr[0]));
                    fArr[1] = Math.min(1.0f, Math.max(0.0f, fArr[1]));
                    SharedPreferences.Editor edit = a.b.getSharedPreferences("groupcallpipconfig", 0).edit();
                    fn5 fn5Var9 = this.n;
                    float f17 = fn5Var9.M[0];
                    fn5Var9.P = f17;
                    SharedPreferences.Editor putFloat = edit.putFloat("relativeX", f17);
                    fn5 fn5Var10 = this.n;
                    float f18 = fn5Var10.M[1];
                    fn5Var10.Q = f18;
                    putFloat.putFloat("relativeY", f18).apply();
                }
            }
            fn5 fn5Var11 = this.n;
            fn5Var11.b0 = false;
            fn5Var11.g(false);
            return true;
        }
        if (this.c && VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().setMicMute(true, false, false);
        }
        this.c = false;
        fn5 fn5Var12 = this.n;
        yj9 yj9Var = fn5Var12.a0;
        vj9 vj9Var = fn5Var12.x;
        me meVar = fn5Var12.b;
        dn5 dn5Var = fn5Var12.a;
        eb1 eb1Var = fn5Var12.c;
        fn5 fn5Var13 = fn5.i0;
        if (fn5Var13 == null) {
            return false;
        }
        fn5Var12.K = true;
        fn5.j0 = true;
        fn5Var12.Z.L = true;
        fn5Var13.f(false);
        float measuredWidth5 = (dn5Var.getMeasuredWidth() / 2.0f) + fn5Var12.s.x;
        float measuredWidth6 = ((meVar.getMeasuredWidth() / 2.0f) + (fn5Var12.S - fn5Var12.V)) - measuredWidth5;
        float measuredHeight4 = ((meVar.getMeasuredHeight() / 2.0f) + (fn5Var12.R - fn5Var12.W)) - ((dn5Var.getMeasuredHeight() / 2.0f) + fn5Var12.s.y);
        fn5 fn5Var14 = fn5.i0;
        WindowManager windowManager = fn5Var14.n;
        dn5 dn5Var2 = fn5Var14.a;
        me meVar2 = fn5Var14.b;
        FrameLayout frameLayout = fn5Var14.d;
        db1 db1Var = fn5Var14.e;
        fn5Var12.e();
        fn5.i0 = null;
        AnimatorSet animatorSet = new AnimatorSet();
        int i4 = vj9Var.e0;
        long n = i4 < 33 ? (long) (((1.0f - (i4 / 33.0f)) * vj9Var.n()) / 2.0f) : 0L;
        float f19 = fn5Var12.s.x;
        ValueAnimator ofFloat7 = ValueAnimator.ofFloat(f19, measuredWidth6 + f19);
        ofFloat7.addUpdateListener(fn5Var12.X);
        ValueAnimator duration = ofFloat7.setDuration(250L);
        m93 m93Var = m93.f;
        duration.setInterpolator(m93Var);
        animatorSet.playTogether(ofFloat7);
        float f20 = fn5Var12.s.y;
        ValueAnimator ofFloat8 = ValueAnimator.ofFloat(f20, (f20 + measuredHeight4) - cn.M(30.0f), fn5Var12.s.y + measuredHeight4);
        ofFloat8.addUpdateListener(fn5Var12.Y);
        ofFloat8.setDuration(250L).setInterpolator(m93Var);
        animatorSet.playTogether(ofFloat8);
        float[] fArr2 = {dn5Var2.getScaleX(), 0.1f};
        Property property = View.SCALE_X;
        animatorSet.playTogether(ObjectAnimator.ofFloat(dn5Var2, (Property<dn5, Float>) property, fArr2).setDuration(180L));
        float[] fArr3 = {dn5Var2.getScaleY(), 0.1f};
        Property property2 = View.SCALE_Y;
        animatorSet.playTogether(ObjectAnimator.ofFloat(dn5Var2, (Property<dn5, Float>) property2, fArr3).setDuration(180L));
        Property property3 = View.ALPHA;
        ObjectAnimator ofFloat9 = ObjectAnimator.ofFloat(dn5Var2, (Property<dn5, Float>) property3, 1.0f, 0.0f);
        ofFloat9.setStartDelay(245L);
        ofFloat9.setDuration(105L);
        animatorSet.playTogether(ofFloat9);
        cn.h3(new xs3((byte) 13), 370L);
        long j = n + 530;
        ObjectAnimator ofFloat10 = ObjectAnimator.ofFloat(eb1Var, (Property<eb1, Float>) property, 1.0f, 1.05f);
        ofFloat10.setDuration(j);
        m93 m93Var2 = m93.j;
        ofFloat10.setInterpolator(m93Var2);
        animatorSet.playTogether(ofFloat10);
        ObjectAnimator ofFloat11 = ObjectAnimator.ofFloat(eb1Var, (Property<eb1, Float>) property2, 1.0f, 1.05f);
        ofFloat11.setDuration(j);
        ofFloat11.setInterpolator(m93Var2);
        animatorSet.playTogether(ofFloat11);
        ObjectAnimator ofFloat12 = ObjectAnimator.ofFloat(eb1Var, (Property<eb1, Float>) property, 1.0f, 0.3f);
        ofFloat12.setStartDelay(j);
        ofFloat12.setDuration(350L);
        m93 m93Var3 = m93.h;
        ofFloat12.setInterpolator(m93Var3);
        animatorSet.playTogether(ofFloat12);
        ObjectAnimator ofFloat13 = ObjectAnimator.ofFloat(eb1Var, (Property<eb1, Float>) property2, 1.0f, 0.3f);
        ofFloat13.setStartDelay(j);
        ofFloat13.setDuration(350L);
        ofFloat13.setInterpolator(m93Var3);
        animatorSet.playTogether(ofFloat13);
        ObjectAnimator ofFloat14 = ObjectAnimator.ofFloat(eb1Var, (Property<eb1, Float>) View.TRANSLATION_Y, 0.0f, cn.M(60.0f));
        ofFloat14.setStartDelay(j);
        ofFloat14.setDuration(350L);
        ofFloat14.setInterpolator(m93Var3);
        animatorSet.playTogether(ofFloat14);
        ObjectAnimator ofFloat15 = ObjectAnimator.ofFloat(eb1Var, (Property<eb1, Float>) property3, 1.0f, 0.0f);
        ofFloat15.setStartDelay(j);
        ofFloat15.setDuration(350L);
        ofFloat15.setInterpolator(m93Var3);
        animatorSet.playTogether(ofFloat15);
        animatorSet.addListener(new en5(fn5Var12, dn5Var2, meVar2, windowManager, frameLayout, db1Var));
        animatorSet.start();
        vj9Var.L(66);
        yj9Var.i();
        yj9Var.d();
        return false;
    }
}
