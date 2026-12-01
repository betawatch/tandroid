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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class qd5 extends FrameLayout {
    public float a;
    public float b;
    public boolean c;
    public AnimatorSet d;
    public final pd5 e;
    public final pn3 f;
    public final /* synthetic */ float h;
    public final /* synthetic */ sd5 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qd5(sd5 sd5Var, Context context, float f) {
        super(context);
        this.n = sd5Var;
        this.h = f;
        this.e = new pd5(this);
        this.f = new pn3((byte) 15);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        Point point = gl.q;
        int i3 = point.x;
        sd5 sd5Var = this.n;
        if (i3 == sd5Var.K && sd5Var.L == point.y) {
            return;
        }
        sd5Var.K = i3;
        sd5Var.L = point.y;
        if (sd5Var.M < 0.0f) {
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("groupcallpipconfig", 0);
            this.n.M = sharedPreferences.getFloat("relativeX", 1.0f);
            this.n.N = sharedPreferences.getFloat("relativeY", 0.4f);
        }
        sd5 sd5Var2 = sd5.f0;
        if (sd5Var2 != null) {
            sd5 sd5Var3 = this.n;
            float f = sd5Var3.M;
            float f2 = sd5Var3.N;
            float f3 = -gl.M(36.0f);
            sd5Var2.s.x = (int) of4.A(point.x - (2.0f * f3), gl.M(105.0f), f, f3);
            sd5Var2.s.y = (int) ((point.y - gl.M(105.0f)) * f2);
            sd5Var2.i();
            qd5 qd5Var = sd5Var2.a;
            if (qd5Var.getParent() != null) {
                sd5Var2.n.updateViewLayout(qd5Var, sd5Var2.s);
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
        sd5 sd5Var;
        sd5 sd5Var2;
        yd5 yd5Var;
        ValueAnimator valueAnimator;
        boolean z3 = false;
        if (sd5.f0 == null) {
            return false;
        }
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        ViewParent parent = getParent();
        int action = motionEvent.getAction();
        if (action == 0) {
            getLocationOnScreen(this.n.I);
            sd5 sd5Var3 = this.n;
            int i = sd5Var3.I[0];
            WindowManager.LayoutParams layoutParams = sd5Var3.s;
            sd5Var3.S = i - layoutParams.x;
            sd5Var3.T = r5[1] - layoutParams.y;
            this.a = rawX;
            this.b = rawY;
            System.currentTimeMillis();
            gl.e3(this.e, 300L);
            sd5 sd5Var4 = this.n;
            WindowManager.LayoutParams layoutParams2 = sd5Var4.s;
            sd5Var4.Q = layoutParams2.x;
            sd5Var4.R = layoutParams2.y;
            sd5Var4.Z = true;
            sd5Var4.a();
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
                        gl.r(this.e);
                        sd5 sd5Var5 = this.n;
                        sd5Var5.Y = true;
                        sd5Var5.g(true);
                        this.n.f(false);
                        this.a = rawX;
                        this.b = rawY;
                        f2 = 0.0f;
                        f3 = 0.0f;
                    }
                }
                sd5 sd5Var6 = this.n;
                if (sd5Var6.Y) {
                    sd5Var6.Q += f2;
                    sd5Var6.R += f3;
                    this.a = rawX;
                    this.b = rawY;
                    sd5Var6.j();
                    float measuredWidth = (getMeasuredWidth() / 2.0f) + this.n.Q;
                    float measuredHeight = (getMeasuredHeight() / 2.0f) + this.n.R;
                    float measuredWidth2 = (r1.b.getMeasuredWidth() / 2.0f) + (r1.P - this.n.S);
                    float measuredHeight2 = (r5.b.getMeasuredHeight() / 2.0f) + (r5.O - this.n.T);
                    float f6 = measuredWidth - measuredWidth2;
                    float f7 = measuredHeight - measuredHeight2;
                    float f8 = (f7 * f7) + (f6 * f6);
                    if (f8 < gl.M(80.0f) * gl.M(80.0f)) {
                        f = 0.0f;
                        this.n.W.setRemoveAngle((((measuredWidth <= measuredWidth2 || measuredHeight >= measuredHeight2) && (measuredWidth >= measuredWidth2 || measuredHeight >= measuredHeight2)) ? 90.0d : 270.0d) - Math.toDegrees(Math.atan(f6 / f7)));
                        if (f8 < gl.M(50.0f) * gl.M(50.0f)) {
                            z = true;
                        } else {
                            z = false;
                            z2 = true;
                            sd5Var = this.n;
                            if (!sd5Var.H && sd5Var.c0 != z) {
                                sd5Var.c0 = z;
                                valueAnimator = sd5Var.e0;
                                if (valueAnimator != null) {
                                    valueAnimator.removeAllListeners();
                                    sd5Var.e0.cancel();
                                }
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(sd5Var.d0, !z ? 1.0f : f);
                                sd5Var.e0 = ofFloat;
                                ofFloat.addUpdateListener(new dh4((Object) sd5Var, (byte) 11));
                                sd5Var.e0.addListener(new fh4((byte) 5, sd5Var, z));
                                sd5Var.e0.setDuration(250L);
                                sd5Var.e0.setInterpolator(q53.f);
                                sd5Var.e0.start();
                            }
                            sd5Var2 = this.n;
                            yd5Var = sd5Var2.W;
                            if (sd5Var2.F != z2) {
                                sd5Var2.F = z2;
                                sd5Var2.c.invalidate();
                                if (!sd5Var2.H) {
                                    sd5Var2.x.K(z2 ? 33 : 0);
                                    sd5Var2.X.d();
                                }
                                if (z2) {
                                    try {
                                        yd5Var.performHapticFeedback(3, 2);
                                    } catch (Exception unused) {
                                    }
                                }
                            }
                            if (yd5Var.s != z2) {
                                yd5Var.invalidate();
                            }
                            yd5Var.s = z2;
                        }
                    } else {
                        f = 0.0f;
                        z = false;
                    }
                    z2 = z;
                    sd5Var = this.n;
                    if (!sd5Var.H) {
                        sd5Var.c0 = z;
                        valueAnimator = sd5Var.e0;
                        if (valueAnimator != null) {
                        }
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(sd5Var.d0, !z ? 1.0f : f);
                        sd5Var.e0 = ofFloat2;
                        ofFloat2.addUpdateListener(new dh4((Object) sd5Var, (byte) 11));
                        sd5Var.e0.addListener(new fh4((byte) 5, sd5Var, z));
                        sd5Var.e0.setDuration(250L);
                        sd5Var.e0.setInterpolator(q53.f);
                        sd5Var.e0.start();
                    }
                    sd5Var2 = this.n;
                    yd5Var = sd5Var2.W;
                    if (sd5Var2.F != z2) {
                    }
                    if (yd5Var.s != z2) {
                    }
                    yd5Var.s = z2;
                }
            }
            return true;
        }
        gl.r(this.f);
        gl.r(this.e);
        sd5 sd5Var7 = this.n;
        if (!sd5Var7.F) {
            sd5Var7.Z = false;
            sd5Var7.a();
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
                Point point = gl.q;
                int i2 = point.x;
                int i3 = point.y;
                float f9 = this.n.s.x;
                float measuredWidth3 = getMeasuredWidth() + f9;
                float f10 = this.n.s.y;
                float measuredHeight3 = getMeasuredHeight() + f10;
                this.d = new AnimatorSet();
                float f11 = -gl.M(36.0f);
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
                int M = gl.M(36.0f) + i3;
                if (f10 < gl.m - gl.M(36.0f)) {
                    float f12 = this.n.s.y;
                    f10 = gl.m - gl.M(36.0f);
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
                this.d.setDuration(150L).setInterpolator(q53.f);
                this.d.start();
                sd5 sd5Var8 = this.n;
                if (sd5Var8.M >= 0.0f) {
                    float[] fArr = sd5Var8.J;
                    float f14 = point.x;
                    float f15 = point.y;
                    float f16 = -gl.M(36.0f);
                    fArr[0] = (f9 - f16) / ((f14 - (f16 * 2.0f)) - gl.M(105.0f));
                    fArr[1] = f10 / (f15 - gl.M(105.0f));
                    fArr[0] = Math.min(1.0f, Math.max(0.0f, fArr[0]));
                    fArr[1] = Math.min(1.0f, Math.max(0.0f, fArr[1]));
                    SharedPreferences.Editor edit = a.b.getSharedPreferences("groupcallpipconfig", 0).edit();
                    sd5 sd5Var9 = this.n;
                    float f17 = sd5Var9.J[0];
                    sd5Var9.M = f17;
                    SharedPreferences.Editor putFloat = edit.putFloat("relativeX", f17);
                    sd5 sd5Var10 = this.n;
                    float f18 = sd5Var10.J[1];
                    sd5Var10.N = f18;
                    putFloat.putFloat("relativeY", f18).apply();
                }
            }
            sd5 sd5Var11 = this.n;
            sd5Var11.Y = false;
            sd5Var11.g(false);
            return true;
        }
        if (this.c && VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().setMicMute(true, false, false);
        }
        this.c = false;
        sd5 sd5Var12 = this.n;
        u69 u69Var = sd5Var12.X;
        r69 r69Var = sd5Var12.x;
        yc ycVar = sd5Var12.b;
        qd5 qd5Var = sd5Var12.a;
        m81 m81Var = sd5Var12.c;
        sd5 sd5Var13 = sd5.f0;
        if (sd5Var13 == null) {
            return false;
        }
        sd5Var12.H = true;
        sd5.g0 = true;
        sd5Var12.W.I = true;
        sd5Var13.f(false);
        float measuredWidth5 = (qd5Var.getMeasuredWidth() / 2.0f) + sd5Var12.s.x;
        float measuredWidth6 = ((ycVar.getMeasuredWidth() / 2.0f) + (sd5Var12.P - sd5Var12.S)) - measuredWidth5;
        float measuredHeight4 = ((ycVar.getMeasuredHeight() / 2.0f) + (sd5Var12.O - sd5Var12.T)) - ((qd5Var.getMeasuredHeight() / 2.0f) + sd5Var12.s.y);
        sd5 sd5Var14 = sd5.f0;
        WindowManager windowManager = sd5Var14.n;
        qd5 qd5Var2 = sd5Var14.a;
        yc ycVar2 = sd5Var14.b;
        FrameLayout frameLayout = sd5Var14.d;
        l81 l81Var = sd5Var14.e;
        sd5Var12.e();
        sd5.f0 = null;
        AnimatorSet animatorSet = new AnimatorSet();
        int i4 = r69Var.b0;
        long m = i4 < 33 ? (long) (((1.0f - (i4 / 33.0f)) * r69Var.m()) / 2.0f) : 0L;
        float f19 = sd5Var12.s.x;
        ValueAnimator ofFloat7 = ValueAnimator.ofFloat(f19, measuredWidth6 + f19);
        ofFloat7.addUpdateListener(sd5Var12.U);
        ValueAnimator duration = ofFloat7.setDuration(250L);
        q53 q53Var = q53.f;
        duration.setInterpolator(q53Var);
        animatorSet.playTogether(ofFloat7);
        float f20 = sd5Var12.s.y;
        ValueAnimator ofFloat8 = ValueAnimator.ofFloat(f20, (f20 + measuredHeight4) - gl.M(30.0f), sd5Var12.s.y + measuredHeight4);
        ofFloat8.addUpdateListener(sd5Var12.V);
        ofFloat8.setDuration(250L).setInterpolator(q53Var);
        animatorSet.playTogether(ofFloat8);
        float[] fArr2 = {qd5Var2.getScaleX(), 0.1f};
        Property property = View.SCALE_X;
        animatorSet.playTogether(ObjectAnimator.ofFloat(qd5Var2, (Property<qd5, Float>) property, fArr2).setDuration(180L));
        float[] fArr3 = {qd5Var2.getScaleY(), 0.1f};
        Property property2 = View.SCALE_Y;
        animatorSet.playTogether(ObjectAnimator.ofFloat(qd5Var2, (Property<qd5, Float>) property2, fArr3).setDuration(180L));
        Property property3 = View.ALPHA;
        ObjectAnimator ofFloat9 = ObjectAnimator.ofFloat(qd5Var2, (Property<qd5, Float>) property3, 1.0f, 0.0f);
        ofFloat9.setStartDelay(245L);
        ofFloat9.setDuration(105L);
        animatorSet.playTogether(ofFloat9);
        gl.e3(new pn3((byte) 14), 370L);
        long j = m + 530;
        ObjectAnimator ofFloat10 = ObjectAnimator.ofFloat(m81Var, (Property<m81, Float>) property, 1.0f, 1.05f);
        ofFloat10.setDuration(j);
        q53 q53Var2 = q53.j;
        ofFloat10.setInterpolator(q53Var2);
        animatorSet.playTogether(ofFloat10);
        ObjectAnimator ofFloat11 = ObjectAnimator.ofFloat(m81Var, (Property<m81, Float>) property2, 1.0f, 1.05f);
        ofFloat11.setDuration(j);
        ofFloat11.setInterpolator(q53Var2);
        animatorSet.playTogether(ofFloat11);
        ObjectAnimator ofFloat12 = ObjectAnimator.ofFloat(m81Var, (Property<m81, Float>) property, 1.0f, 0.3f);
        ofFloat12.setStartDelay(j);
        ofFloat12.setDuration(350L);
        q53 q53Var3 = q53.h;
        ofFloat12.setInterpolator(q53Var3);
        animatorSet.playTogether(ofFloat12);
        ObjectAnimator ofFloat13 = ObjectAnimator.ofFloat(m81Var, (Property<m81, Float>) property2, 1.0f, 0.3f);
        ofFloat13.setStartDelay(j);
        ofFloat13.setDuration(350L);
        ofFloat13.setInterpolator(q53Var3);
        animatorSet.playTogether(ofFloat13);
        ObjectAnimator ofFloat14 = ObjectAnimator.ofFloat(m81Var, (Property<m81, Float>) View.TRANSLATION_Y, 0.0f, gl.M(60.0f));
        ofFloat14.setStartDelay(j);
        ofFloat14.setDuration(350L);
        ofFloat14.setInterpolator(q53Var3);
        animatorSet.playTogether(ofFloat14);
        ObjectAnimator ofFloat15 = ObjectAnimator.ofFloat(m81Var, (Property<m81, Float>) property3, 1.0f, 0.0f);
        ofFloat15.setStartDelay(j);
        ofFloat15.setDuration(350L);
        ofFloat15.setInterpolator(q53Var3);
        animatorSet.playTogether(ofFloat15);
        animatorSet.addListener(new rd5(sd5Var12, qd5Var2, ycVar2, windowManager, frameLayout, l81Var));
        animatorSet.start();
        r69Var.K(66);
        u69Var.i();
        u69Var.d();
        return false;
    }
}
