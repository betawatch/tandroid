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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class dg5 extends FrameLayout {
    public float a;
    public float b;
    public boolean c;
    public AnimatorSet d;
    public final cg5 e;
    public final qo3 f;
    public final /* synthetic */ float h;
    public final /* synthetic */ fg5 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dg5(fg5 fg5Var, Context context, float f) {
        super(context);
        this.n = fg5Var;
        this.h = f;
        this.e = new cg5(this);
        this.f = new qo3((byte) 15);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        Point point = bm.q;
        int i3 = point.x;
        fg5 fg5Var = this.n;
        if (i3 == fg5Var.K && fg5Var.L == point.y) {
            return;
        }
        fg5Var.K = i3;
        fg5Var.L = point.y;
        if (fg5Var.M < 0.0f) {
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("groupcallpipconfig", 0);
            this.n.M = sharedPreferences.getFloat("relativeX", 1.0f);
            this.n.N = sharedPreferences.getFloat("relativeY", 0.4f);
        }
        fg5 fg5Var2 = fg5.f0;
        if (fg5Var2 != null) {
            fg5 fg5Var3 = this.n;
            float f = fg5Var3.M;
            float f2 = fg5Var3.N;
            float f3 = -bm.M(36.0f);
            fg5Var2.s.x = (int) bh4.A(point.x - (2.0f * f3), bm.M(105.0f), f, f3);
            fg5Var2.s.y = (int) ((point.y - bm.M(105.0f)) * f2);
            fg5Var2.i();
            dg5 dg5Var = fg5Var2.a;
            if (dg5Var.getParent() != null) {
                fg5Var2.n.updateViewLayout(dg5Var, fg5Var2.s);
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
        fg5 fg5Var;
        fg5 fg5Var2;
        kg5 kg5Var;
        ValueAnimator valueAnimator;
        boolean z3 = false;
        if (fg5.f0 == null) {
            return false;
        }
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        ViewParent parent = getParent();
        int action = motionEvent.getAction();
        if (action == 0) {
            getLocationOnScreen(this.n.I);
            fg5 fg5Var3 = this.n;
            int i = fg5Var3.I[0];
            WindowManager.LayoutParams layoutParams = fg5Var3.s;
            fg5Var3.S = i - layoutParams.x;
            fg5Var3.T = r5[1] - layoutParams.y;
            this.a = rawX;
            this.b = rawY;
            System.currentTimeMillis();
            bm.g3(this.e, 300L);
            fg5 fg5Var4 = this.n;
            WindowManager.LayoutParams layoutParams2 = fg5Var4.s;
            fg5Var4.Q = layoutParams2.x;
            fg5Var4.R = layoutParams2.y;
            fg5Var4.Z = true;
            fg5Var4.a();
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
                        fg5 fg5Var5 = this.n;
                        fg5Var5.Y = true;
                        fg5Var5.g(true);
                        this.n.f(false);
                        this.a = rawX;
                        this.b = rawY;
                        f2 = 0.0f;
                        f3 = 0.0f;
                    }
                }
                fg5 fg5Var6 = this.n;
                if (fg5Var6.Y) {
                    fg5Var6.Q += f2;
                    fg5Var6.R += f3;
                    this.a = rawX;
                    this.b = rawY;
                    fg5Var6.j();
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
                            fg5Var = this.n;
                            if (!fg5Var.H && fg5Var.c0 != z) {
                                fg5Var.c0 = z;
                                valueAnimator = fg5Var.e0;
                                if (valueAnimator != null) {
                                    valueAnimator.removeAllListeners();
                                    fg5Var.e0.cancel();
                                }
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(fg5Var.d0, !z ? 1.0f : f);
                                fg5Var.e0 = ofFloat;
                                ofFloat.addUpdateListener(new gc4((Object) fg5Var, (byte) 19));
                                fg5Var.e0.addListener(new si4((byte) 5, fg5Var, z));
                                fg5Var.e0.setDuration(250L);
                                fg5Var.e0.setInterpolator(t63.f);
                                fg5Var.e0.start();
                            }
                            fg5Var2 = this.n;
                            kg5Var = fg5Var2.W;
                            if (fg5Var2.F != z2) {
                                fg5Var2.F = z2;
                                fg5Var2.c.invalidate();
                                if (!fg5Var2.H) {
                                    fg5Var2.x.L(z2 ? 33 : 0);
                                    fg5Var2.X.d();
                                }
                                if (z2) {
                                    try {
                                        kg5Var.performHapticFeedback(3, 2);
                                    } catch (Exception unused) {
                                    }
                                }
                            }
                            if (kg5Var.s != z2) {
                                kg5Var.invalidate();
                            }
                            kg5Var.s = z2;
                        }
                    } else {
                        f = 0.0f;
                        z = false;
                    }
                    z2 = z;
                    fg5Var = this.n;
                    if (!fg5Var.H) {
                        fg5Var.c0 = z;
                        valueAnimator = fg5Var.e0;
                        if (valueAnimator != null) {
                        }
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(fg5Var.d0, !z ? 1.0f : f);
                        fg5Var.e0 = ofFloat2;
                        ofFloat2.addUpdateListener(new gc4((Object) fg5Var, (byte) 19));
                        fg5Var.e0.addListener(new si4((byte) 5, fg5Var, z));
                        fg5Var.e0.setDuration(250L);
                        fg5Var.e0.setInterpolator(t63.f);
                        fg5Var.e0.start();
                    }
                    fg5Var2 = this.n;
                    kg5Var = fg5Var2.W;
                    if (fg5Var2.F != z2) {
                    }
                    if (kg5Var.s != z2) {
                    }
                    kg5Var.s = z2;
                }
            }
            return true;
        }
        bm.r(this.f);
        bm.r(this.e);
        fg5 fg5Var7 = this.n;
        if (!fg5Var7.F) {
            fg5Var7.Z = false;
            fg5Var7.a();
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
                this.d.setDuration(150L).setInterpolator(t63.f);
                this.d.start();
                fg5 fg5Var8 = this.n;
                if (fg5Var8.M >= 0.0f) {
                    float[] fArr = fg5Var8.J;
                    float f14 = point.x;
                    float f15 = point.y;
                    float f16 = -bm.M(36.0f);
                    fArr[0] = (f9 - f16) / ((f14 - (f16 * 2.0f)) - bm.M(105.0f));
                    fArr[1] = f10 / (f15 - bm.M(105.0f));
                    fArr[0] = Math.min(1.0f, Math.max(0.0f, fArr[0]));
                    fArr[1] = Math.min(1.0f, Math.max(0.0f, fArr[1]));
                    SharedPreferences.Editor edit = a.b.getSharedPreferences("groupcallpipconfig", 0).edit();
                    fg5 fg5Var9 = this.n;
                    float f17 = fg5Var9.J[0];
                    fg5Var9.M = f17;
                    SharedPreferences.Editor putFloat = edit.putFloat("relativeX", f17);
                    fg5 fg5Var10 = this.n;
                    float f18 = fg5Var10.J[1];
                    fg5Var10.N = f18;
                    putFloat.putFloat("relativeY", f18).apply();
                }
            }
            fg5 fg5Var11 = this.n;
            fg5Var11.Y = false;
            fg5Var11.g(false);
            return true;
        }
        if (this.c && VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().setMicMute(true, false, false);
        }
        this.c = false;
        fg5 fg5Var12 = this.n;
        la9 la9Var = fg5Var12.X;
        ia9 ia9Var = fg5Var12.x;
        kd kdVar = fg5Var12.b;
        dg5 dg5Var = fg5Var12.a;
        k91 k91Var = fg5Var12.c;
        fg5 fg5Var13 = fg5.f0;
        if (fg5Var13 == null) {
            return false;
        }
        fg5Var12.H = true;
        fg5.g0 = true;
        fg5Var12.W.I = true;
        fg5Var13.f(false);
        float measuredWidth5 = (dg5Var.getMeasuredWidth() / 2.0f) + fg5Var12.s.x;
        float measuredWidth6 = ((kdVar.getMeasuredWidth() / 2.0f) + (fg5Var12.P - fg5Var12.S)) - measuredWidth5;
        float measuredHeight4 = ((kdVar.getMeasuredHeight() / 2.0f) + (fg5Var12.O - fg5Var12.T)) - ((dg5Var.getMeasuredHeight() / 2.0f) + fg5Var12.s.y);
        fg5 fg5Var14 = fg5.f0;
        WindowManager windowManager = fg5Var14.n;
        dg5 dg5Var2 = fg5Var14.a;
        kd kdVar2 = fg5Var14.b;
        FrameLayout frameLayout = fg5Var14.d;
        j91 j91Var = fg5Var14.e;
        fg5Var12.e();
        fg5.f0 = null;
        AnimatorSet animatorSet = new AnimatorSet();
        int i4 = ia9Var.b0;
        long n = i4 < 33 ? (long) (((1.0f - (i4 / 33.0f)) * ia9Var.n()) / 2.0f) : 0L;
        float f19 = fg5Var12.s.x;
        ValueAnimator ofFloat7 = ValueAnimator.ofFloat(f19, measuredWidth6 + f19);
        ofFloat7.addUpdateListener(fg5Var12.U);
        ValueAnimator duration = ofFloat7.setDuration(250L);
        t63 t63Var = t63.f;
        duration.setInterpolator(t63Var);
        animatorSet.playTogether(ofFloat7);
        float f20 = fg5Var12.s.y;
        ValueAnimator ofFloat8 = ValueAnimator.ofFloat(f20, (f20 + measuredHeight4) - bm.M(30.0f), fg5Var12.s.y + measuredHeight4);
        ofFloat8.addUpdateListener(fg5Var12.V);
        ofFloat8.setDuration(250L).setInterpolator(t63Var);
        animatorSet.playTogether(ofFloat8);
        float[] fArr2 = {dg5Var2.getScaleX(), 0.1f};
        Property property = View.SCALE_X;
        animatorSet.playTogether(ObjectAnimator.ofFloat(dg5Var2, (Property<dg5, Float>) property, fArr2).setDuration(180L));
        float[] fArr3 = {dg5Var2.getScaleY(), 0.1f};
        Property property2 = View.SCALE_Y;
        animatorSet.playTogether(ObjectAnimator.ofFloat(dg5Var2, (Property<dg5, Float>) property2, fArr3).setDuration(180L));
        Property property3 = View.ALPHA;
        ObjectAnimator ofFloat9 = ObjectAnimator.ofFloat(dg5Var2, (Property<dg5, Float>) property3, 1.0f, 0.0f);
        ofFloat9.setStartDelay(245L);
        ofFloat9.setDuration(105L);
        animatorSet.playTogether(ofFloat9);
        bm.g3(new qo3((byte) 14), 370L);
        long j = n + 530;
        ObjectAnimator ofFloat10 = ObjectAnimator.ofFloat(k91Var, (Property<k91, Float>) property, 1.0f, 1.05f);
        ofFloat10.setDuration(j);
        t63 t63Var2 = t63.j;
        ofFloat10.setInterpolator(t63Var2);
        animatorSet.playTogether(ofFloat10);
        ObjectAnimator ofFloat11 = ObjectAnimator.ofFloat(k91Var, (Property<k91, Float>) property2, 1.0f, 1.05f);
        ofFloat11.setDuration(j);
        ofFloat11.setInterpolator(t63Var2);
        animatorSet.playTogether(ofFloat11);
        ObjectAnimator ofFloat12 = ObjectAnimator.ofFloat(k91Var, (Property<k91, Float>) property, 1.0f, 0.3f);
        ofFloat12.setStartDelay(j);
        ofFloat12.setDuration(350L);
        t63 t63Var3 = t63.h;
        ofFloat12.setInterpolator(t63Var3);
        animatorSet.playTogether(ofFloat12);
        ObjectAnimator ofFloat13 = ObjectAnimator.ofFloat(k91Var, (Property<k91, Float>) property2, 1.0f, 0.3f);
        ofFloat13.setStartDelay(j);
        ofFloat13.setDuration(350L);
        ofFloat13.setInterpolator(t63Var3);
        animatorSet.playTogether(ofFloat13);
        ObjectAnimator ofFloat14 = ObjectAnimator.ofFloat(k91Var, (Property<k91, Float>) View.TRANSLATION_Y, 0.0f, bm.M(60.0f));
        ofFloat14.setStartDelay(j);
        ofFloat14.setDuration(350L);
        ofFloat14.setInterpolator(t63Var3);
        animatorSet.playTogether(ofFloat14);
        ObjectAnimator ofFloat15 = ObjectAnimator.ofFloat(k91Var, (Property<k91, Float>) property3, 1.0f, 0.0f);
        ofFloat15.setStartDelay(j);
        ofFloat15.setDuration(350L);
        ofFloat15.setInterpolator(t63Var3);
        animatorSet.playTogether(ofFloat15);
        animatorSet.addListener(new eg5(fg5Var12, dg5Var2, kdVar2, windowManager, frameLayout, j91Var));
        animatorSet.start();
        ia9Var.L(66);
        la9Var.i();
        la9Var.d();
        return false;
    }
}
