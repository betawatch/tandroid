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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class cqe extends FrameLayout {
    public static final /* synthetic */ int h = 0;
    public final float a;
    public float b;
    public float c;
    public float d;
    public float e;
    public final /* synthetic */ dqe f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cqe(dqe dqeVar, Context context) {
        super(context);
        this.f = dqeVar;
        this.a = ViewConfiguration.get(context).getScaledTouchSlop();
        setOutlineProvider(new sk((byte) 20));
        setClipToOutline(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        dqe dqeVar = this.f;
        ire ireVar = dqeVar.r;
        ire ireVar2 = dqeVar.s;
        ireVar.setPivotX(ireVar2.getMeasuredWidth());
        ireVar.setPivotY(ireVar2.getMeasuredHeight());
        ireVar.setTranslationX((1.0f / getScaleX()) * (-an.M(4.0f)) * dqeVar.w);
        ireVar.setTranslationY((1.0f / getScaleY()) * (-an.M(4.0f)) * dqeVar.w);
        ireVar.setRoundCorners((1.0f / getScaleY()) * an.M(8.0f) * dqeVar.w);
        ireVar.setScaleX(((1.0f - dqeVar.w) * 0.6f) + 0.4f);
        ireVar.setScaleY(((1.0f - dqeVar.w) * 0.6f) + 0.4f);
        ireVar.setAlpha(Math.min(1.0f, 1.0f - dqeVar.w));
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.b = an.M(16.0f);
        this.c = an.M(16.0f);
        this.d = an.M(60.0f);
        this.e = an.M(16.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0029, code lost:
    
        if (r4 != 3) goto L61;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        dqe dqeVar = this.f;
        if (dqe.W || dqe.X == null) {
            return false;
        }
        an.r(dqeVar.R);
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        ViewParent parent = getParent();
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    dqe dqeVar2 = this.f;
                    float f = rawX - dqeVar2.M;
                    float f2 = rawY - dqeVar2.N;
                    if (!dqeVar2.O) {
                        float f3 = (f2 * f2) + (f * f);
                        float f4 = this.a;
                        if (f3 > f4 * f4) {
                            if (parent != null) {
                                parent.requestDisallowInterceptTouchEvent(true);
                            }
                            dqeVar2 = this.f;
                            dqeVar2.O = true;
                            dqeVar2.M = rawX;
                            dqeVar2.N = rawY;
                            f = 0.0f;
                            f2 = 0.0f;
                        }
                    }
                    if (dqeVar2.O) {
                        WindowManager.LayoutParams layoutParams = dqeVar2.d;
                        layoutParams.x = (int) (layoutParams.x + f);
                        layoutParams.y = (int) (layoutParams.y + f2);
                        dqeVar2.M = rawX;
                        dqeVar2.N = rawY;
                        an.S3(dqeVar2.c, dqeVar2.a, layoutParams);
                        return true;
                    }
                }
            }
            AnimatorSet animatorSet = this.f.S;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            if (motionEvent.getAction() == 1 && !this.f.O && System.currentTimeMillis() - this.f.P < 150) {
                Context context = getContext();
                if (context instanceof LaunchActivity) {
                    if (a.x) {
                        Intent intent = new Intent(context, (Class<?>) LaunchActivity.class);
                        intent.setAction("voip");
                        context.startActivity(intent);
                    } else {
                        jpe.n((Activity) context, this.f.Q);
                    }
                }
                this.f.O = false;
                return false;
            }
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(false);
                Point point = an.q;
                int i = point.x;
                int i2 = point.y + dqe.Z;
                float f5 = this.d;
                float f6 = this.e;
                dqe dqeVar3 = this.f;
                float left = dqeVar3.b.getLeft() + dqeVar3.d.x;
                float measuredWidth = this.f.b.getMeasuredWidth() + left;
                dqe dqeVar4 = this.f;
                float top = dqeVar4.b.getTop() + dqeVar4.d.y;
                float measuredHeight = this.f.b.getMeasuredHeight() + top;
                this.f.S = new AnimatorSet();
                float f7 = this.b;
                if (left < f7) {
                    dqe dqeVar5 = this.f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(dqeVar5.d.x, f7 - dqeVar5.b.getLeft());
                    ofFloat.addUpdateListener(this.f.T);
                    this.f.S.playTogether(ofFloat);
                } else if (measuredWidth > i - this.c) {
                    dqe dqeVar6 = this.f;
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(dqeVar6.d.x, (i - dqeVar6.b.getRight()) - this.c);
                    ofFloat2.addUpdateListener(this.f.T);
                    this.f.S.playTogether(ofFloat2);
                }
                if (top < f5) {
                    dqe dqeVar7 = this.f;
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(dqeVar7.d.y, f5 - dqeVar7.b.getTop());
                    ofFloat3.addUpdateListener(this.f.U);
                    this.f.S.playTogether(ofFloat3);
                } else if (measuredHeight > i2 - f6) {
                    dqe dqeVar8 = this.f;
                    ValueAnimator ofFloat4 = ValueAnimator.ofFloat(dqeVar8.d.y, (i2 - dqeVar8.b.getMeasuredHeight()) - f6);
                    ofFloat4.addUpdateListener(this.f.U);
                    this.f.S.playTogether(ofFloat4);
                }
                this.f.S.setDuration(150L).setInterpolator(c93.f);
                this.f.S.start();
            }
            this.f.O = false;
            dqe.X.getClass();
            return true;
        }
        dqe dqeVar9 = this.f;
        dqeVar9.M = rawX;
        dqeVar9.N = rawY;
        dqeVar9.P = System.currentTimeMillis();
        AnimatorSet animatorSet2 = this.f.S;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        return true;
    }
}
