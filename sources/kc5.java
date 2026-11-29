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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class kc5 extends FrameLayout {
    public float a;
    public float b;
    public boolean c;
    public AnimatorSet d;
    public final jc5 e;
    public final qn3 f;
    public final /* synthetic */ float h;
    public final /* synthetic */ mc5 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kc5(mc5 mc5Var, Context context, float f) {
        super(context);
        this.n = mc5Var;
        this.h = f;
        this.e = new jc5(this);
        this.f = new qn3((byte) 15);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        Point point = hm.q;
        int i3 = point.x;
        mc5 mc5Var = this.n;
        if (i3 == mc5Var.K && mc5Var.L == point.y) {
            return;
        }
        mc5Var.K = i3;
        mc5Var.L = point.y;
        if (mc5Var.M < 0.0f) {
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("groupcallpipconfig", 0);
            this.n.M = sharedPreferences.getFloat("relativeX", 1.0f);
            this.n.N = sharedPreferences.getFloat("relativeY", 0.4f);
        }
        mc5 mc5Var2 = mc5.f0;
        if (mc5Var2 != null) {
            mc5 mc5Var3 = this.n;
            float f = mc5Var3.M;
            float f2 = mc5Var3.N;
            float f3 = -hm.L(36.0f);
            mc5Var2.s.x = (int) te4.A(point.x - (2.0f * f3), hm.L(105.0f), f, f3);
            mc5Var2.s.y = (int) ((point.y - hm.L(105.0f)) * f2);
            mc5Var2.i();
            kc5 kc5Var = mc5Var2.a;
            if (kc5Var.getParent() != null) {
                mc5Var2.n.updateViewLayout(kc5Var, mc5Var2.s);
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
        mc5 mc5Var;
        mc5 mc5Var2;
        rc5 rc5Var;
        ValueAnimator valueAnimator;
        boolean z3 = false;
        if (mc5.f0 == null) {
            return false;
        }
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        ViewParent parent = getParent();
        int action = motionEvent.getAction();
        if (action == 0) {
            getLocationOnScreen(this.n.I);
            mc5 mc5Var3 = this.n;
            int i = mc5Var3.I[0];
            WindowManager.LayoutParams layoutParams = mc5Var3.s;
            mc5Var3.S = i - layoutParams.x;
            mc5Var3.T = r5[1] - layoutParams.y;
            this.a = rawX;
            this.b = rawY;
            System.currentTimeMillis();
            hm.d3(this.e, 300L);
            mc5 mc5Var4 = this.n;
            WindowManager.LayoutParams layoutParams2 = mc5Var4.s;
            mc5Var4.Q = layoutParams2.x;
            mc5Var4.R = layoutParams2.y;
            mc5Var4.Z = true;
            mc5Var4.a();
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
                        hm.r(this.e);
                        mc5 mc5Var5 = this.n;
                        mc5Var5.Y = true;
                        mc5Var5.g(true);
                        this.n.f(false);
                        this.a = rawX;
                        this.b = rawY;
                        f2 = 0.0f;
                        f3 = 0.0f;
                    }
                }
                mc5 mc5Var6 = this.n;
                if (mc5Var6.Y) {
                    mc5Var6.Q += f2;
                    mc5Var6.R += f3;
                    this.a = rawX;
                    this.b = rawY;
                    mc5Var6.j();
                    float measuredWidth = (getMeasuredWidth() / 2.0f) + this.n.Q;
                    float measuredHeight = (getMeasuredHeight() / 2.0f) + this.n.R;
                    float measuredWidth2 = (r1.b.getMeasuredWidth() / 2.0f) + (r1.P - this.n.S);
                    float measuredHeight2 = (r5.b.getMeasuredHeight() / 2.0f) + (r5.O - this.n.T);
                    float f6 = measuredWidth - measuredWidth2;
                    float f7 = measuredHeight - measuredHeight2;
                    float f8 = (f7 * f7) + (f6 * f6);
                    if (f8 < hm.L(80.0f) * hm.L(80.0f)) {
                        f = 0.0f;
                        this.n.W.setRemoveAngle((((measuredWidth <= measuredWidth2 || measuredHeight >= measuredHeight2) && (measuredWidth >= measuredWidth2 || measuredHeight >= measuredHeight2)) ? 90.0d : 270.0d) - Math.toDegrees(Math.atan(f6 / f7)));
                        if (f8 < hm.L(50.0f) * hm.L(50.0f)) {
                            z = true;
                        } else {
                            z = false;
                            z2 = true;
                            mc5Var = this.n;
                            if (!mc5Var.H && mc5Var.c0 != z) {
                                mc5Var.c0 = z;
                                valueAnimator = mc5Var.e0;
                                if (valueAnimator != null) {
                                    valueAnimator.removeAllListeners();
                                    mc5Var.e0.cancel();
                                }
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(mc5Var.d0, !z ? 1.0f : f);
                                mc5Var.e0 = ofFloat;
                                ofFloat.addUpdateListener(new ah4(mc5Var, (byte) 9));
                                mc5Var.e0.addListener(new kg4((byte) 5, mc5Var, z));
                                mc5Var.e0.setDuration(250L);
                                mc5Var.e0.setInterpolator(r53.f);
                                mc5Var.e0.start();
                            }
                            mc5Var2 = this.n;
                            rc5Var = mc5Var2.W;
                            if (mc5Var2.F != z2) {
                                mc5Var2.F = z2;
                                mc5Var2.c.invalidate();
                                if (!mc5Var2.H) {
                                    mc5Var2.x.K(z2 ? 33 : 0);
                                    mc5Var2.X.d();
                                }
                                if (z2) {
                                    try {
                                        rc5Var.performHapticFeedback(3, 2);
                                    } catch (Exception unused) {
                                    }
                                }
                            }
                            if (rc5Var.s != z2) {
                                rc5Var.invalidate();
                            }
                            rc5Var.s = z2;
                        }
                    } else {
                        f = 0.0f;
                        z = false;
                    }
                    z2 = z;
                    mc5Var = this.n;
                    if (!mc5Var.H) {
                        mc5Var.c0 = z;
                        valueAnimator = mc5Var.e0;
                        if (valueAnimator != null) {
                        }
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(mc5Var.d0, !z ? 1.0f : f);
                        mc5Var.e0 = ofFloat2;
                        ofFloat2.addUpdateListener(new ah4(mc5Var, (byte) 9));
                        mc5Var.e0.addListener(new kg4((byte) 5, mc5Var, z));
                        mc5Var.e0.setDuration(250L);
                        mc5Var.e0.setInterpolator(r53.f);
                        mc5Var.e0.start();
                    }
                    mc5Var2 = this.n;
                    rc5Var = mc5Var2.W;
                    if (mc5Var2.F != z2) {
                    }
                    if (rc5Var.s != z2) {
                    }
                    rc5Var.s = z2;
                }
            }
            return true;
        }
        hm.r(this.f);
        hm.r(this.e);
        mc5 mc5Var7 = this.n;
        if (!mc5Var7.F) {
            mc5Var7.Z = false;
            mc5Var7.a();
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
                Point point = hm.q;
                int i2 = point.x;
                int i3 = point.y;
                float f9 = this.n.s.x;
                float measuredWidth3 = getMeasuredWidth() + f9;
                float f10 = this.n.s.y;
                float measuredHeight3 = getMeasuredHeight() + f10;
                this.d = new AnimatorSet();
                float f11 = -hm.L(36.0f);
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
                int L = hm.L(36.0f) + i3;
                if (f10 < hm.m - hm.L(36.0f)) {
                    float f12 = this.n.s.y;
                    f10 = hm.m - hm.L(36.0f);
                    ValueAnimator ofFloat5 = ValueAnimator.ofFloat(f12, f10);
                    ofFloat5.addUpdateListener(this.n.V);
                    this.d.playTogether(ofFloat5);
                } else if (measuredHeight3 > L) {
                    float f13 = this.n.s.y;
                    f10 = L - getMeasuredHeight();
                    ValueAnimator ofFloat6 = ValueAnimator.ofFloat(f13, f10);
                    ofFloat6.addUpdateListener(this.n.V);
                    this.d.playTogether(ofFloat6);
                }
                this.d.setDuration(150L).setInterpolator(r53.f);
                this.d.start();
                mc5 mc5Var8 = this.n;
                if (mc5Var8.M >= 0.0f) {
                    float[] fArr = mc5Var8.J;
                    float f14 = point.x;
                    float f15 = point.y;
                    float f16 = -hm.L(36.0f);
                    fArr[0] = (f9 - f16) / ((f14 - (f16 * 2.0f)) - hm.L(105.0f));
                    fArr[1] = f10 / (f15 - hm.L(105.0f));
                    fArr[0] = Math.min(1.0f, Math.max(0.0f, fArr[0]));
                    fArr[1] = Math.min(1.0f, Math.max(0.0f, fArr[1]));
                    SharedPreferences.Editor edit = a.b.getSharedPreferences("groupcallpipconfig", 0).edit();
                    mc5 mc5Var9 = this.n;
                    float f17 = mc5Var9.J[0];
                    mc5Var9.M = f17;
                    SharedPreferences.Editor putFloat = edit.putFloat("relativeX", f17);
                    mc5 mc5Var10 = this.n;
                    float f18 = mc5Var10.J[1];
                    mc5Var10.N = f18;
                    putFloat.putFloat("relativeY", f18).apply();
                }
            }
            mc5 mc5Var11 = this.n;
            mc5Var11.Y = false;
            mc5Var11.g(false);
            return true;
        }
        if (this.c && VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().setMicMute(true, false, false);
        }
        this.c = false;
        mc5 mc5Var12 = this.n;
        t49 t49Var = mc5Var12.X;
        q49 q49Var = mc5Var12.x;
        zd zdVar = mc5Var12.b;
        kc5 kc5Var = mc5Var12.a;
        b91 b91Var = mc5Var12.c;
        mc5 mc5Var13 = mc5.f0;
        if (mc5Var13 == null) {
            return false;
        }
        mc5Var12.H = true;
        mc5.g0 = true;
        mc5Var12.W.I = true;
        mc5Var13.f(false);
        float measuredWidth5 = (kc5Var.getMeasuredWidth() / 2.0f) + mc5Var12.s.x;
        float measuredWidth6 = ((zdVar.getMeasuredWidth() / 2.0f) + (mc5Var12.P - mc5Var12.S)) - measuredWidth5;
        float measuredHeight4 = ((zdVar.getMeasuredHeight() / 2.0f) + (mc5Var12.O - mc5Var12.T)) - ((kc5Var.getMeasuredHeight() / 2.0f) + mc5Var12.s.y);
        mc5 mc5Var14 = mc5.f0;
        WindowManager windowManager = mc5Var14.n;
        kc5 kc5Var2 = mc5Var14.a;
        zd zdVar2 = mc5Var14.b;
        FrameLayout frameLayout = mc5Var14.d;
        a91 a91Var = mc5Var14.e;
        mc5Var12.e();
        mc5.f0 = null;
        AnimatorSet animatorSet = new AnimatorSet();
        int i4 = q49Var.b0;
        long m = i4 < 33 ? (long) (((1.0f - (i4 / 33.0f)) * q49Var.m()) / 2.0f) : 0L;
        float f19 = mc5Var12.s.x;
        ValueAnimator ofFloat7 = ValueAnimator.ofFloat(f19, measuredWidth6 + f19);
        ofFloat7.addUpdateListener(mc5Var12.U);
        ValueAnimator duration = ofFloat7.setDuration(250L);
        r53 r53Var = r53.f;
        duration.setInterpolator(r53Var);
        animatorSet.playTogether(ofFloat7);
        float f20 = mc5Var12.s.y;
        ValueAnimator ofFloat8 = ValueAnimator.ofFloat(f20, (f20 + measuredHeight4) - hm.L(30.0f), mc5Var12.s.y + measuredHeight4);
        ofFloat8.addUpdateListener(mc5Var12.V);
        ofFloat8.setDuration(250L).setInterpolator(r53Var);
        animatorSet.playTogether(ofFloat8);
        float[] fArr2 = {kc5Var2.getScaleX(), 0.1f};
        Property property = View.SCALE_X;
        animatorSet.playTogether(ObjectAnimator.ofFloat(kc5Var2, (Property<kc5, Float>) property, fArr2).setDuration(180L));
        float[] fArr3 = {kc5Var2.getScaleY(), 0.1f};
        Property property2 = View.SCALE_Y;
        animatorSet.playTogether(ObjectAnimator.ofFloat(kc5Var2, (Property<kc5, Float>) property2, fArr3).setDuration(180L));
        Property property3 = View.ALPHA;
        ObjectAnimator ofFloat9 = ObjectAnimator.ofFloat(kc5Var2, (Property<kc5, Float>) property3, 1.0f, 0.0f);
        ofFloat9.setStartDelay(245L);
        ofFloat9.setDuration(105L);
        animatorSet.playTogether(ofFloat9);
        hm.d3(new qn3((byte) 14), 370L);
        long j = m + 530;
        ObjectAnimator ofFloat10 = ObjectAnimator.ofFloat(b91Var, (Property<b91, Float>) property, 1.0f, 1.05f);
        ofFloat10.setDuration(j);
        r53 r53Var2 = r53.j;
        ofFloat10.setInterpolator(r53Var2);
        animatorSet.playTogether(ofFloat10);
        ObjectAnimator ofFloat11 = ObjectAnimator.ofFloat(b91Var, (Property<b91, Float>) property2, 1.0f, 1.05f);
        ofFloat11.setDuration(j);
        ofFloat11.setInterpolator(r53Var2);
        animatorSet.playTogether(ofFloat11);
        ObjectAnimator ofFloat12 = ObjectAnimator.ofFloat(b91Var, (Property<b91, Float>) property, 1.0f, 0.3f);
        ofFloat12.setStartDelay(j);
        ofFloat12.setDuration(350L);
        r53 r53Var3 = r53.h;
        ofFloat12.setInterpolator(r53Var3);
        animatorSet.playTogether(ofFloat12);
        ObjectAnimator ofFloat13 = ObjectAnimator.ofFloat(b91Var, (Property<b91, Float>) property2, 1.0f, 0.3f);
        ofFloat13.setStartDelay(j);
        ofFloat13.setDuration(350L);
        ofFloat13.setInterpolator(r53Var3);
        animatorSet.playTogether(ofFloat13);
        ObjectAnimator ofFloat14 = ObjectAnimator.ofFloat(b91Var, (Property<b91, Float>) View.TRANSLATION_Y, 0.0f, hm.L(60.0f));
        ofFloat14.setStartDelay(j);
        ofFloat14.setDuration(350L);
        ofFloat14.setInterpolator(r53Var3);
        animatorSet.playTogether(ofFloat14);
        ObjectAnimator ofFloat15 = ObjectAnimator.ofFloat(b91Var, (Property<b91, Float>) property3, 1.0f, 0.0f);
        ofFloat15.setStartDelay(j);
        ofFloat15.setDuration(350L);
        ofFloat15.setInterpolator(r53Var3);
        animatorSet.playTogether(ofFloat15);
        animatorSet.addListener(new lc5(mc5Var12, kc5Var2, zdVar2, windowManager, frameLayout, a91Var));
        animatorSet.start();
        q49Var.K(66);
        t49Var.i();
        t49Var.d();
        return false;
    }
}
