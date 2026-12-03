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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class ke5 extends FrameLayout {
    public float a;
    public float b;
    public boolean c;
    public AnimatorSet d;
    public final je5 e;
    public final go3 f;
    public final /* synthetic */ float h;
    public final /* synthetic */ me5 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ke5(me5 me5Var, Context context, float f) {
        super(context);
        this.n = me5Var;
        this.h = f;
        this.e = new je5(this);
        this.f = new go3((byte) 15);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        Point point = ol.q;
        int i3 = point.x;
        me5 me5Var = this.n;
        if (i3 == me5Var.K && me5Var.L == point.y) {
            return;
        }
        me5Var.K = i3;
        me5Var.L = point.y;
        if (me5Var.M < 0.0f) {
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("groupcallpipconfig", 0);
            this.n.M = sharedPreferences.getFloat("relativeX", 1.0f);
            this.n.N = sharedPreferences.getFloat("relativeY", 0.4f);
        }
        me5 me5Var2 = me5.f0;
        if (me5Var2 != null) {
            me5 me5Var3 = this.n;
            float f = me5Var3.M;
            float f2 = me5Var3.N;
            float f3 = -ol.M(36.0f);
            me5Var2.s.x = (int) jg4.A(point.x - (2.0f * f3), ol.M(105.0f), f, f3);
            me5Var2.s.y = (int) ((point.y - ol.M(105.0f)) * f2);
            me5Var2.i();
            ke5 ke5Var = me5Var2.a;
            if (ke5Var.getParent() != null) {
                me5Var2.n.updateViewLayout(ke5Var, me5Var2.s);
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
        me5 me5Var;
        me5 me5Var2;
        se5 se5Var;
        ValueAnimator valueAnimator;
        boolean z3 = false;
        if (me5.f0 == null) {
            return false;
        }
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        ViewParent parent = getParent();
        int action = motionEvent.getAction();
        if (action == 0) {
            getLocationOnScreen(this.n.I);
            me5 me5Var3 = this.n;
            int i = me5Var3.I[0];
            WindowManager.LayoutParams layoutParams = me5Var3.s;
            me5Var3.S = i - layoutParams.x;
            me5Var3.T = r5[1] - layoutParams.y;
            this.a = rawX;
            this.b = rawY;
            System.currentTimeMillis();
            ol.e3(this.e, 300L);
            me5 me5Var4 = this.n;
            WindowManager.LayoutParams layoutParams2 = me5Var4.s;
            me5Var4.Q = layoutParams2.x;
            me5Var4.R = layoutParams2.y;
            me5Var4.Z = true;
            me5Var4.a();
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
                        ol.r(this.e);
                        me5 me5Var5 = this.n;
                        me5Var5.Y = true;
                        me5Var5.g(true);
                        this.n.f(false);
                        this.a = rawX;
                        this.b = rawY;
                        f2 = 0.0f;
                        f3 = 0.0f;
                    }
                }
                me5 me5Var6 = this.n;
                if (me5Var6.Y) {
                    me5Var6.Q += f2;
                    me5Var6.R += f3;
                    this.a = rawX;
                    this.b = rawY;
                    me5Var6.j();
                    float measuredWidth = (getMeasuredWidth() / 2.0f) + this.n.Q;
                    float measuredHeight = (getMeasuredHeight() / 2.0f) + this.n.R;
                    float measuredWidth2 = (r1.b.getMeasuredWidth() / 2.0f) + (r1.P - this.n.S);
                    float measuredHeight2 = (r5.b.getMeasuredHeight() / 2.0f) + (r5.O - this.n.T);
                    float f6 = measuredWidth - measuredWidth2;
                    float f7 = measuredHeight - measuredHeight2;
                    float f8 = (f7 * f7) + (f6 * f6);
                    if (f8 < ol.M(80.0f) * ol.M(80.0f)) {
                        f = 0.0f;
                        this.n.W.setRemoveAngle((((measuredWidth <= measuredWidth2 || measuredHeight >= measuredHeight2) && (measuredWidth >= measuredWidth2 || measuredHeight >= measuredHeight2)) ? 90.0d : 270.0d) - Math.toDegrees(Math.atan(f6 / f7)));
                        if (f8 < ol.M(50.0f) * ol.M(50.0f)) {
                            z = true;
                        } else {
                            z = false;
                            z2 = true;
                            me5Var = this.n;
                            if (!me5Var.H && me5Var.c0 != z) {
                                me5Var.c0 = z;
                                valueAnimator = me5Var.e0;
                                if (valueAnimator != null) {
                                    valueAnimator.removeAllListeners();
                                    me5Var.e0.cancel();
                                }
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(me5Var.d0, !z ? 1.0f : f);
                                me5Var.e0 = ofFloat;
                                ofFloat.addUpdateListener(new yh4((Object) me5Var, (byte) 11));
                                me5Var.e0.addListener(new ai4((byte) 5, me5Var, z));
                                me5Var.e0.setDuration(250L);
                                me5Var.e0.setInterpolator(j63.f);
                                me5Var.e0.start();
                            }
                            me5Var2 = this.n;
                            se5Var = me5Var2.W;
                            if (me5Var2.F != z2) {
                                me5Var2.F = z2;
                                me5Var2.c.invalidate();
                                if (!me5Var2.H) {
                                    me5Var2.x.K(z2 ? 33 : 0);
                                    me5Var2.X.d();
                                }
                                if (z2) {
                                    try {
                                        se5Var.performHapticFeedback(3, 2);
                                    } catch (Exception unused) {
                                    }
                                }
                            }
                            if (se5Var.s != z2) {
                                se5Var.invalidate();
                            }
                            se5Var.s = z2;
                        }
                    } else {
                        f = 0.0f;
                        z = false;
                    }
                    z2 = z;
                    me5Var = this.n;
                    if (!me5Var.H) {
                        me5Var.c0 = z;
                        valueAnimator = me5Var.e0;
                        if (valueAnimator != null) {
                        }
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(me5Var.d0, !z ? 1.0f : f);
                        me5Var.e0 = ofFloat2;
                        ofFloat2.addUpdateListener(new yh4((Object) me5Var, (byte) 11));
                        me5Var.e0.addListener(new ai4((byte) 5, me5Var, z));
                        me5Var.e0.setDuration(250L);
                        me5Var.e0.setInterpolator(j63.f);
                        me5Var.e0.start();
                    }
                    me5Var2 = this.n;
                    se5Var = me5Var2.W;
                    if (me5Var2.F != z2) {
                    }
                    if (se5Var.s != z2) {
                    }
                    se5Var.s = z2;
                }
            }
            return true;
        }
        ol.r(this.f);
        ol.r(this.e);
        me5 me5Var7 = this.n;
        if (!me5Var7.F) {
            me5Var7.Z = false;
            me5Var7.a();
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
                Point point = ol.q;
                int i2 = point.x;
                int i3 = point.y;
                float f9 = this.n.s.x;
                float measuredWidth3 = getMeasuredWidth() + f9;
                float f10 = this.n.s.y;
                float measuredHeight3 = getMeasuredHeight() + f10;
                this.d = new AnimatorSet();
                float f11 = -ol.M(36.0f);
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
                int M = ol.M(36.0f) + i3;
                if (f10 < ol.m - ol.M(36.0f)) {
                    float f12 = this.n.s.y;
                    f10 = ol.m - ol.M(36.0f);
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
                this.d.setDuration(150L).setInterpolator(j63.f);
                this.d.start();
                me5 me5Var8 = this.n;
                if (me5Var8.M >= 0.0f) {
                    float[] fArr = me5Var8.J;
                    float f14 = point.x;
                    float f15 = point.y;
                    float f16 = -ol.M(36.0f);
                    fArr[0] = (f9 - f16) / ((f14 - (f16 * 2.0f)) - ol.M(105.0f));
                    fArr[1] = f10 / (f15 - ol.M(105.0f));
                    fArr[0] = Math.min(1.0f, Math.max(0.0f, fArr[0]));
                    fArr[1] = Math.min(1.0f, Math.max(0.0f, fArr[1]));
                    SharedPreferences.Editor edit = a.b.getSharedPreferences("groupcallpipconfig", 0).edit();
                    me5 me5Var9 = this.n;
                    float f17 = me5Var9.J[0];
                    me5Var9.M = f17;
                    SharedPreferences.Editor putFloat = edit.putFloat("relativeX", f17);
                    me5 me5Var10 = this.n;
                    float f18 = me5Var10.J[1];
                    me5Var10.N = f18;
                    putFloat.putFloat("relativeY", f18).apply();
                }
            }
            me5 me5Var11 = this.n;
            me5Var11.Y = false;
            me5Var11.g(false);
            return true;
        }
        if (this.c && VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().setMicMute(true, false, false);
        }
        this.c = false;
        me5 me5Var12 = this.n;
        o79 o79Var = me5Var12.X;
        l79 l79Var = me5Var12.x;
        gd gdVar = me5Var12.b;
        ke5 ke5Var = me5Var12.a;
        y81 y81Var = me5Var12.c;
        me5 me5Var13 = me5.f0;
        if (me5Var13 == null) {
            return false;
        }
        me5Var12.H = true;
        me5.g0 = true;
        me5Var12.W.I = true;
        me5Var13.f(false);
        float measuredWidth5 = (ke5Var.getMeasuredWidth() / 2.0f) + me5Var12.s.x;
        float measuredWidth6 = ((gdVar.getMeasuredWidth() / 2.0f) + (me5Var12.P - me5Var12.S)) - measuredWidth5;
        float measuredHeight4 = ((gdVar.getMeasuredHeight() / 2.0f) + (me5Var12.O - me5Var12.T)) - ((ke5Var.getMeasuredHeight() / 2.0f) + me5Var12.s.y);
        me5 me5Var14 = me5.f0;
        WindowManager windowManager = me5Var14.n;
        ke5 ke5Var2 = me5Var14.a;
        gd gdVar2 = me5Var14.b;
        FrameLayout frameLayout = me5Var14.d;
        x81 x81Var = me5Var14.e;
        me5Var12.e();
        me5.f0 = null;
        AnimatorSet animatorSet = new AnimatorSet();
        int i4 = l79Var.b0;
        long m = i4 < 33 ? (long) (((1.0f - (i4 / 33.0f)) * l79Var.m()) / 2.0f) : 0L;
        float f19 = me5Var12.s.x;
        ValueAnimator ofFloat7 = ValueAnimator.ofFloat(f19, measuredWidth6 + f19);
        ofFloat7.addUpdateListener(me5Var12.U);
        ValueAnimator duration = ofFloat7.setDuration(250L);
        j63 j63Var = j63.f;
        duration.setInterpolator(j63Var);
        animatorSet.playTogether(ofFloat7);
        float f20 = me5Var12.s.y;
        ValueAnimator ofFloat8 = ValueAnimator.ofFloat(f20, (f20 + measuredHeight4) - ol.M(30.0f), me5Var12.s.y + measuredHeight4);
        ofFloat8.addUpdateListener(me5Var12.V);
        ofFloat8.setDuration(250L).setInterpolator(j63Var);
        animatorSet.playTogether(ofFloat8);
        float[] fArr2 = {ke5Var2.getScaleX(), 0.1f};
        Property property = View.SCALE_X;
        animatorSet.playTogether(ObjectAnimator.ofFloat(ke5Var2, (Property<ke5, Float>) property, fArr2).setDuration(180L));
        float[] fArr3 = {ke5Var2.getScaleY(), 0.1f};
        Property property2 = View.SCALE_Y;
        animatorSet.playTogether(ObjectAnimator.ofFloat(ke5Var2, (Property<ke5, Float>) property2, fArr3).setDuration(180L));
        Property property3 = View.ALPHA;
        ObjectAnimator ofFloat9 = ObjectAnimator.ofFloat(ke5Var2, (Property<ke5, Float>) property3, 1.0f, 0.0f);
        ofFloat9.setStartDelay(245L);
        ofFloat9.setDuration(105L);
        animatorSet.playTogether(ofFloat9);
        ol.e3(new go3((byte) 14), 370L);
        long j = m + 530;
        ObjectAnimator ofFloat10 = ObjectAnimator.ofFloat(y81Var, (Property<y81, Float>) property, 1.0f, 1.05f);
        ofFloat10.setDuration(j);
        j63 j63Var2 = j63.j;
        ofFloat10.setInterpolator(j63Var2);
        animatorSet.playTogether(ofFloat10);
        ObjectAnimator ofFloat11 = ObjectAnimator.ofFloat(y81Var, (Property<y81, Float>) property2, 1.0f, 1.05f);
        ofFloat11.setDuration(j);
        ofFloat11.setInterpolator(j63Var2);
        animatorSet.playTogether(ofFloat11);
        ObjectAnimator ofFloat12 = ObjectAnimator.ofFloat(y81Var, (Property<y81, Float>) property, 1.0f, 0.3f);
        ofFloat12.setStartDelay(j);
        ofFloat12.setDuration(350L);
        j63 j63Var3 = j63.h;
        ofFloat12.setInterpolator(j63Var3);
        animatorSet.playTogether(ofFloat12);
        ObjectAnimator ofFloat13 = ObjectAnimator.ofFloat(y81Var, (Property<y81, Float>) property2, 1.0f, 0.3f);
        ofFloat13.setStartDelay(j);
        ofFloat13.setDuration(350L);
        ofFloat13.setInterpolator(j63Var3);
        animatorSet.playTogether(ofFloat13);
        ObjectAnimator ofFloat14 = ObjectAnimator.ofFloat(y81Var, (Property<y81, Float>) View.TRANSLATION_Y, 0.0f, ol.M(60.0f));
        ofFloat14.setStartDelay(j);
        ofFloat14.setDuration(350L);
        ofFloat14.setInterpolator(j63Var3);
        animatorSet.playTogether(ofFloat14);
        ObjectAnimator ofFloat15 = ObjectAnimator.ofFloat(y81Var, (Property<y81, Float>) property3, 1.0f, 0.0f);
        ofFloat15.setStartDelay(j);
        ofFloat15.setDuration(350L);
        ofFloat15.setInterpolator(j63Var3);
        animatorSet.playTogether(ofFloat15);
        animatorSet.addListener(new le5(me5Var12, ke5Var2, gdVar2, windowManager, frameLayout, x81Var));
        animatorSet.start();
        l79Var.K(66);
        o79Var.i();
        o79Var.d();
        return false;
    }
}
