// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Canvas;
import android.graphics.Point;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import android.view.WindowManager;
import android.widget.FrameLayout;
import org.telegram.messenger.a;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class iqc extends FrameLayout {
    public static final /* synthetic */ int h = 0;
    public final float a;
    public float b;
    public float c;
    public float d;
    public float e;
    public final /* synthetic */ jqc f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iqc(jqc jqcVar, Context context) {
        super(context);
        this.f = jqcVar;
        this.a = ViewConfiguration.get(context).getScaledTouchSlop();
        setOutlineProvider(new xi((byte) 22));
        setClipToOutline(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        jqc jqcVar = this.f;
        nrc nrcVar = jqcVar.r;
        nrc nrcVar2 = jqcVar.s;
        nrcVar.setPivotX(nrcVar2.getMeasuredWidth());
        nrcVar.setPivotY(nrcVar2.getMeasuredHeight());
        nrcVar.setTranslationX((1.0f / getScaleX()) * (-gl.M(4.0f)) * jqcVar.w);
        nrcVar.setTranslationY((1.0f / getScaleY()) * (-gl.M(4.0f)) * jqcVar.w);
        nrcVar.setRoundCorners((1.0f / getScaleY()) * gl.M(8.0f) * jqcVar.w);
        nrcVar.setScaleX(((1.0f - jqcVar.w) * 0.6f) + 0.4f);
        nrcVar.setScaleY(((1.0f - jqcVar.w) * 0.6f) + 0.4f);
        nrcVar.setAlpha(Math.min(1.0f, 1.0f - jqcVar.w));
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.b = gl.M(16.0f);
        this.c = gl.M(16.0f);
        this.d = gl.M(60.0f);
        this.e = gl.M(16.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0029, code lost:
    
        if (r4 != 3) goto L61;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        jqc jqcVar = this.f;
        if (jqc.T || jqc.U == null) {
            return false;
        }
        gl.r(jqcVar.O);
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        ViewParent parent = getParent();
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    jqc jqcVar2 = this.f;
                    float f = rawX - jqcVar2.J;
                    float f2 = rawY - jqcVar2.K;
                    if (!jqcVar2.L) {
                        float f3 = (f2 * f2) + (f * f);
                        float f4 = this.a;
                        if (f3 > f4 * f4) {
                            if (parent != null) {
                                parent.requestDisallowInterceptTouchEvent(true);
                            }
                            jqcVar2 = this.f;
                            jqcVar2.L = true;
                            jqcVar2.J = rawX;
                            jqcVar2.K = rawY;
                            f = 0.0f;
                            f2 = 0.0f;
                        }
                    }
                    if (jqcVar2.L) {
                        WindowManager.LayoutParams layoutParams = jqcVar2.d;
                        layoutParams.x = (int) (layoutParams.x + f);
                        layoutParams.y = (int) (layoutParams.y + f2);
                        jqcVar2.J = rawX;
                        jqcVar2.K = rawY;
                        gl.O3(jqcVar2.c, jqcVar2.a, layoutParams);
                        return true;
                    }
                }
            }
            AnimatorSet animatorSet = this.f.P;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            if (motionEvent.getAction() == 1 && !this.f.L && System.currentTimeMillis() - this.f.M < 150) {
                Context context = getContext();
                if (context instanceof LaunchActivity) {
                    if (a.x) {
                        Intent intent = new Intent(context, (Class<?>) LaunchActivity.class);
                        intent.setAction("voip");
                        context.startActivity(intent);
                    } else {
                        spc.n((Activity) context, this.f.N);
                    }
                }
                this.f.L = false;
                return false;
            }
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(false);
                Point point = gl.q;
                int i = point.x;
                int i2 = point.y + jqc.W;
                float f5 = this.d;
                float f6 = this.e;
                jqc jqcVar3 = this.f;
                float left = jqcVar3.b.getLeft() + jqcVar3.d.x;
                float measuredWidth = this.f.b.getMeasuredWidth() + left;
                jqc jqcVar4 = this.f;
                float top = jqcVar4.b.getTop() + jqcVar4.d.y;
                float measuredHeight = this.f.b.getMeasuredHeight() + top;
                this.f.P = new AnimatorSet();
                float f7 = this.b;
                if (left < f7) {
                    jqc jqcVar5 = this.f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(jqcVar5.d.x, f7 - jqcVar5.b.getLeft());
                    ofFloat.addUpdateListener(this.f.Q);
                    this.f.P.playTogether(ofFloat);
                } else if (measuredWidth > i - this.c) {
                    jqc jqcVar6 = this.f;
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(jqcVar6.d.x, (i - jqcVar6.b.getRight()) - this.c);
                    ofFloat2.addUpdateListener(this.f.Q);
                    this.f.P.playTogether(ofFloat2);
                }
                if (top < f5) {
                    jqc jqcVar7 = this.f;
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(jqcVar7.d.y, f5 - jqcVar7.b.getTop());
                    ofFloat3.addUpdateListener(this.f.R);
                    this.f.P.playTogether(ofFloat3);
                } else if (measuredHeight > i2 - f6) {
                    jqc jqcVar8 = this.f;
                    ValueAnimator ofFloat4 = ValueAnimator.ofFloat(jqcVar8.d.y, (i2 - jqcVar8.b.getMeasuredHeight()) - f6);
                    ofFloat4.addUpdateListener(this.f.R);
                    this.f.P.playTogether(ofFloat4);
                }
                this.f.P.setDuration(150L).setInterpolator(q53.f);
                this.f.P.start();
            }
            this.f.L = false;
            jqc.U.getClass();
            return true;
        }
        jqc jqcVar9 = this.f;
        jqcVar9.J = rawX;
        jqcVar9.K = rawY;
        jqcVar9.M = System.currentTimeMillis();
        AnimatorSet animatorSet2 = this.f.P;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        return true;
    }
}
