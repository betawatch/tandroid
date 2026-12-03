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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class frc extends FrameLayout {
    public static final /* synthetic */ int h = 0;
    public final float a;
    public float b;
    public float c;
    public float d;
    public float e;
    public final /* synthetic */ grc f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public frc(grc grcVar, Context context) {
        super(context);
        this.f = grcVar;
        this.a = ViewConfiguration.get(context).getScaledTouchSlop();
        setOutlineProvider(new fj((byte) 22));
        setClipToOutline(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        grc grcVar = this.f;
        jsc jscVar = grcVar.r;
        jsc jscVar2 = grcVar.s;
        jscVar.setPivotX(jscVar2.getMeasuredWidth());
        jscVar.setPivotY(jscVar2.getMeasuredHeight());
        jscVar.setTranslationX((1.0f / getScaleX()) * (-ol.M(4.0f)) * grcVar.w);
        jscVar.setTranslationY((1.0f / getScaleY()) * (-ol.M(4.0f)) * grcVar.w);
        jscVar.setRoundCorners((1.0f / getScaleY()) * ol.M(8.0f) * grcVar.w);
        jscVar.setScaleX(((1.0f - grcVar.w) * 0.6f) + 0.4f);
        jscVar.setScaleY(((1.0f - grcVar.w) * 0.6f) + 0.4f);
        jscVar.setAlpha(Math.min(1.0f, 1.0f - grcVar.w));
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.b = ol.M(16.0f);
        this.c = ol.M(16.0f);
        this.d = ol.M(60.0f);
        this.e = ol.M(16.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0029, code lost:
    
        if (r4 != 3) goto L61;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        grc grcVar = this.f;
        if (grc.T || grc.U == null) {
            return false;
        }
        ol.r(grcVar.O);
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        ViewParent parent = getParent();
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    grc grcVar2 = this.f;
                    float f = rawX - grcVar2.J;
                    float f2 = rawY - grcVar2.K;
                    if (!grcVar2.L) {
                        float f3 = (f2 * f2) + (f * f);
                        float f4 = this.a;
                        if (f3 > f4 * f4) {
                            if (parent != null) {
                                parent.requestDisallowInterceptTouchEvent(true);
                            }
                            grcVar2 = this.f;
                            grcVar2.L = true;
                            grcVar2.J = rawX;
                            grcVar2.K = rawY;
                            f = 0.0f;
                            f2 = 0.0f;
                        }
                    }
                    if (grcVar2.L) {
                        WindowManager.LayoutParams layoutParams = grcVar2.d;
                        layoutParams.x = (int) (layoutParams.x + f);
                        layoutParams.y = (int) (layoutParams.y + f2);
                        grcVar2.J = rawX;
                        grcVar2.K = rawY;
                        ol.O3(grcVar2.c, grcVar2.a, layoutParams);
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
                        pqc.n((Activity) context, this.f.N);
                    }
                }
                this.f.L = false;
                return false;
            }
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(false);
                Point point = ol.q;
                int i = point.x;
                int i2 = point.y + grc.W;
                float f5 = this.d;
                float f6 = this.e;
                grc grcVar3 = this.f;
                float left = grcVar3.b.getLeft() + grcVar3.d.x;
                float measuredWidth = this.f.b.getMeasuredWidth() + left;
                grc grcVar4 = this.f;
                float top = grcVar4.b.getTop() + grcVar4.d.y;
                float measuredHeight = this.f.b.getMeasuredHeight() + top;
                this.f.P = new AnimatorSet();
                float f7 = this.b;
                if (left < f7) {
                    grc grcVar5 = this.f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(grcVar5.d.x, f7 - grcVar5.b.getLeft());
                    ofFloat.addUpdateListener(this.f.Q);
                    this.f.P.playTogether(ofFloat);
                } else if (measuredWidth > i - this.c) {
                    grc grcVar6 = this.f;
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(grcVar6.d.x, (i - grcVar6.b.getRight()) - this.c);
                    ofFloat2.addUpdateListener(this.f.Q);
                    this.f.P.playTogether(ofFloat2);
                }
                if (top < f5) {
                    grc grcVar7 = this.f;
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(grcVar7.d.y, f5 - grcVar7.b.getTop());
                    ofFloat3.addUpdateListener(this.f.R);
                    this.f.P.playTogether(ofFloat3);
                } else if (measuredHeight > i2 - f6) {
                    grc grcVar8 = this.f;
                    ValueAnimator ofFloat4 = ValueAnimator.ofFloat(grcVar8.d.y, (i2 - grcVar8.b.getMeasuredHeight()) - f6);
                    ofFloat4.addUpdateListener(this.f.R);
                    this.f.P.playTogether(ofFloat4);
                }
                this.f.P.setDuration(150L).setInterpolator(j63.f);
                this.f.P.start();
            }
            this.f.L = false;
            grc.U.getClass();
            return true;
        }
        grc grcVar9 = this.f;
        grcVar9.J = rawX;
        grcVar9.K = rawY;
        grcVar9.M = System.currentTimeMillis();
        AnimatorSet animatorSet2 = this.f.P;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        return true;
    }
}
