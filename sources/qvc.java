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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class qvc extends FrameLayout {
    public static final /* synthetic */ int h = 0;
    public final float a;
    public float b;
    public float c;
    public float d;
    public float e;
    public final /* synthetic */ rvc f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qvc(rvc rvcVar, Context context) {
        super(context);
        this.f = rvcVar;
        this.a = ViewConfiguration.get(context).getScaledTouchSlop();
        setOutlineProvider(new sj((byte) 22));
        setClipToOutline(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        rvc rvcVar = this.f;
        vwc vwcVar = rvcVar.r;
        vwc vwcVar2 = rvcVar.s;
        vwcVar.setPivotX(vwcVar2.getMeasuredWidth());
        vwcVar.setPivotY(vwcVar2.getMeasuredHeight());
        vwcVar.setTranslationX((1.0f / getScaleX()) * (-bm.M(4.0f)) * rvcVar.w);
        vwcVar.setTranslationY((1.0f / getScaleY()) * (-bm.M(4.0f)) * rvcVar.w);
        vwcVar.setRoundCorners((1.0f / getScaleY()) * bm.M(8.0f) * rvcVar.w);
        vwcVar.setScaleX(((1.0f - rvcVar.w) * 0.6f) + 0.4f);
        vwcVar.setScaleY(((1.0f - rvcVar.w) * 0.6f) + 0.4f);
        vwcVar.setAlpha(Math.min(1.0f, 1.0f - rvcVar.w));
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.b = bm.M(16.0f);
        this.c = bm.M(16.0f);
        this.d = bm.M(60.0f);
        this.e = bm.M(16.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0029, code lost:
    
        if (r4 != 3) goto L61;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        rvc rvcVar = this.f;
        if (rvc.T || rvc.U == null) {
            return false;
        }
        bm.r(rvcVar.O);
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        ViewParent parent = getParent();
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    rvc rvcVar2 = this.f;
                    float f = rawX - rvcVar2.J;
                    float f2 = rawY - rvcVar2.K;
                    if (!rvcVar2.L) {
                        float f3 = (f2 * f2) + (f * f);
                        float f4 = this.a;
                        if (f3 > f4 * f4) {
                            if (parent != null) {
                                parent.requestDisallowInterceptTouchEvent(true);
                            }
                            rvcVar2 = this.f;
                            rvcVar2.L = true;
                            rvcVar2.J = rawX;
                            rvcVar2.K = rawY;
                            f = 0.0f;
                            f2 = 0.0f;
                        }
                    }
                    if (rvcVar2.L) {
                        WindowManager.LayoutParams layoutParams = rvcVar2.d;
                        layoutParams.x = (int) (layoutParams.x + f);
                        layoutParams.y = (int) (layoutParams.y + f2);
                        rvcVar2.J = rawX;
                        rvcVar2.K = rawY;
                        bm.Q3(rvcVar2.c, rvcVar2.a, layoutParams);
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
                        avc.n((Activity) context, this.f.N);
                    }
                }
                this.f.L = false;
                return false;
            }
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(false);
                Point point = bm.q;
                int i = point.x;
                int i2 = point.y + rvc.W;
                float f5 = this.d;
                float f6 = this.e;
                rvc rvcVar3 = this.f;
                float left = rvcVar3.b.getLeft() + rvcVar3.d.x;
                float measuredWidth = this.f.b.getMeasuredWidth() + left;
                rvc rvcVar4 = this.f;
                float top = rvcVar4.b.getTop() + rvcVar4.d.y;
                float measuredHeight = this.f.b.getMeasuredHeight() + top;
                this.f.P = new AnimatorSet();
                float f7 = this.b;
                if (left < f7) {
                    rvc rvcVar5 = this.f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(rvcVar5.d.x, f7 - rvcVar5.b.getLeft());
                    ofFloat.addUpdateListener(this.f.Q);
                    this.f.P.playTogether(ofFloat);
                } else if (measuredWidth > i - this.c) {
                    rvc rvcVar6 = this.f;
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(rvcVar6.d.x, (i - rvcVar6.b.getRight()) - this.c);
                    ofFloat2.addUpdateListener(this.f.Q);
                    this.f.P.playTogether(ofFloat2);
                }
                if (top < f5) {
                    rvc rvcVar7 = this.f;
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(rvcVar7.d.y, f5 - rvcVar7.b.getTop());
                    ofFloat3.addUpdateListener(this.f.R);
                    this.f.P.playTogether(ofFloat3);
                } else if (measuredHeight > i2 - f6) {
                    rvc rvcVar8 = this.f;
                    ValueAnimator ofFloat4 = ValueAnimator.ofFloat(rvcVar8.d.y, (i2 - rvcVar8.b.getMeasuredHeight()) - f6);
                    ofFloat4.addUpdateListener(this.f.R);
                    this.f.P.playTogether(ofFloat4);
                }
                this.f.P.setDuration(150L).setInterpolator(f73.f);
                this.f.P.start();
            }
            this.f.L = false;
            rvc.U.getClass();
            return true;
        }
        rvc rvcVar9 = this.f;
        rvcVar9.J = rawX;
        rvcVar9.K = rawY;
        rvcVar9.M = System.currentTimeMillis();
        AnimatorSet animatorSet2 = this.f.P;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        return true;
    }
}
