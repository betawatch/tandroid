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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ph5 extends FrameLayout {
    public float a;
    public float b;
    public boolean c;
    public AnimatorSet d;
    public final qu3 e;
    public final wq3 f;
    public final /* synthetic */ float h;
    public final /* synthetic */ rh5 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ph5(rh5 rh5Var, Context context, float f) {
        super(context);
        this.n = rh5Var;
        this.h = f;
        this.e = new qu3(this, (byte) 16);
        this.f = new wq3((byte) 13);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        Point point = nm.q;
        int i3 = point.x;
        rh5 rh5Var = this.n;
        if (i3 == rh5Var.N && rh5Var.O == point.y) {
            return;
        }
        rh5Var.N = i3;
        rh5Var.O = point.y;
        if (rh5Var.P < 0.0f) {
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("groupcallpipconfig", 0);
            this.n.P = sharedPreferences.getFloat("relativeX", 1.0f);
            this.n.Q = sharedPreferences.getFloat("relativeY", 0.4f);
        }
        rh5 rh5Var2 = rh5.i0;
        if (rh5Var2 != null) {
            rh5 rh5Var3 = this.n;
            float f = rh5Var3.P;
            float f2 = rh5Var3.Q;
            float f3 = -nm.M(36.0f);
            rh5Var2.s.x = (int) rh4.z(point.x - (2.0f * f3), nm.M(105.0f), f, f3);
            rh5Var2.s.y = (int) ((point.y - nm.M(105.0f)) * f2);
            rh5Var2.i();
            ph5 ph5Var = rh5Var2.a;
            if (ph5Var.getParent() != null) {
                rh5Var2.n.updateViewLayout(ph5Var, rh5Var2.s);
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
        rh5 rh5Var;
        rh5 rh5Var2;
        vh5 vh5Var;
        ValueAnimator valueAnimator;
        boolean z3 = false;
        if (rh5.i0 == null) {
            return false;
        }
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        ViewParent parent = getParent();
        int action = motionEvent.getAction();
        if (action == 0) {
            getLocationOnScreen(this.n.L);
            rh5 rh5Var3 = this.n;
            int i = rh5Var3.L[0];
            WindowManager.LayoutParams layoutParams = rh5Var3.s;
            rh5Var3.V = i - layoutParams.x;
            rh5Var3.W = r5[1] - layoutParams.y;
            this.a = rawX;
            this.b = rawY;
            System.currentTimeMillis();
            nm.i3(this.e, 300L);
            rh5 rh5Var4 = this.n;
            WindowManager.LayoutParams layoutParams2 = rh5Var4.s;
            rh5Var4.T = layoutParams2.x;
            rh5Var4.U = layoutParams2.y;
            rh5Var4.c0 = true;
            rh5Var4.a();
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
                        rh5 rh5Var5 = this.n;
                        rh5Var5.b0 = true;
                        rh5Var5.g(true);
                        this.n.f(false);
                        this.a = rawX;
                        this.b = rawY;
                        f2 = 0.0f;
                        f3 = 0.0f;
                    }
                }
                rh5 rh5Var6 = this.n;
                if (rh5Var6.b0) {
                    rh5Var6.T += f2;
                    rh5Var6.U += f3;
                    this.a = rawX;
                    this.b = rawY;
                    rh5Var6.j();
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
                            rh5Var = this.n;
                            if (!rh5Var.K && rh5Var.f0 != z) {
                                rh5Var.f0 = z;
                                valueAnimator = rh5Var.h0;
                                if (valueAnimator != null) {
                                    valueAnimator.removeAllListeners();
                                    rh5Var.h0.cancel();
                                }
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(rh5Var.g0, !z ? 1.0f : f);
                                rh5Var.h0 = ofFloat;
                                ofFloat.addUpdateListener(new nd4((Object) rh5Var, (byte) 20));
                                rh5Var.h0.addListener(new vl4(rh5Var, z, (byte) 4));
                                rh5Var.h0.setDuration(250L);
                                rh5Var.h0.setInterpolator(h63.f);
                                rh5Var.h0.start();
                            }
                            rh5Var2 = this.n;
                            vh5Var = rh5Var2.Z;
                            if (rh5Var2.I != z2) {
                                rh5Var2.I = z2;
                                rh5Var2.c.invalidate();
                                if (!rh5Var2.K) {
                                    rh5Var2.x.L(z2 ? 33 : 0);
                                    rh5Var2.a0.d();
                                }
                                if (z2) {
                                    try {
                                        vh5Var.performHapticFeedback(3, 2);
                                    } catch (Exception unused) {
                                    }
                                }
                            }
                            if (vh5Var.s != z2) {
                                vh5Var.invalidate();
                            }
                            vh5Var.s = z2;
                        }
                    } else {
                        f = 0.0f;
                        z = false;
                    }
                    z2 = z;
                    rh5Var = this.n;
                    if (!rh5Var.K) {
                        rh5Var.f0 = z;
                        valueAnimator = rh5Var.h0;
                        if (valueAnimator != null) {
                        }
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(rh5Var.g0, !z ? 1.0f : f);
                        rh5Var.h0 = ofFloat2;
                        ofFloat2.addUpdateListener(new nd4((Object) rh5Var, (byte) 20));
                        rh5Var.h0.addListener(new vl4(rh5Var, z, (byte) 4));
                        rh5Var.h0.setDuration(250L);
                        rh5Var.h0.setInterpolator(h63.f);
                        rh5Var.h0.start();
                    }
                    rh5Var2 = this.n;
                    vh5Var = rh5Var2.Z;
                    if (rh5Var2.I != z2) {
                    }
                    if (vh5Var.s != z2) {
                    }
                    vh5Var.s = z2;
                }
            }
            return true;
        }
        nm.r(this.f);
        nm.r(this.e);
        rh5 rh5Var7 = this.n;
        if (!rh5Var7.I) {
            rh5Var7.c0 = false;
            rh5Var7.a();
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
                this.d.setDuration(150L).setInterpolator(h63.f);
                this.d.start();
                rh5 rh5Var8 = this.n;
                if (rh5Var8.P >= 0.0f) {
                    float[] fArr = rh5Var8.M;
                    float f14 = point.x;
                    float f15 = point.y;
                    float f16 = -nm.M(36.0f);
                    fArr[0] = (f9 - f16) / ((f14 - (f16 * 2.0f)) - nm.M(105.0f));
                    fArr[1] = f10 / (f15 - nm.M(105.0f));
                    fArr[0] = Math.min(1.0f, Math.max(0.0f, fArr[0]));
                    fArr[1] = Math.min(1.0f, Math.max(0.0f, fArr[1]));
                    SharedPreferences.Editor edit = a.b.getSharedPreferences("groupcallpipconfig", 0).edit();
                    rh5 rh5Var9 = this.n;
                    float f17 = rh5Var9.M[0];
                    rh5Var9.P = f17;
                    SharedPreferences.Editor putFloat = edit.putFloat("relativeX", f17);
                    rh5 rh5Var10 = this.n;
                    float f18 = rh5Var10.M[1];
                    rh5Var10.Q = f18;
                    putFloat.putFloat("relativeY", f18).apply();
                }
            }
            rh5 rh5Var11 = this.n;
            rh5Var11.b0 = false;
            rh5Var11.g(false);
            return true;
        }
        if (this.c && VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().setMicMute(true, false, false);
        }
        this.c = false;
        rh5 rh5Var12 = this.n;
        sa9 sa9Var = rh5Var12.a0;
        pa9 pa9Var = rh5Var12.x;
        ie ieVar = rh5Var12.b;
        ph5 ph5Var = rh5Var12.a;
        t91 t91Var = rh5Var12.c;
        rh5 rh5Var13 = rh5.i0;
        if (rh5Var13 == null) {
            return false;
        }
        rh5Var12.K = true;
        rh5.j0 = true;
        rh5Var12.Z.L = true;
        rh5Var13.f(false);
        float measuredWidth5 = (ph5Var.getMeasuredWidth() / 2.0f) + rh5Var12.s.x;
        float measuredWidth6 = ((ieVar.getMeasuredWidth() / 2.0f) + (rh5Var12.S - rh5Var12.V)) - measuredWidth5;
        float measuredHeight4 = ((ieVar.getMeasuredHeight() / 2.0f) + (rh5Var12.R - rh5Var12.W)) - ((ph5Var.getMeasuredHeight() / 2.0f) + rh5Var12.s.y);
        rh5 rh5Var14 = rh5.i0;
        WindowManager windowManager = rh5Var14.n;
        ph5 ph5Var2 = rh5Var14.a;
        ie ieVar2 = rh5Var14.b;
        FrameLayout frameLayout = rh5Var14.d;
        s91 s91Var = rh5Var14.e;
        rh5Var12.e();
        rh5.i0 = null;
        AnimatorSet animatorSet = new AnimatorSet();
        int i4 = pa9Var.e0;
        long n = i4 < 33 ? (long) (((1.0f - (i4 / 33.0f)) * pa9Var.n()) / 2.0f) : 0L;
        float f19 = rh5Var12.s.x;
        ValueAnimator ofFloat7 = ValueAnimator.ofFloat(f19, measuredWidth6 + f19);
        ofFloat7.addUpdateListener(rh5Var12.X);
        ValueAnimator duration = ofFloat7.setDuration(250L);
        h63 h63Var = h63.f;
        duration.setInterpolator(h63Var);
        animatorSet.playTogether(ofFloat7);
        float f20 = rh5Var12.s.y;
        ValueAnimator ofFloat8 = ValueAnimator.ofFloat(f20, (f20 + measuredHeight4) - nm.M(30.0f), rh5Var12.s.y + measuredHeight4);
        ofFloat8.addUpdateListener(rh5Var12.Y);
        ofFloat8.setDuration(250L).setInterpolator(h63Var);
        animatorSet.playTogether(ofFloat8);
        float[] fArr2 = {ph5Var2.getScaleX(), 0.1f};
        Property property = View.SCALE_X;
        animatorSet.playTogether(ObjectAnimator.ofFloat(ph5Var2, (Property<ph5, Float>) property, fArr2).setDuration(180L));
        float[] fArr3 = {ph5Var2.getScaleY(), 0.1f};
        Property property2 = View.SCALE_Y;
        animatorSet.playTogether(ObjectAnimator.ofFloat(ph5Var2, (Property<ph5, Float>) property2, fArr3).setDuration(180L));
        Property property3 = View.ALPHA;
        ObjectAnimator ofFloat9 = ObjectAnimator.ofFloat(ph5Var2, (Property<ph5, Float>) property3, 1.0f, 0.0f);
        ofFloat9.setStartDelay(245L);
        ofFloat9.setDuration(105L);
        animatorSet.playTogether(ofFloat9);
        nm.i3(new wq3((byte) 12), 370L);
        long j = n + 530;
        ObjectAnimator ofFloat10 = ObjectAnimator.ofFloat(t91Var, (Property<t91, Float>) property, 1.0f, 1.05f);
        ofFloat10.setDuration(j);
        h63 h63Var2 = h63.j;
        ofFloat10.setInterpolator(h63Var2);
        animatorSet.playTogether(ofFloat10);
        ObjectAnimator ofFloat11 = ObjectAnimator.ofFloat(t91Var, (Property<t91, Float>) property2, 1.0f, 1.05f);
        ofFloat11.setDuration(j);
        ofFloat11.setInterpolator(h63Var2);
        animatorSet.playTogether(ofFloat11);
        ObjectAnimator ofFloat12 = ObjectAnimator.ofFloat(t91Var, (Property<t91, Float>) property, 1.0f, 0.3f);
        ofFloat12.setStartDelay(j);
        ofFloat12.setDuration(350L);
        h63 h63Var3 = h63.h;
        ofFloat12.setInterpolator(h63Var3);
        animatorSet.playTogether(ofFloat12);
        ObjectAnimator ofFloat13 = ObjectAnimator.ofFloat(t91Var, (Property<t91, Float>) property2, 1.0f, 0.3f);
        ofFloat13.setStartDelay(j);
        ofFloat13.setDuration(350L);
        ofFloat13.setInterpolator(h63Var3);
        animatorSet.playTogether(ofFloat13);
        ObjectAnimator ofFloat14 = ObjectAnimator.ofFloat(t91Var, (Property<t91, Float>) View.TRANSLATION_Y, 0.0f, nm.M(60.0f));
        ofFloat14.setStartDelay(j);
        ofFloat14.setDuration(350L);
        ofFloat14.setInterpolator(h63Var3);
        animatorSet.playTogether(ofFloat14);
        ObjectAnimator ofFloat15 = ObjectAnimator.ofFloat(t91Var, (Property<t91, Float>) property3, 1.0f, 0.0f);
        ofFloat15.setStartDelay(j);
        ofFloat15.setDuration(350L);
        ofFloat15.setInterpolator(h63Var3);
        animatorSet.playTogether(ofFloat15);
        animatorSet.addListener(new qh5(rh5Var12, ph5Var2, ieVar2, windowManager, frameLayout, s91Var));
        animatorSet.start();
        pa9Var.L(66);
        sa9Var.i();
        sa9Var.d();
        return false;
    }
}
