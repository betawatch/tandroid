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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class lqc extends FrameLayout {
    public static final /* synthetic */ int h = 0;
    public final float a;
    public float b;
    public float c;
    public float d;
    public float e;
    public final /* synthetic */ mqc f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lqc(mqc mqcVar, Context context) {
        super(context);
        this.f = mqcVar;
        this.a = ViewConfiguration.get(context).getScaledTouchSlop();
        setOutlineProvider(new xi((byte) 22));
        setClipToOutline(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        mqc mqcVar = this.f;
        prc prcVar = mqcVar.r;
        prc prcVar2 = mqcVar.s;
        prcVar.setPivotX(prcVar2.getMeasuredWidth());
        prcVar.setPivotY(prcVar2.getMeasuredHeight());
        prcVar.setTranslationX((1.0f / getScaleX()) * (-gl.M(4.0f)) * mqcVar.w);
        prcVar.setTranslationY((1.0f / getScaleY()) * (-gl.M(4.0f)) * mqcVar.w);
        prcVar.setRoundCorners((1.0f / getScaleY()) * gl.M(8.0f) * mqcVar.w);
        prcVar.setScaleX(((1.0f - mqcVar.w) * 0.6f) + 0.4f);
        prcVar.setScaleY(((1.0f - mqcVar.w) * 0.6f) + 0.4f);
        prcVar.setAlpha(Math.min(1.0f, 1.0f - mqcVar.w));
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
        mqc mqcVar = this.f;
        if (mqc.T || mqc.U == null) {
            return false;
        }
        gl.r(mqcVar.O);
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        ViewParent parent = getParent();
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    mqc mqcVar2 = this.f;
                    float f = rawX - mqcVar2.J;
                    float f2 = rawY - mqcVar2.K;
                    if (!mqcVar2.L) {
                        float f3 = (f2 * f2) + (f * f);
                        float f4 = this.a;
                        if (f3 > f4 * f4) {
                            if (parent != null) {
                                parent.requestDisallowInterceptTouchEvent(true);
                            }
                            mqcVar2 = this.f;
                            mqcVar2.L = true;
                            mqcVar2.J = rawX;
                            mqcVar2.K = rawY;
                            f = 0.0f;
                            f2 = 0.0f;
                        }
                    }
                    if (mqcVar2.L) {
                        WindowManager.LayoutParams layoutParams = mqcVar2.d;
                        layoutParams.x = (int) (layoutParams.x + f);
                        layoutParams.y = (int) (layoutParams.y + f2);
                        mqcVar2.J = rawX;
                        mqcVar2.K = rawY;
                        gl.O3(mqcVar2.c, mqcVar2.a, layoutParams);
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
                        vpc.n((Activity) context, this.f.N);
                    }
                }
                this.f.L = false;
                return false;
            }
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(false);
                Point point = gl.q;
                int i = point.x;
                int i2 = point.y + mqc.W;
                float f5 = this.d;
                float f6 = this.e;
                mqc mqcVar3 = this.f;
                float left = mqcVar3.b.getLeft() + mqcVar3.d.x;
                float measuredWidth = this.f.b.getMeasuredWidth() + left;
                mqc mqcVar4 = this.f;
                float top = mqcVar4.b.getTop() + mqcVar4.d.y;
                float measuredHeight = this.f.b.getMeasuredHeight() + top;
                this.f.P = new AnimatorSet();
                float f7 = this.b;
                if (left < f7) {
                    mqc mqcVar5 = this.f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(mqcVar5.d.x, f7 - mqcVar5.b.getLeft());
                    ofFloat.addUpdateListener(this.f.Q);
                    this.f.P.playTogether(ofFloat);
                } else if (measuredWidth > i - this.c) {
                    mqc mqcVar6 = this.f;
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(mqcVar6.d.x, (i - mqcVar6.b.getRight()) - this.c);
                    ofFloat2.addUpdateListener(this.f.Q);
                    this.f.P.playTogether(ofFloat2);
                }
                if (top < f5) {
                    mqc mqcVar7 = this.f;
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(mqcVar7.d.y, f5 - mqcVar7.b.getTop());
                    ofFloat3.addUpdateListener(this.f.R);
                    this.f.P.playTogether(ofFloat3);
                } else if (measuredHeight > i2 - f6) {
                    mqc mqcVar8 = this.f;
                    ValueAnimator ofFloat4 = ValueAnimator.ofFloat(mqcVar8.d.y, (i2 - mqcVar8.b.getMeasuredHeight()) - f6);
                    ofFloat4.addUpdateListener(this.f.R);
                    this.f.P.playTogether(ofFloat4);
                }
                this.f.P.setDuration(150L).setInterpolator(q53.f);
                this.f.P.start();
            }
            this.f.L = false;
            mqc.U.getClass();
            return true;
        }
        mqc mqcVar9 = this.f;
        mqcVar9.J = rawX;
        mqcVar9.K = rawY;
        mqcVar9.M = System.currentTimeMillis();
        AnimatorSet animatorSet2 = this.f.P;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        return true;
    }
}
