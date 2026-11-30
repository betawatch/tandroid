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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class rc5 extends FrameLayout {
    public float a;
    public float b;
    public boolean c;
    public AnimatorSet d;
    public final qc5 e;
    public final wm3 f;
    public final /* synthetic */ float h;
    public final /* synthetic */ tc5 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rc5(tc5 tc5Var, Context context, float f) {
        super(context);
        this.n = tc5Var;
        this.h = f;
        this.e = new qc5(this);
        this.f = new wm3((byte) 15);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        Point point = hl.q;
        int i3 = point.x;
        tc5 tc5Var = this.n;
        if (i3 == tc5Var.K && tc5Var.L == point.y) {
            return;
        }
        tc5Var.K = i3;
        tc5Var.L = point.y;
        if (tc5Var.M < 0.0f) {
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("groupcallpipconfig", 0);
            this.n.M = sharedPreferences.getFloat("relativeX", 1.0f);
            this.n.N = sharedPreferences.getFloat("relativeY", 0.4f);
        }
        tc5 tc5Var2 = tc5.f0;
        if (tc5Var2 != null) {
            tc5 tc5Var3 = this.n;
            float f = tc5Var3.M;
            float f2 = tc5Var3.N;
            float f3 = -hl.M(36.0f);
            tc5Var2.s.x = (int) se4.A(point.x - (2.0f * f3), hl.M(105.0f), f, f3);
            tc5Var2.s.y = (int) ((point.y - hl.M(105.0f)) * f2);
            tc5Var2.i();
            rc5 rc5Var = tc5Var2.a;
            if (rc5Var.getParent() != null) {
                tc5Var2.n.updateViewLayout(rc5Var, tc5Var2.s);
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
        tc5 tc5Var;
        tc5 tc5Var2;
        zc5 zc5Var;
        ValueAnimator valueAnimator;
        boolean z3 = false;
        if (tc5.f0 == null) {
            return false;
        }
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        ViewParent parent = getParent();
        int action = motionEvent.getAction();
        if (action == 0) {
            getLocationOnScreen(this.n.I);
            tc5 tc5Var3 = this.n;
            int i = tc5Var3.I[0];
            WindowManager.LayoutParams layoutParams = tc5Var3.s;
            tc5Var3.S = i - layoutParams.x;
            tc5Var3.T = r5[1] - layoutParams.y;
            this.a = rawX;
            this.b = rawY;
            System.currentTimeMillis();
            hl.e3(this.e, 300L);
            tc5 tc5Var4 = this.n;
            WindowManager.LayoutParams layoutParams2 = tc5Var4.s;
            tc5Var4.Q = layoutParams2.x;
            tc5Var4.R = layoutParams2.y;
            tc5Var4.Z = true;
            tc5Var4.a();
            return true;
        }
        if (action != 1) {
            if (action == 2) {
                float f2 = rawX - this.a;
                float f3 = rawY - this.b;
                if (!this.n.Y) {
                    float f4 = (f3 * f3) + (f2 * f2);
                    float f5 = this.h;
                    if (f4 > f5 * f5) {
                        if (parent != null) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        }
                        hl.r(this.e);
                        tc5 tc5Var5 = this.n;
                        tc5Var5.Y = true;
                        tc5Var5.g(true);
                        this.n.f(false);
                        this.a = rawX;
                        this.b = rawY;
                        f2 = 0.0f;
                        f3 = 0.0f;
                    }
                }
                tc5 tc5Var6 = this.n;
                if (tc5Var6.Y) {
                    tc5Var6.Q += f2;
                    tc5Var6.R += f3;
                    this.a = rawX;
                    this.b = rawY;
                    tc5Var6.j();
                    float measuredWidth = (getMeasuredWidth() / 2.0f) + this.n.Q;
                    float measuredHeight = (getMeasuredHeight() / 2.0f) + this.n.R;
                    float measuredWidth2 = (r1.b.getMeasuredWidth() / 2.0f) + (r1.P - this.n.S);
                    float measuredHeight2 = (r5.b.getMeasuredHeight() / 2.0f) + (r5.O - this.n.T);
                    float f6 = measuredWidth - measuredWidth2;
                    float f7 = measuredHeight - measuredHeight2;
                    float f8 = (f7 * f7) + (f6 * f6);
                    if (f8 < hl.M(80.0f) * hl.M(80.0f)) {
                        f = 0.0f;
                        this.n.W.setRemoveAngle((((measuredWidth <= measuredWidth2 || measuredHeight >= measuredHeight2) && (measuredWidth >= measuredWidth2 || measuredHeight >= measuredHeight2)) ? 90.0d : 270.0d) - Math.toDegrees(Math.atan(f6 / f7)));
                        if (f8 < hl.M(50.0f) * hl.M(50.0f)) {
                            z = true;
                        } else {
                            z = false;
                            z2 = true;
                            tc5Var = this.n;
                            if (!tc5Var.H && tc5Var.c0 != z) {
                                tc5Var.c0 = z;
                                valueAnimator = tc5Var.e0;
                                if (valueAnimator != null) {
                                    valueAnimator.removeAllListeners();
                                    tc5Var.e0.cancel();
                                }
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(tc5Var.d0, !z ? 1.0f : f);
                                tc5Var.e0 = ofFloat;
                                ofFloat.addUpdateListener(new gi4((Object) tc5Var, (byte) 8));
                                tc5Var.e0.addListener(new jg4((byte) 5, tc5Var, z));
                                tc5Var.e0.setDuration(250L);
                                tc5Var.e0.setInterpolator(v43.f);
                                tc5Var.e0.start();
                            }
                            tc5Var2 = this.n;
                            zc5Var = tc5Var2.W;
                            if (tc5Var2.F != z2) {
                                tc5Var2.F = z2;
                                tc5Var2.c.invalidate();
                                if (!tc5Var2.H) {
                                    tc5Var2.x.K(z2 ? 33 : 0);
                                    tc5Var2.X.d();
                                }
                                if (z2) {
                                    try {
                                        zc5Var.performHapticFeedback(3, 2);
                                    } catch (Exception unused) {
                                    }
                                }
                            }
                            if (zc5Var.s != z2) {
                                zc5Var.invalidate();
                            }
                            zc5Var.s = z2;
                        }
                    } else {
                        f = 0.0f;
                        z = false;
                    }
                    z2 = z;
                    tc5Var = this.n;
                    if (!tc5Var.H) {
                        tc5Var.c0 = z;
                        valueAnimator = tc5Var.e0;
                        if (valueAnimator != null) {
                        }
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(tc5Var.d0, !z ? 1.0f : f);
                        tc5Var.e0 = ofFloat2;
                        ofFloat2.addUpdateListener(new gi4((Object) tc5Var, (byte) 8));
                        tc5Var.e0.addListener(new jg4((byte) 5, tc5Var, z));
                        tc5Var.e0.setDuration(250L);
                        tc5Var.e0.setInterpolator(v43.f);
                        tc5Var.e0.start();
                    }
                    tc5Var2 = this.n;
                    zc5Var = tc5Var2.W;
                    if (tc5Var2.F != z2) {
                    }
                    if (zc5Var.s != z2) {
                    }
                    zc5Var.s = z2;
                }
            }
            return true;
        }
        hl.r(this.f);
        hl.r(this.e);
        tc5 tc5Var7 = this.n;
        if (!tc5Var7.F) {
            tc5Var7.Z = false;
            tc5Var7.a();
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
                if (motionEvent.getAction() == 1 && !this.n.Y) {
                    if (VoIPService.getSharedInstance() == null) {
                        return false;
                    }
                    this.n.f(!r0.y);
                    return false;
                }
                z3 = false;
            }
            if (parent != null && this.n.Y) {
                parent.requestDisallowInterceptTouchEvent(z3);
                Point point = hl.q;
                int i2 = point.x;
                int i3 = point.y;
                float f9 = this.n.s.x;
                float measuredWidth3 = getMeasuredWidth() + f9;
                float f10 = this.n.s.y;
                float measuredHeight3 = getMeasuredHeight() + f10;
                this.d = new AnimatorSet();
                float f11 = -hl.M(36.0f);
                if (f9 < f11) {
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(this.n.s.x, f11);
                    ofFloat3.addUpdateListener(this.n.U);
                    this.d.playTogether(ofFloat3);
                    f9 = f11;
                } else if (measuredWidth3 > i2 - f11) {
                    float measuredWidth4 = (i2 - getMeasuredWidth()) - f11;
                    ValueAnimator ofFloat4 = ValueAnimator.ofFloat(this.n.s.x, measuredWidth4);
                    ofFloat4.addUpdateListener(this.n.U);
                    this.d.playTogether(ofFloat4);
                    f9 = measuredWidth4;
                }
                int M = hl.M(36.0f) + i3;
                if (f10 < hl.m - hl.M(36.0f)) {
                    float f12 = this.n.s.y;
                    f10 = hl.m - hl.M(36.0f);
                    ValueAnimator ofFloat5 = ValueAnimator.ofFloat(f12, f10);
                    ofFloat5.addUpdateListener(this.n.V);
                    this.d.playTogether(ofFloat5);
                } else if (measuredHeight3 > M) {
                    float f13 = this.n.s.y;
                    f10 = M - getMeasuredHeight();
                    ValueAnimator ofFloat6 = ValueAnimator.ofFloat(f13, f10);
                    ofFloat6.addUpdateListener(this.n.V);
                    this.d.playTogether(ofFloat6);
                }
                this.d.setDuration(150L).setInterpolator(v43.f);
                this.d.start();
                tc5 tc5Var8 = this.n;
                if (tc5Var8.M >= 0.0f) {
                    float[] fArr = tc5Var8.J;
                    float f14 = point.x;
                    float f15 = point.y;
                    float f16 = -hl.M(36.0f);
                    fArr[0] = (f9 - f16) / ((f14 - (f16 * 2.0f)) - hl.M(105.0f));
                    fArr[1] = f10 / (f15 - hl.M(105.0f));
                    fArr[0] = Math.min(1.0f, Math.max(0.0f, fArr[0]));
                    fArr[1] = Math.min(1.0f, Math.max(0.0f, fArr[1]));
                    SharedPreferences.Editor edit = a.b.getSharedPreferences("groupcallpipconfig", 0).edit();
                    tc5 tc5Var9 = this.n;
                    float f17 = tc5Var9.J[0];
                    tc5Var9.M = f17;
                    SharedPreferences.Editor putFloat = edit.putFloat("relativeX", f17);
                    tc5 tc5Var10 = this.n;
                    float f18 = tc5Var10.J[1];
                    tc5Var10.N = f18;
                    putFloat.putFloat("relativeY", f18).apply();
                }
            }
            tc5 tc5Var11 = this.n;
            tc5Var11.Y = false;
            tc5Var11.g(false);
            return true;
        }
        if (this.c && VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().setMicMute(true, false, false);
        }
        this.c = false;
        tc5 tc5Var12 = this.n;
        s59 s59Var = tc5Var12.X;
        p59 p59Var = tc5Var12.x;
        zc zcVar = tc5Var12.b;
        rc5 rc5Var = tc5Var12.a;
        b81 b81Var = tc5Var12.c;
        tc5 tc5Var13 = tc5.f0;
        if (tc5Var13 == null) {
            return false;
        }
        tc5Var12.H = true;
        tc5.g0 = true;
        tc5Var12.W.I = true;
        tc5Var13.f(false);
        float measuredWidth5 = (rc5Var.getMeasuredWidth() / 2.0f) + tc5Var12.s.x;
        float measuredWidth6 = ((zcVar.getMeasuredWidth() / 2.0f) + (tc5Var12.P - tc5Var12.S)) - measuredWidth5;
        float measuredHeight4 = ((zcVar.getMeasuredHeight() / 2.0f) + (tc5Var12.O - tc5Var12.T)) - ((rc5Var.getMeasuredHeight() / 2.0f) + tc5Var12.s.y);
        tc5 tc5Var14 = tc5.f0;
        WindowManager windowManager = tc5Var14.n;
        rc5 rc5Var2 = tc5Var14.a;
        zc zcVar2 = tc5Var14.b;
        FrameLayout frameLayout = tc5Var14.d;
        a81 a81Var = tc5Var14.e;
        tc5Var12.e();
        tc5.f0 = null;
        AnimatorSet animatorSet = new AnimatorSet();
        int i4 = p59Var.b0;
        long m = i4 < 33 ? (long) (((1.0f - (i4 / 33.0f)) * p59Var.m()) / 2.0f) : 0L;
        float f19 = tc5Var12.s.x;
        ValueAnimator ofFloat7 = ValueAnimator.ofFloat(f19, measuredWidth6 + f19);
        ofFloat7.addUpdateListener(tc5Var12.U);
        ValueAnimator duration = ofFloat7.setDuration(250L);
        v43 v43Var = v43.f;
        duration.setInterpolator(v43Var);
        animatorSet.playTogether(ofFloat7);
        float f20 = tc5Var12.s.y;
        ValueAnimator ofFloat8 = ValueAnimator.ofFloat(f20, (f20 + measuredHeight4) - hl.M(30.0f), tc5Var12.s.y + measuredHeight4);
        ofFloat8.addUpdateListener(tc5Var12.V);
        ofFloat8.setDuration(250L).setInterpolator(v43Var);
        animatorSet.playTogether(ofFloat8);
        float[] fArr2 = {rc5Var2.getScaleX(), 0.1f};
        Property property = View.SCALE_X;
        animatorSet.playTogether(ObjectAnimator.ofFloat(rc5Var2, (Property<rc5, Float>) property, fArr2).setDuration(180L));
        float[] fArr3 = {rc5Var2.getScaleY(), 0.1f};
        Property property2 = View.SCALE_Y;
        animatorSet.playTogether(ObjectAnimator.ofFloat(rc5Var2, (Property<rc5, Float>) property2, fArr3).setDuration(180L));
        Property property3 = View.ALPHA;
        ObjectAnimator ofFloat9 = ObjectAnimator.ofFloat(rc5Var2, (Property<rc5, Float>) property3, 1.0f, 0.0f);
        ofFloat9.setStartDelay(245L);
        ofFloat9.setDuration(105L);
        animatorSet.playTogether(ofFloat9);
        hl.e3(new wm3((byte) 14), 370L);
        long j = m + 530;
        ObjectAnimator ofFloat10 = ObjectAnimator.ofFloat(b81Var, (Property<b81, Float>) property, 1.0f, 1.05f);
        ofFloat10.setDuration(j);
        v43 v43Var2 = v43.j;
        ofFloat10.setInterpolator(v43Var2);
        animatorSet.playTogether(ofFloat10);
        ObjectAnimator ofFloat11 = ObjectAnimator.ofFloat(b81Var, (Property<b81, Float>) property2, 1.0f, 1.05f);
        ofFloat11.setDuration(j);
        ofFloat11.setInterpolator(v43Var2);
        animatorSet.playTogether(ofFloat11);
        ObjectAnimator ofFloat12 = ObjectAnimator.ofFloat(b81Var, (Property<b81, Float>) property, 1.0f, 0.3f);
        ofFloat12.setStartDelay(j);
        ofFloat12.setDuration(350L);
        v43 v43Var3 = v43.h;
        ofFloat12.setInterpolator(v43Var3);
        animatorSet.playTogether(ofFloat12);
        ObjectAnimator ofFloat13 = ObjectAnimator.ofFloat(b81Var, (Property<b81, Float>) property2, 1.0f, 0.3f);
        ofFloat13.setStartDelay(j);
        ofFloat13.setDuration(350L);
        ofFloat13.setInterpolator(v43Var3);
        animatorSet.playTogether(ofFloat13);
        ObjectAnimator ofFloat14 = ObjectAnimator.ofFloat(b81Var, (Property<b81, Float>) View.TRANSLATION_Y, 0.0f, hl.M(60.0f));
        ofFloat14.setStartDelay(j);
        ofFloat14.setDuration(350L);
        ofFloat14.setInterpolator(v43Var3);
        animatorSet.playTogether(ofFloat14);
        ObjectAnimator ofFloat15 = ObjectAnimator.ofFloat(b81Var, (Property<b81, Float>) property3, 1.0f, 0.0f);
        ofFloat15.setStartDelay(j);
        ofFloat15.setDuration(350L);
        ofFloat15.setInterpolator(v43Var3);
        animatorSet.playTogether(ofFloat15);
        animatorSet.addListener(new sc5(tc5Var12, rc5Var2, zcVar2, windowManager, frameLayout, a81Var));
        animatorSet.start();
        p59Var.K(66);
        s59Var.i();
        s59Var.d();
        return false;
    }
}
