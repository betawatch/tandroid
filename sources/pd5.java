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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class pd5 extends FrameLayout {
    public float a;
    public float b;
    public boolean c;
    public AnimatorSet d;
    public final od5 e;
    public final nn3 f;
    public final /* synthetic */ float h;
    public final /* synthetic */ rd5 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pd5(rd5 rd5Var, Context context, float f) {
        super(context);
        this.n = rd5Var;
        this.h = f;
        this.e = new od5(this);
        this.f = new nn3((byte) 15);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        Point point = gl.q;
        int i3 = point.x;
        rd5 rd5Var = this.n;
        if (i3 == rd5Var.K && rd5Var.L == point.y) {
            return;
        }
        rd5Var.K = i3;
        rd5Var.L = point.y;
        if (rd5Var.M < 0.0f) {
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("groupcallpipconfig", 0);
            this.n.M = sharedPreferences.getFloat("relativeX", 1.0f);
            this.n.N = sharedPreferences.getFloat("relativeY", 0.4f);
        }
        rd5 rd5Var2 = rd5.f0;
        if (rd5Var2 != null) {
            rd5 rd5Var3 = this.n;
            float f = rd5Var3.M;
            float f2 = rd5Var3.N;
            float f3 = -gl.M(36.0f);
            rd5Var2.s.x = (int) nf4.A(point.x - (2.0f * f3), gl.M(105.0f), f, f3);
            rd5Var2.s.y = (int) ((point.y - gl.M(105.0f)) * f2);
            rd5Var2.i();
            pd5 pd5Var = rd5Var2.a;
            if (pd5Var.getParent() != null) {
                rd5Var2.n.updateViewLayout(pd5Var, rd5Var2.s);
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
        rd5 rd5Var;
        rd5 rd5Var2;
        xd5 xd5Var;
        ValueAnimator valueAnimator;
        boolean z3 = false;
        if (rd5.f0 == null) {
            return false;
        }
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        ViewParent parent = getParent();
        int action = motionEvent.getAction();
        if (action == 0) {
            getLocationOnScreen(this.n.I);
            rd5 rd5Var3 = this.n;
            int i = rd5Var3.I[0];
            WindowManager.LayoutParams layoutParams = rd5Var3.s;
            rd5Var3.S = i - layoutParams.x;
            rd5Var3.T = r5[1] - layoutParams.y;
            this.a = rawX;
            this.b = rawY;
            System.currentTimeMillis();
            gl.e3(this.e, 300L);
            rd5 rd5Var4 = this.n;
            WindowManager.LayoutParams layoutParams2 = rd5Var4.s;
            rd5Var4.Q = layoutParams2.x;
            rd5Var4.R = layoutParams2.y;
            rd5Var4.Z = true;
            rd5Var4.a();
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
                        rd5 rd5Var5 = this.n;
                        rd5Var5.Y = true;
                        rd5Var5.g(true);
                        this.n.f(false);
                        this.a = rawX;
                        this.b = rawY;
                        f2 = 0.0f;
                        f3 = 0.0f;
                    }
                }
                rd5 rd5Var6 = this.n;
                if (rd5Var6.Y) {
                    rd5Var6.Q += f2;
                    rd5Var6.R += f3;
                    this.a = rawX;
                    this.b = rawY;
                    rd5Var6.j();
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
                            rd5Var = this.n;
                            if (!rd5Var.H && rd5Var.c0 != z) {
                                rd5Var.c0 = z;
                                valueAnimator = rd5Var.e0;
                                if (valueAnimator != null) {
                                    valueAnimator.removeAllListeners();
                                    rd5Var.e0.cancel();
                                }
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(rd5Var.d0, !z ? 1.0f : f);
                                rd5Var.e0 = ofFloat;
                                ofFloat.addUpdateListener(new ch4((Object) rd5Var, (byte) 11));
                                rd5Var.e0.addListener(new eh4((byte) 5, rd5Var, z));
                                rd5Var.e0.setDuration(250L);
                                rd5Var.e0.setInterpolator(q53.f);
                                rd5Var.e0.start();
                            }
                            rd5Var2 = this.n;
                            xd5Var = rd5Var2.W;
                            if (rd5Var2.F != z2) {
                                rd5Var2.F = z2;
                                rd5Var2.c.invalidate();
                                if (!rd5Var2.H) {
                                    rd5Var2.x.K(z2 ? 33 : 0);
                                    rd5Var2.X.d();
                                }
                                if (z2) {
                                    try {
                                        xd5Var.performHapticFeedback(3, 2);
                                    } catch (Exception unused) {
                                    }
                                }
                            }
                            if (xd5Var.s != z2) {
                                xd5Var.invalidate();
                            }
                            xd5Var.s = z2;
                        }
                    } else {
                        f = 0.0f;
                        z = false;
                    }
                    z2 = z;
                    rd5Var = this.n;
                    if (!rd5Var.H) {
                        rd5Var.c0 = z;
                        valueAnimator = rd5Var.e0;
                        if (valueAnimator != null) {
                        }
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(rd5Var.d0, !z ? 1.0f : f);
                        rd5Var.e0 = ofFloat2;
                        ofFloat2.addUpdateListener(new ch4((Object) rd5Var, (byte) 11));
                        rd5Var.e0.addListener(new eh4((byte) 5, rd5Var, z));
                        rd5Var.e0.setDuration(250L);
                        rd5Var.e0.setInterpolator(q53.f);
                        rd5Var.e0.start();
                    }
                    rd5Var2 = this.n;
                    xd5Var = rd5Var2.W;
                    if (rd5Var2.F != z2) {
                    }
                    if (xd5Var.s != z2) {
                    }
                    xd5Var.s = z2;
                }
            }
            return true;
        }
        gl.r(this.f);
        gl.r(this.e);
        rd5 rd5Var7 = this.n;
        if (!rd5Var7.F) {
            rd5Var7.Z = false;
            rd5Var7.a();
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
                rd5 rd5Var8 = this.n;
                if (rd5Var8.M >= 0.0f) {
                    float[] fArr = rd5Var8.J;
                    float f14 = point.x;
                    float f15 = point.y;
                    float f16 = -gl.M(36.0f);
                    fArr[0] = (f9 - f16) / ((f14 - (f16 * 2.0f)) - gl.M(105.0f));
                    fArr[1] = f10 / (f15 - gl.M(105.0f));
                    fArr[0] = Math.min(1.0f, Math.max(0.0f, fArr[0]));
                    fArr[1] = Math.min(1.0f, Math.max(0.0f, fArr[1]));
                    SharedPreferences.Editor edit = a.b.getSharedPreferences("groupcallpipconfig", 0).edit();
                    rd5 rd5Var9 = this.n;
                    float f17 = rd5Var9.J[0];
                    rd5Var9.M = f17;
                    SharedPreferences.Editor putFloat = edit.putFloat("relativeX", f17);
                    rd5 rd5Var10 = this.n;
                    float f18 = rd5Var10.J[1];
                    rd5Var10.N = f18;
                    putFloat.putFloat("relativeY", f18).apply();
                }
            }
            rd5 rd5Var11 = this.n;
            rd5Var11.Y = false;
            rd5Var11.g(false);
            return true;
        }
        if (this.c && VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().setMicMute(true, false, false);
        }
        this.c = false;
        rd5 rd5Var12 = this.n;
        w69 w69Var = rd5Var12.X;
        t69 t69Var = rd5Var12.x;
        yc ycVar = rd5Var12.b;
        pd5 pd5Var = rd5Var12.a;
        m81 m81Var = rd5Var12.c;
        rd5 rd5Var13 = rd5.f0;
        if (rd5Var13 == null) {
            return false;
        }
        rd5Var12.H = true;
        rd5.g0 = true;
        rd5Var12.W.I = true;
        rd5Var13.f(false);
        float measuredWidth5 = (pd5Var.getMeasuredWidth() / 2.0f) + rd5Var12.s.x;
        float measuredWidth6 = ((ycVar.getMeasuredWidth() / 2.0f) + (rd5Var12.P - rd5Var12.S)) - measuredWidth5;
        float measuredHeight4 = ((ycVar.getMeasuredHeight() / 2.0f) + (rd5Var12.O - rd5Var12.T)) - ((pd5Var.getMeasuredHeight() / 2.0f) + rd5Var12.s.y);
        rd5 rd5Var14 = rd5.f0;
        WindowManager windowManager = rd5Var14.n;
        pd5 pd5Var2 = rd5Var14.a;
        yc ycVar2 = rd5Var14.b;
        FrameLayout frameLayout = rd5Var14.d;
        l81 l81Var = rd5Var14.e;
        rd5Var12.e();
        rd5.f0 = null;
        AnimatorSet animatorSet = new AnimatorSet();
        int i4 = t69Var.b0;
        long m = i4 < 33 ? (long) (((1.0f - (i4 / 33.0f)) * t69Var.m()) / 2.0f) : 0L;
        float f19 = rd5Var12.s.x;
        ValueAnimator ofFloat7 = ValueAnimator.ofFloat(f19, measuredWidth6 + f19);
        ofFloat7.addUpdateListener(rd5Var12.U);
        ValueAnimator duration = ofFloat7.setDuration(250L);
        q53 q53Var = q53.f;
        duration.setInterpolator(q53Var);
        animatorSet.playTogether(ofFloat7);
        float f20 = rd5Var12.s.y;
        ValueAnimator ofFloat8 = ValueAnimator.ofFloat(f20, (f20 + measuredHeight4) - gl.M(30.0f), rd5Var12.s.y + measuredHeight4);
        ofFloat8.addUpdateListener(rd5Var12.V);
        ofFloat8.setDuration(250L).setInterpolator(q53Var);
        animatorSet.playTogether(ofFloat8);
        float[] fArr2 = {pd5Var2.getScaleX(), 0.1f};
        Property property = View.SCALE_X;
        animatorSet.playTogether(ObjectAnimator.ofFloat(pd5Var2, (Property<pd5, Float>) property, fArr2).setDuration(180L));
        float[] fArr3 = {pd5Var2.getScaleY(), 0.1f};
        Property property2 = View.SCALE_Y;
        animatorSet.playTogether(ObjectAnimator.ofFloat(pd5Var2, (Property<pd5, Float>) property2, fArr3).setDuration(180L));
        Property property3 = View.ALPHA;
        ObjectAnimator ofFloat9 = ObjectAnimator.ofFloat(pd5Var2, (Property<pd5, Float>) property3, 1.0f, 0.0f);
        ofFloat9.setStartDelay(245L);
        ofFloat9.setDuration(105L);
        animatorSet.playTogether(ofFloat9);
        gl.e3(new nn3((byte) 14), 370L);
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
        animatorSet.addListener(new qd5(rd5Var12, pd5Var2, ycVar2, windowManager, frameLayout, l81Var));
        animatorSet.start();
        t69Var.K(66);
        w69Var.i();
        w69Var.d();
        return false;
    }
}
