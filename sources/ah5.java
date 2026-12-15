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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ah5 extends FrameLayout {
    public float a;
    public float b;
    public boolean c;
    public AnimatorSet d;
    public final zg5 e;
    public final fp3 f;
    public final /* synthetic */ float h;
    public final /* synthetic */ ch5 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ah5(ch5 ch5Var, Context context, float f) {
        super(context);
        this.n = ch5Var;
        this.h = f;
        this.e = new zg5(this);
        this.f = new fp3((byte) 14);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        Point point = bm.q;
        int i3 = point.x;
        ch5 ch5Var = this.n;
        if (i3 == ch5Var.K && ch5Var.L == point.y) {
            return;
        }
        ch5Var.K = i3;
        ch5Var.L = point.y;
        if (ch5Var.M < 0.0f) {
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("groupcallpipconfig", 0);
            this.n.M = sharedPreferences.getFloat("relativeX", 1.0f);
            this.n.N = sharedPreferences.getFloat("relativeY", 0.4f);
        }
        ch5 ch5Var2 = ch5.f0;
        if (ch5Var2 != null) {
            ch5 ch5Var3 = this.n;
            float f = ch5Var3.M;
            float f2 = ch5Var3.N;
            float f3 = -bm.M(36.0f);
            ch5Var2.s.x = (int) io4.z(point.x - (2.0f * f3), bm.M(105.0f), f, f3);
            ch5Var2.s.y = (int) ((point.y - bm.M(105.0f)) * f2);
            ch5Var2.i();
            ah5 ah5Var = ch5Var2.a;
            if (ah5Var.getParent() != null) {
                ch5Var2.n.updateViewLayout(ah5Var, ch5Var2.s);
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
        ch5 ch5Var;
        ch5 ch5Var2;
        hh5 hh5Var;
        ValueAnimator valueAnimator;
        boolean z3 = false;
        if (ch5.f0 == null) {
            return false;
        }
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        ViewParent parent = getParent();
        int action = motionEvent.getAction();
        if (action == 0) {
            getLocationOnScreen(this.n.I);
            ch5 ch5Var3 = this.n;
            int i = ch5Var3.I[0];
            WindowManager.LayoutParams layoutParams = ch5Var3.s;
            ch5Var3.S = i - layoutParams.x;
            ch5Var3.T = r5[1] - layoutParams.y;
            this.a = rawX;
            this.b = rawY;
            System.currentTimeMillis();
            bm.g3(this.e, 300L);
            ch5 ch5Var4 = this.n;
            WindowManager.LayoutParams layoutParams2 = ch5Var4.s;
            ch5Var4.Q = layoutParams2.x;
            ch5Var4.R = layoutParams2.y;
            ch5Var4.Z = true;
            ch5Var4.a();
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
                        bm.r(this.e);
                        ch5 ch5Var5 = this.n;
                        ch5Var5.Y = true;
                        ch5Var5.g(true);
                        this.n.f(false);
                        this.a = rawX;
                        this.b = rawY;
                        f2 = 0.0f;
                        f3 = 0.0f;
                    }
                }
                ch5 ch5Var6 = this.n;
                if (ch5Var6.Y) {
                    ch5Var6.Q += f2;
                    ch5Var6.R += f3;
                    this.a = rawX;
                    this.b = rawY;
                    ch5Var6.j();
                    float measuredWidth = (getMeasuredWidth() / 2.0f) + this.n.Q;
                    float measuredHeight = (getMeasuredHeight() / 2.0f) + this.n.R;
                    float measuredWidth2 = (r1.b.getMeasuredWidth() / 2.0f) + (r1.P - this.n.S);
                    float measuredHeight2 = (r5.b.getMeasuredHeight() / 2.0f) + (r5.O - this.n.T);
                    float f6 = measuredWidth - measuredWidth2;
                    float f7 = measuredHeight - measuredHeight2;
                    float f8 = (f7 * f7) + (f6 * f6);
                    if (f8 < bm.M(80.0f) * bm.M(80.0f)) {
                        f = 0.0f;
                        this.n.W.setRemoveAngle((((measuredWidth <= measuredWidth2 || measuredHeight >= measuredHeight2) && (measuredWidth >= measuredWidth2 || measuredHeight >= measuredHeight2)) ? 90.0d : 270.0d) - Math.toDegrees(Math.atan(f6 / f7)));
                        if (f8 < bm.M(50.0f) * bm.M(50.0f)) {
                            z = true;
                        } else {
                            z = false;
                            z2 = true;
                            ch5Var = this.n;
                            if (!ch5Var.H && ch5Var.c0 != z) {
                                ch5Var.c0 = z;
                                valueAnimator = ch5Var.e0;
                                if (valueAnimator != null) {
                                    valueAnimator.removeAllListeners();
                                    ch5Var.e0.cancel();
                                }
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(ch5Var.d0, !z ? 1.0f : f);
                                ch5Var.e0 = ofFloat;
                                ofFloat.addUpdateListener(new md4((Object) ch5Var, (byte) 17));
                                ch5Var.e0.addListener(new fj4((byte) 5, ch5Var, z));
                                ch5Var.e0.setDuration(250L);
                                ch5Var.e0.setInterpolator(f73.f);
                                ch5Var.e0.start();
                            }
                            ch5Var2 = this.n;
                            hh5Var = ch5Var2.W;
                            if (ch5Var2.F != z2) {
                                ch5Var2.F = z2;
                                ch5Var2.c.invalidate();
                                if (!ch5Var2.H) {
                                    ch5Var2.x.L(z2 ? 33 : 0);
                                    ch5Var2.X.d();
                                }
                                if (z2) {
                                    try {
                                        hh5Var.performHapticFeedback(3, 2);
                                    } catch (Exception unused) {
                                    }
                                }
                            }
                            if (hh5Var.s != z2) {
                                hh5Var.invalidate();
                            }
                            hh5Var.s = z2;
                        }
                    } else {
                        f = 0.0f;
                        z = false;
                    }
                    z2 = z;
                    ch5Var = this.n;
                    if (!ch5Var.H) {
                        ch5Var.c0 = z;
                        valueAnimator = ch5Var.e0;
                        if (valueAnimator != null) {
                        }
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(ch5Var.d0, !z ? 1.0f : f);
                        ch5Var.e0 = ofFloat2;
                        ofFloat2.addUpdateListener(new md4((Object) ch5Var, (byte) 17));
                        ch5Var.e0.addListener(new fj4((byte) 5, ch5Var, z));
                        ch5Var.e0.setDuration(250L);
                        ch5Var.e0.setInterpolator(f73.f);
                        ch5Var.e0.start();
                    }
                    ch5Var2 = this.n;
                    hh5Var = ch5Var2.W;
                    if (ch5Var2.F != z2) {
                    }
                    if (hh5Var.s != z2) {
                    }
                    hh5Var.s = z2;
                }
            }
            return true;
        }
        bm.r(this.f);
        bm.r(this.e);
        ch5 ch5Var7 = this.n;
        if (!ch5Var7.F) {
            ch5Var7.Z = false;
            ch5Var7.a();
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
                Point point = bm.q;
                int i2 = point.x;
                int i3 = point.y;
                float f9 = this.n.s.x;
                float measuredWidth3 = getMeasuredWidth() + f9;
                float f10 = this.n.s.y;
                float measuredHeight3 = getMeasuredHeight() + f10;
                this.d = new AnimatorSet();
                float f11 = -bm.M(36.0f);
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
                int M = bm.M(36.0f) + i3;
                if (f10 < bm.m - bm.M(36.0f)) {
                    float f12 = this.n.s.y;
                    f10 = bm.m - bm.M(36.0f);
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
                this.d.setDuration(150L).setInterpolator(f73.f);
                this.d.start();
                ch5 ch5Var8 = this.n;
                if (ch5Var8.M >= 0.0f) {
                    float[] fArr = ch5Var8.J;
                    float f14 = point.x;
                    float f15 = point.y;
                    float f16 = -bm.M(36.0f);
                    fArr[0] = (f9 - f16) / ((f14 - (f16 * 2.0f)) - bm.M(105.0f));
                    fArr[1] = f10 / (f15 - bm.M(105.0f));
                    fArr[0] = Math.min(1.0f, Math.max(0.0f, fArr[0]));
                    fArr[1] = Math.min(1.0f, Math.max(0.0f, fArr[1]));
                    SharedPreferences.Editor edit = a.b.getSharedPreferences("groupcallpipconfig", 0).edit();
                    ch5 ch5Var9 = this.n;
                    float f17 = ch5Var9.J[0];
                    ch5Var9.M = f17;
                    SharedPreferences.Editor putFloat = edit.putFloat("relativeX", f17);
                    ch5 ch5Var10 = this.n;
                    float f18 = ch5Var10.J[1];
                    ch5Var10.N = f18;
                    putFloat.putFloat("relativeY", f18).apply();
                }
            }
            ch5 ch5Var11 = this.n;
            ch5Var11.Y = false;
            ch5Var11.g(false);
            return true;
        }
        if (this.c && VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().setMicMute(true, false, false);
        }
        this.c = false;
        ch5 ch5Var12 = this.n;
        gb9 gb9Var = ch5Var12.X;
        db9 db9Var = ch5Var12.x;
        kd kdVar = ch5Var12.b;
        ah5 ah5Var = ch5Var12.a;
        n91 n91Var = ch5Var12.c;
        ch5 ch5Var13 = ch5.f0;
        if (ch5Var13 == null) {
            return false;
        }
        ch5Var12.H = true;
        ch5.g0 = true;
        ch5Var12.W.I = true;
        ch5Var13.f(false);
        float measuredWidth5 = (ah5Var.getMeasuredWidth() / 2.0f) + ch5Var12.s.x;
        float measuredWidth6 = ((kdVar.getMeasuredWidth() / 2.0f) + (ch5Var12.P - ch5Var12.S)) - measuredWidth5;
        float measuredHeight4 = ((kdVar.getMeasuredHeight() / 2.0f) + (ch5Var12.O - ch5Var12.T)) - ((ah5Var.getMeasuredHeight() / 2.0f) + ch5Var12.s.y);
        ch5 ch5Var14 = ch5.f0;
        WindowManager windowManager = ch5Var14.n;
        ah5 ah5Var2 = ch5Var14.a;
        kd kdVar2 = ch5Var14.b;
        FrameLayout frameLayout = ch5Var14.d;
        m91 m91Var = ch5Var14.e;
        ch5Var12.e();
        ch5.f0 = null;
        AnimatorSet animatorSet = new AnimatorSet();
        int i4 = db9Var.b0;
        long n = i4 < 33 ? (long) (((1.0f - (i4 / 33.0f)) * db9Var.n()) / 2.0f) : 0L;
        float f19 = ch5Var12.s.x;
        ValueAnimator ofFloat7 = ValueAnimator.ofFloat(f19, measuredWidth6 + f19);
        ofFloat7.addUpdateListener(ch5Var12.U);
        ValueAnimator duration = ofFloat7.setDuration(250L);
        f73 f73Var = f73.f;
        duration.setInterpolator(f73Var);
        animatorSet.playTogether(ofFloat7);
        float f20 = ch5Var12.s.y;
        ValueAnimator ofFloat8 = ValueAnimator.ofFloat(f20, (f20 + measuredHeight4) - bm.M(30.0f), ch5Var12.s.y + measuredHeight4);
        ofFloat8.addUpdateListener(ch5Var12.V);
        ofFloat8.setDuration(250L).setInterpolator(f73Var);
        animatorSet.playTogether(ofFloat8);
        float[] fArr2 = {ah5Var2.getScaleX(), 0.1f};
        Property property = View.SCALE_X;
        animatorSet.playTogether(ObjectAnimator.ofFloat(ah5Var2, (Property<ah5, Float>) property, fArr2).setDuration(180L));
        float[] fArr3 = {ah5Var2.getScaleY(), 0.1f};
        Property property2 = View.SCALE_Y;
        animatorSet.playTogether(ObjectAnimator.ofFloat(ah5Var2, (Property<ah5, Float>) property2, fArr3).setDuration(180L));
        Property property3 = View.ALPHA;
        ObjectAnimator ofFloat9 = ObjectAnimator.ofFloat(ah5Var2, (Property<ah5, Float>) property3, 1.0f, 0.0f);
        ofFloat9.setStartDelay(245L);
        ofFloat9.setDuration(105L);
        animatorSet.playTogether(ofFloat9);
        bm.g3(new fp3((byte) 13), 370L);
        long j = n + 530;
        ObjectAnimator ofFloat10 = ObjectAnimator.ofFloat(n91Var, (Property<n91, Float>) property, 1.0f, 1.05f);
        ofFloat10.setDuration(j);
        f73 f73Var2 = f73.j;
        ofFloat10.setInterpolator(f73Var2);
        animatorSet.playTogether(ofFloat10);
        ObjectAnimator ofFloat11 = ObjectAnimator.ofFloat(n91Var, (Property<n91, Float>) property2, 1.0f, 1.05f);
        ofFloat11.setDuration(j);
        ofFloat11.setInterpolator(f73Var2);
        animatorSet.playTogether(ofFloat11);
        ObjectAnimator ofFloat12 = ObjectAnimator.ofFloat(n91Var, (Property<n91, Float>) property, 1.0f, 0.3f);
        ofFloat12.setStartDelay(j);
        ofFloat12.setDuration(350L);
        f73 f73Var3 = f73.h;
        ofFloat12.setInterpolator(f73Var3);
        animatorSet.playTogether(ofFloat12);
        ObjectAnimator ofFloat13 = ObjectAnimator.ofFloat(n91Var, (Property<n91, Float>) property2, 1.0f, 0.3f);
        ofFloat13.setStartDelay(j);
        ofFloat13.setDuration(350L);
        ofFloat13.setInterpolator(f73Var3);
        animatorSet.playTogether(ofFloat13);
        ObjectAnimator ofFloat14 = ObjectAnimator.ofFloat(n91Var, (Property<n91, Float>) View.TRANSLATION_Y, 0.0f, bm.M(60.0f));
        ofFloat14.setStartDelay(j);
        ofFloat14.setDuration(350L);
        ofFloat14.setInterpolator(f73Var3);
        animatorSet.playTogether(ofFloat14);
        ObjectAnimator ofFloat15 = ObjectAnimator.ofFloat(n91Var, (Property<n91, Float>) property3, 1.0f, 0.0f);
        ofFloat15.setStartDelay(j);
        ofFloat15.setDuration(350L);
        ofFloat15.setInterpolator(f73Var3);
        animatorSet.playTogether(ofFloat15);
        animatorSet.addListener(new bh5(ch5Var12, ah5Var2, kdVar2, windowManager, frameLayout, m91Var));
        animatorSet.start();
        db9Var.L(66);
        gb9Var.i();
        gb9Var.d();
        return false;
    }
}
