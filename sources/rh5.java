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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class rh5 extends FrameLayout {
    public float a;
    public float b;
    public boolean c;
    public AnimatorSet d;
    public final ru3 e;
    public final xq3 f;
    public final /* synthetic */ float h;
    public final /* synthetic */ th5 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rh5(th5 th5Var, Context context, float f) {
        super(context);
        this.n = th5Var;
        this.h = f;
        this.e = new ru3(this, (byte) 16);
        this.f = new xq3((byte) 13);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        Point point = nm.q;
        int i3 = point.x;
        th5 th5Var = this.n;
        if (i3 == th5Var.N && th5Var.O == point.y) {
            return;
        }
        th5Var.N = i3;
        th5Var.O = point.y;
        if (th5Var.P < 0.0f) {
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("groupcallpipconfig", 0);
            this.n.P = sharedPreferences.getFloat("relativeX", 1.0f);
            this.n.Q = sharedPreferences.getFloat("relativeY", 0.4f);
        }
        th5 th5Var2 = th5.i0;
        if (th5Var2 != null) {
            th5 th5Var3 = this.n;
            float f = th5Var3.P;
            float f2 = th5Var3.Q;
            float f3 = -nm.M(36.0f);
            th5Var2.s.x = (int) sh4.z(point.x - (2.0f * f3), nm.M(105.0f), f, f3);
            th5Var2.s.y = (int) ((point.y - nm.M(105.0f)) * f2);
            th5Var2.i();
            rh5 rh5Var = th5Var2.a;
            if (rh5Var.getParent() != null) {
                th5Var2.n.updateViewLayout(rh5Var, th5Var2.s);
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
        th5 th5Var;
        th5 th5Var2;
        xh5 xh5Var;
        ValueAnimator valueAnimator;
        boolean z3 = false;
        if (th5.i0 == null) {
            return false;
        }
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        ViewParent parent = getParent();
        int action = motionEvent.getAction();
        if (action == 0) {
            getLocationOnScreen(this.n.L);
            th5 th5Var3 = this.n;
            int i = th5Var3.L[0];
            WindowManager.LayoutParams layoutParams = th5Var3.s;
            th5Var3.V = i - layoutParams.x;
            th5Var3.W = r5[1] - layoutParams.y;
            this.a = rawX;
            this.b = rawY;
            System.currentTimeMillis();
            nm.i3(this.e, 300L);
            th5 th5Var4 = this.n;
            WindowManager.LayoutParams layoutParams2 = th5Var4.s;
            th5Var4.T = layoutParams2.x;
            th5Var4.U = layoutParams2.y;
            th5Var4.c0 = true;
            th5Var4.a();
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
                        nm.r(this.e);
                        th5 th5Var5 = this.n;
                        th5Var5.b0 = true;
                        th5Var5.g(true);
                        this.n.f(false);
                        this.a = rawX;
                        this.b = rawY;
                        f2 = 0.0f;
                        f3 = 0.0f;
                    }
                }
                th5 th5Var6 = this.n;
                if (th5Var6.b0) {
                    th5Var6.T += f2;
                    th5Var6.U += f3;
                    this.a = rawX;
                    this.b = rawY;
                    th5Var6.j();
                    float measuredWidth = (getMeasuredWidth() / 2.0f) + this.n.T;
                    float measuredHeight = (getMeasuredHeight() / 2.0f) + this.n.U;
                    float measuredWidth2 = (r1.b.getMeasuredWidth() / 2.0f) + (r1.S - this.n.V);
                    float measuredHeight2 = (r5.b.getMeasuredHeight() / 2.0f) + (r5.R - this.n.W);
                    float f6 = measuredWidth - measuredWidth2;
                    float f7 = measuredHeight - measuredHeight2;
                    float f8 = (f7 * f7) + (f6 * f6);
                    if (f8 < nm.M(80.0f) * nm.M(80.0f)) {
                        f = 0.0f;
                        this.n.Z.setRemoveAngle((((measuredWidth <= measuredWidth2 || measuredHeight >= measuredHeight2) && (measuredWidth >= measuredWidth2 || measuredHeight >= measuredHeight2)) ? 90.0d : 270.0d) - Math.toDegrees(Math.atan(f6 / f7)));
                        if (f8 < nm.M(50.0f) * nm.M(50.0f)) {
                            z = true;
                        } else {
                            z = false;
                            z2 = true;
                            th5Var = this.n;
                            if (!th5Var.K && th5Var.f0 != z) {
                                th5Var.f0 = z;
                                valueAnimator = th5Var.h0;
                                if (valueAnimator != null) {
                                    valueAnimator.removeAllListeners();
                                    th5Var.h0.cancel();
                                }
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(th5Var.g0, !z ? 1.0f : f);
                                th5Var.h0 = ofFloat;
                                ofFloat.addUpdateListener(new od4((Object) th5Var, (byte) 20));
                                th5Var.h0.addListener(new wl4(th5Var, z, (byte) 4));
                                th5Var.h0.setDuration(250L);
                                th5Var.h0.setInterpolator(i63.f);
                                th5Var.h0.start();
                            }
                            th5Var2 = this.n;
                            xh5Var = th5Var2.Z;
                            if (th5Var2.I != z2) {
                                th5Var2.I = z2;
                                th5Var2.c.invalidate();
                                if (!th5Var2.K) {
                                    th5Var2.x.L(z2 ? 33 : 0);
                                    th5Var2.a0.d();
                                }
                                if (z2) {
                                    try {
                                        xh5Var.performHapticFeedback(3, 2);
                                    } catch (Exception unused) {
                                    }
                                }
                            }
                            if (xh5Var.s != z2) {
                                xh5Var.invalidate();
                            }
                            xh5Var.s = z2;
                        }
                    } else {
                        f = 0.0f;
                        z = false;
                    }
                    z2 = z;
                    th5Var = this.n;
                    if (!th5Var.K) {
                        th5Var.f0 = z;
                        valueAnimator = th5Var.h0;
                        if (valueAnimator != null) {
                        }
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(th5Var.g0, !z ? 1.0f : f);
                        th5Var.h0 = ofFloat2;
                        ofFloat2.addUpdateListener(new od4((Object) th5Var, (byte) 20));
                        th5Var.h0.addListener(new wl4(th5Var, z, (byte) 4));
                        th5Var.h0.setDuration(250L);
                        th5Var.h0.setInterpolator(i63.f);
                        th5Var.h0.start();
                    }
                    th5Var2 = this.n;
                    xh5Var = th5Var2.Z;
                    if (th5Var2.I != z2) {
                    }
                    if (xh5Var.s != z2) {
                    }
                    xh5Var.s = z2;
                }
            }
            return true;
        }
        nm.r(this.f);
        nm.r(this.e);
        th5 th5Var7 = this.n;
        if (!th5Var7.I) {
            th5Var7.c0 = false;
            th5Var7.a();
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
                Point point = nm.q;
                int i2 = point.x;
                int i3 = point.y;
                float f9 = this.n.s.x;
                float measuredWidth3 = getMeasuredWidth() + f9;
                float f10 = this.n.s.y;
                float measuredHeight3 = getMeasuredHeight() + f10;
                this.d = new AnimatorSet();
                float f11 = -nm.M(36.0f);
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
                int M = nm.M(36.0f) + i3;
                if (f10 < nm.m - nm.M(36.0f)) {
                    float f12 = this.n.s.y;
                    f10 = nm.m - nm.M(36.0f);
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
                this.d.setDuration(150L).setInterpolator(i63.f);
                this.d.start();
                th5 th5Var8 = this.n;
                if (th5Var8.P >= 0.0f) {
                    float[] fArr = th5Var8.M;
                    float f14 = point.x;
                    float f15 = point.y;
                    float f16 = -nm.M(36.0f);
                    fArr[0] = (f9 - f16) / ((f14 - (f16 * 2.0f)) - nm.M(105.0f));
                    fArr[1] = f10 / (f15 - nm.M(105.0f));
                    fArr[0] = Math.min(1.0f, Math.max(0.0f, fArr[0]));
                    fArr[1] = Math.min(1.0f, Math.max(0.0f, fArr[1]));
                    SharedPreferences.Editor edit = a.b.getSharedPreferences("groupcallpipconfig", 0).edit();
                    th5 th5Var9 = this.n;
                    float f17 = th5Var9.M[0];
                    th5Var9.P = f17;
                    SharedPreferences.Editor putFloat = edit.putFloat("relativeX", f17);
                    th5 th5Var10 = this.n;
                    float f18 = th5Var10.M[1];
                    th5Var10.Q = f18;
                    putFloat.putFloat("relativeY", f18).apply();
                }
            }
            th5 th5Var11 = this.n;
            th5Var11.b0 = false;
            th5Var11.g(false);
            return true;
        }
        if (this.c && VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().setMicMute(true, false, false);
        }
        this.c = false;
        th5 th5Var12 = this.n;
        lc9 lc9Var = th5Var12.a0;
        ic9 ic9Var = th5Var12.x;
        ie ieVar = th5Var12.b;
        rh5 rh5Var = th5Var12.a;
        u91 u91Var = th5Var12.c;
        th5 th5Var13 = th5.i0;
        if (th5Var13 == null) {
            return false;
        }
        th5Var12.K = true;
        th5.j0 = true;
        th5Var12.Z.L = true;
        th5Var13.f(false);
        float measuredWidth5 = (rh5Var.getMeasuredWidth() / 2.0f) + th5Var12.s.x;
        float measuredWidth6 = ((ieVar.getMeasuredWidth() / 2.0f) + (th5Var12.S - th5Var12.V)) - measuredWidth5;
        float measuredHeight4 = ((ieVar.getMeasuredHeight() / 2.0f) + (th5Var12.R - th5Var12.W)) - ((rh5Var.getMeasuredHeight() / 2.0f) + th5Var12.s.y);
        th5 th5Var14 = th5.i0;
        WindowManager windowManager = th5Var14.n;
        rh5 rh5Var2 = th5Var14.a;
        ie ieVar2 = th5Var14.b;
        FrameLayout frameLayout = th5Var14.d;
        t91 t91Var = th5Var14.e;
        th5Var12.e();
        th5.i0 = null;
        AnimatorSet animatorSet = new AnimatorSet();
        int i4 = ic9Var.e0;
        long n = i4 < 33 ? (long) (((1.0f - (i4 / 33.0f)) * ic9Var.n()) / 2.0f) : 0L;
        float f19 = th5Var12.s.x;
        ValueAnimator ofFloat7 = ValueAnimator.ofFloat(f19, measuredWidth6 + f19);
        ofFloat7.addUpdateListener(th5Var12.X);
        ValueAnimator duration = ofFloat7.setDuration(250L);
        i63 i63Var = i63.f;
        duration.setInterpolator(i63Var);
        animatorSet.playTogether(ofFloat7);
        float f20 = th5Var12.s.y;
        ValueAnimator ofFloat8 = ValueAnimator.ofFloat(f20, (f20 + measuredHeight4) - nm.M(30.0f), th5Var12.s.y + measuredHeight4);
        ofFloat8.addUpdateListener(th5Var12.Y);
        ofFloat8.setDuration(250L).setInterpolator(i63Var);
        animatorSet.playTogether(ofFloat8);
        float[] fArr2 = {rh5Var2.getScaleX(), 0.1f};
        Property property = View.SCALE_X;
        animatorSet.playTogether(ObjectAnimator.ofFloat(rh5Var2, (Property<rh5, Float>) property, fArr2).setDuration(180L));
        float[] fArr3 = {rh5Var2.getScaleY(), 0.1f};
        Property property2 = View.SCALE_Y;
        animatorSet.playTogether(ObjectAnimator.ofFloat(rh5Var2, (Property<rh5, Float>) property2, fArr3).setDuration(180L));
        Property property3 = View.ALPHA;
        ObjectAnimator ofFloat9 = ObjectAnimator.ofFloat(rh5Var2, (Property<rh5, Float>) property3, 1.0f, 0.0f);
        ofFloat9.setStartDelay(245L);
        ofFloat9.setDuration(105L);
        animatorSet.playTogether(ofFloat9);
        nm.i3(new xq3((byte) 12), 370L);
        long j = n + 530;
        ObjectAnimator ofFloat10 = ObjectAnimator.ofFloat(u91Var, (Property<u91, Float>) property, 1.0f, 1.05f);
        ofFloat10.setDuration(j);
        i63 i63Var2 = i63.j;
        ofFloat10.setInterpolator(i63Var2);
        animatorSet.playTogether(ofFloat10);
        ObjectAnimator ofFloat11 = ObjectAnimator.ofFloat(u91Var, (Property<u91, Float>) property2, 1.0f, 1.05f);
        ofFloat11.setDuration(j);
        ofFloat11.setInterpolator(i63Var2);
        animatorSet.playTogether(ofFloat11);
        ObjectAnimator ofFloat12 = ObjectAnimator.ofFloat(u91Var, (Property<u91, Float>) property, 1.0f, 0.3f);
        ofFloat12.setStartDelay(j);
        ofFloat12.setDuration(350L);
        i63 i63Var3 = i63.h;
        ofFloat12.setInterpolator(i63Var3);
        animatorSet.playTogether(ofFloat12);
        ObjectAnimator ofFloat13 = ObjectAnimator.ofFloat(u91Var, (Property<u91, Float>) property2, 1.0f, 0.3f);
        ofFloat13.setStartDelay(j);
        ofFloat13.setDuration(350L);
        ofFloat13.setInterpolator(i63Var3);
        animatorSet.playTogether(ofFloat13);
        ObjectAnimator ofFloat14 = ObjectAnimator.ofFloat(u91Var, (Property<u91, Float>) View.TRANSLATION_Y, 0.0f, nm.M(60.0f));
        ofFloat14.setStartDelay(j);
        ofFloat14.setDuration(350L);
        ofFloat14.setInterpolator(i63Var3);
        animatorSet.playTogether(ofFloat14);
        ObjectAnimator ofFloat15 = ObjectAnimator.ofFloat(u91Var, (Property<u91, Float>) property3, 1.0f, 0.0f);
        ofFloat15.setStartDelay(j);
        ofFloat15.setDuration(350L);
        ofFloat15.setInterpolator(i63Var3);
        animatorSet.playTogether(ofFloat15);
        animatorSet.addListener(new sh5(th5Var12, rh5Var2, ieVar2, windowManager, frameLayout, t91Var));
        animatorSet.start();
        ic9Var.L(66);
        lc9Var.i();
        lc9Var.d();
        return false;
    }
}
