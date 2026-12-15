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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ovc extends FrameLayout {
    public static final /* synthetic */ int h = 0;
    public final float a;
    public float b;
    public float c;
    public float d;
    public float e;
    public final /* synthetic */ pvc f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ovc(pvc pvcVar, Context context) {
        super(context);
        this.f = pvcVar;
        this.a = ViewConfiguration.get(context).getScaledTouchSlop();
        setOutlineProvider(new sj((byte) 22));
        setClipToOutline(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        pvc pvcVar = this.f;
        twc twcVar = pvcVar.r;
        twc twcVar2 = pvcVar.s;
        twcVar.setPivotX(twcVar2.getMeasuredWidth());
        twcVar.setPivotY(twcVar2.getMeasuredHeight());
        twcVar.setTranslationX((1.0f / getScaleX()) * (-bm.M(4.0f)) * pvcVar.w);
        twcVar.setTranslationY((1.0f / getScaleY()) * (-bm.M(4.0f)) * pvcVar.w);
        twcVar.setRoundCorners((1.0f / getScaleY()) * bm.M(8.0f) * pvcVar.w);
        twcVar.setScaleX(((1.0f - pvcVar.w) * 0.6f) + 0.4f);
        twcVar.setScaleY(((1.0f - pvcVar.w) * 0.6f) + 0.4f);
        twcVar.setAlpha(Math.min(1.0f, 1.0f - pvcVar.w));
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
        pvc pvcVar = this.f;
        if (pvc.T || pvc.U == null) {
            return false;
        }
        bm.r(pvcVar.O);
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        ViewParent parent = getParent();
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    pvc pvcVar2 = this.f;
                    float f = rawX - pvcVar2.J;
                    float f2 = rawY - pvcVar2.K;
                    if (!pvcVar2.L) {
                        float f3 = (f2 * f2) + (f * f);
                        float f4 = this.a;
                        if (f3 > f4 * f4) {
                            if (parent != null) {
                                parent.requestDisallowInterceptTouchEvent(true);
                            }
                            pvcVar2 = this.f;
                            pvcVar2.L = true;
                            pvcVar2.J = rawX;
                            pvcVar2.K = rawY;
                            f = 0.0f;
                            f2 = 0.0f;
                        }
                    }
                    if (pvcVar2.L) {
                        WindowManager.LayoutParams layoutParams = pvcVar2.d;
                        layoutParams.x = (int) (layoutParams.x + f);
                        layoutParams.y = (int) (layoutParams.y + f2);
                        pvcVar2.J = rawX;
                        pvcVar2.K = rawY;
                        bm.Q3(pvcVar2.c, pvcVar2.a, layoutParams);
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
                        yuc.n((Activity) context, this.f.N);
                    }
                }
                this.f.L = false;
                return false;
            }
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(false);
                Point point = bm.q;
                int i = point.x;
                int i2 = point.y + pvc.W;
                float f5 = this.d;
                float f6 = this.e;
                pvc pvcVar3 = this.f;
                float left = pvcVar3.b.getLeft() + pvcVar3.d.x;
                float measuredWidth = this.f.b.getMeasuredWidth() + left;
                pvc pvcVar4 = this.f;
                float top = pvcVar4.b.getTop() + pvcVar4.d.y;
                float measuredHeight = this.f.b.getMeasuredHeight() + top;
                this.f.P = new AnimatorSet();
                float f7 = this.b;
                if (left < f7) {
                    pvc pvcVar5 = this.f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(pvcVar5.d.x, f7 - pvcVar5.b.getLeft());
                    ofFloat.addUpdateListener(this.f.Q);
                    this.f.P.playTogether(ofFloat);
                } else if (measuredWidth > i - this.c) {
                    pvc pvcVar6 = this.f;
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(pvcVar6.d.x, (i - pvcVar6.b.getRight()) - this.c);
                    ofFloat2.addUpdateListener(this.f.Q);
                    this.f.P.playTogether(ofFloat2);
                }
                if (top < f5) {
                    pvc pvcVar7 = this.f;
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(pvcVar7.d.y, f5 - pvcVar7.b.getTop());
                    ofFloat3.addUpdateListener(this.f.R);
                    this.f.P.playTogether(ofFloat3);
                } else if (measuredHeight > i2 - f6) {
                    pvc pvcVar8 = this.f;
                    ValueAnimator ofFloat4 = ValueAnimator.ofFloat(pvcVar8.d.y, (i2 - pvcVar8.b.getMeasuredHeight()) - f6);
                    ofFloat4.addUpdateListener(this.f.R);
                    this.f.P.playTogether(ofFloat4);
                }
                this.f.P.setDuration(150L).setInterpolator(f73.f);
                this.f.P.start();
            }
            this.f.L = false;
            pvc.U.getClass();
            return true;
        }
        pvc pvcVar9 = this.f;
        pvcVar9.J = rawX;
        pvcVar9.K = rawY;
        pvcVar9.M = System.currentTimeMillis();
        AnimatorSet animatorSet2 = this.f.P;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        return true;
    }
}
