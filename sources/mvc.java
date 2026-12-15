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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class mvc extends FrameLayout {
    public static final /* synthetic */ int h = 0;
    public final float a;
    public float b;
    public float c;
    public float d;
    public float e;
    public final /* synthetic */ nvc f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mvc(nvc nvcVar, Context context) {
        super(context);
        this.f = nvcVar;
        this.a = ViewConfiguration.get(context).getScaledTouchSlop();
        setOutlineProvider(new sj((byte) 22));
        setClipToOutline(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        nvc nvcVar = this.f;
        qwc qwcVar = nvcVar.r;
        qwc qwcVar2 = nvcVar.s;
        qwcVar.setPivotX(qwcVar2.getMeasuredWidth());
        qwcVar.setPivotY(qwcVar2.getMeasuredHeight());
        qwcVar.setTranslationX((1.0f / getScaleX()) * (-bm.M(4.0f)) * nvcVar.w);
        qwcVar.setTranslationY((1.0f / getScaleY()) * (-bm.M(4.0f)) * nvcVar.w);
        qwcVar.setRoundCorners((1.0f / getScaleY()) * bm.M(8.0f) * nvcVar.w);
        qwcVar.setScaleX(((1.0f - nvcVar.w) * 0.6f) + 0.4f);
        qwcVar.setScaleY(((1.0f - nvcVar.w) * 0.6f) + 0.4f);
        qwcVar.setAlpha(Math.min(1.0f, 1.0f - nvcVar.w));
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
        nvc nvcVar = this.f;
        if (nvc.T || nvc.U == null) {
            return false;
        }
        bm.r(nvcVar.O);
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        ViewParent parent = getParent();
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    nvc nvcVar2 = this.f;
                    float f = rawX - nvcVar2.J;
                    float f2 = rawY - nvcVar2.K;
                    if (!nvcVar2.L) {
                        float f3 = (f2 * f2) + (f * f);
                        float f4 = this.a;
                        if (f3 > f4 * f4) {
                            if (parent != null) {
                                parent.requestDisallowInterceptTouchEvent(true);
                            }
                            nvcVar2 = this.f;
                            nvcVar2.L = true;
                            nvcVar2.J = rawX;
                            nvcVar2.K = rawY;
                            f = 0.0f;
                            f2 = 0.0f;
                        }
                    }
                    if (nvcVar2.L) {
                        WindowManager.LayoutParams layoutParams = nvcVar2.d;
                        layoutParams.x = (int) (layoutParams.x + f);
                        layoutParams.y = (int) (layoutParams.y + f2);
                        nvcVar2.J = rawX;
                        nvcVar2.K = rawY;
                        bm.Q3(nvcVar2.c, nvcVar2.a, layoutParams);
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
                        wuc.n((Activity) context, this.f.N);
                    }
                }
                this.f.L = false;
                return false;
            }
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(false);
                Point point = bm.q;
                int i = point.x;
                int i2 = point.y + nvc.W;
                float f5 = this.d;
                float f6 = this.e;
                nvc nvcVar3 = this.f;
                float left = nvcVar3.b.getLeft() + nvcVar3.d.x;
                float measuredWidth = this.f.b.getMeasuredWidth() + left;
                nvc nvcVar4 = this.f;
                float top = nvcVar4.b.getTop() + nvcVar4.d.y;
                float measuredHeight = this.f.b.getMeasuredHeight() + top;
                this.f.P = new AnimatorSet();
                float f7 = this.b;
                if (left < f7) {
                    nvc nvcVar5 = this.f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(nvcVar5.d.x, f7 - nvcVar5.b.getLeft());
                    ofFloat.addUpdateListener(this.f.Q);
                    this.f.P.playTogether(ofFloat);
                } else if (measuredWidth > i - this.c) {
                    nvc nvcVar6 = this.f;
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(nvcVar6.d.x, (i - nvcVar6.b.getRight()) - this.c);
                    ofFloat2.addUpdateListener(this.f.Q);
                    this.f.P.playTogether(ofFloat2);
                }
                if (top < f5) {
                    nvc nvcVar7 = this.f;
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(nvcVar7.d.y, f5 - nvcVar7.b.getTop());
                    ofFloat3.addUpdateListener(this.f.R);
                    this.f.P.playTogether(ofFloat3);
                } else if (measuredHeight > i2 - f6) {
                    nvc nvcVar8 = this.f;
                    ValueAnimator ofFloat4 = ValueAnimator.ofFloat(nvcVar8.d.y, (i2 - nvcVar8.b.getMeasuredHeight()) - f6);
                    ofFloat4.addUpdateListener(this.f.R);
                    this.f.P.playTogether(ofFloat4);
                }
                this.f.P.setDuration(150L).setInterpolator(f73.f);
                this.f.P.start();
            }
            this.f.L = false;
            nvc.U.getClass();
            return true;
        }
        nvc nvcVar9 = this.f;
        nvcVar9.J = rawX;
        nvcVar9.K = rawY;
        nvcVar9.M = System.currentTimeMillis();
        AnimatorSet animatorSet2 = this.f.P;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        return true;
    }
}
