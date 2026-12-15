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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class evc extends FrameLayout {
    public static final /* synthetic */ int h = 0;
    public final float a;
    public float b;
    public float c;
    public float d;
    public float e;
    public final /* synthetic */ fvc f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public evc(fvc fvcVar, Context context) {
        super(context);
        this.f = fvcVar;
        this.a = ViewConfiguration.get(context).getScaledTouchSlop();
        setOutlineProvider(new sj((byte) 22));
        setClipToOutline(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        fvc fvcVar = this.f;
        iwc iwcVar = fvcVar.r;
        iwc iwcVar2 = fvcVar.s;
        iwcVar.setPivotX(iwcVar2.getMeasuredWidth());
        iwcVar.setPivotY(iwcVar2.getMeasuredHeight());
        iwcVar.setTranslationX((1.0f / getScaleX()) * (-bm.M(4.0f)) * fvcVar.w);
        iwcVar.setTranslationY((1.0f / getScaleY()) * (-bm.M(4.0f)) * fvcVar.w);
        iwcVar.setRoundCorners((1.0f / getScaleY()) * bm.M(8.0f) * fvcVar.w);
        iwcVar.setScaleX(((1.0f - fvcVar.w) * 0.6f) + 0.4f);
        iwcVar.setScaleY(((1.0f - fvcVar.w) * 0.6f) + 0.4f);
        iwcVar.setAlpha(Math.min(1.0f, 1.0f - fvcVar.w));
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
        fvc fvcVar = this.f;
        if (fvc.T || fvc.U == null) {
            return false;
        }
        bm.r(fvcVar.O);
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        ViewParent parent = getParent();
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    fvc fvcVar2 = this.f;
                    float f = rawX - fvcVar2.J;
                    float f2 = rawY - fvcVar2.K;
                    if (!fvcVar2.L) {
                        float f3 = (f2 * f2) + (f * f);
                        float f4 = this.a;
                        if (f3 > f4 * f4) {
                            if (parent != null) {
                                parent.requestDisallowInterceptTouchEvent(true);
                            }
                            fvcVar2 = this.f;
                            fvcVar2.L = true;
                            fvcVar2.J = rawX;
                            fvcVar2.K = rawY;
                            f = 0.0f;
                            f2 = 0.0f;
                        }
                    }
                    if (fvcVar2.L) {
                        WindowManager.LayoutParams layoutParams = fvcVar2.d;
                        layoutParams.x = (int) (layoutParams.x + f);
                        layoutParams.y = (int) (layoutParams.y + f2);
                        fvcVar2.J = rawX;
                        fvcVar2.K = rawY;
                        bm.Q3(fvcVar2.c, fvcVar2.a, layoutParams);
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
                        ouc.n((Activity) context, this.f.N);
                    }
                }
                this.f.L = false;
                return false;
            }
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(false);
                Point point = bm.q;
                int i = point.x;
                int i2 = point.y + fvc.W;
                float f5 = this.d;
                float f6 = this.e;
                fvc fvcVar3 = this.f;
                float left = fvcVar3.b.getLeft() + fvcVar3.d.x;
                float measuredWidth = this.f.b.getMeasuredWidth() + left;
                fvc fvcVar4 = this.f;
                float top = fvcVar4.b.getTop() + fvcVar4.d.y;
                float measuredHeight = this.f.b.getMeasuredHeight() + top;
                this.f.P = new AnimatorSet();
                float f7 = this.b;
                if (left < f7) {
                    fvc fvcVar5 = this.f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(fvcVar5.d.x, f7 - fvcVar5.b.getLeft());
                    ofFloat.addUpdateListener(this.f.Q);
                    this.f.P.playTogether(ofFloat);
                } else if (measuredWidth > i - this.c) {
                    fvc fvcVar6 = this.f;
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(fvcVar6.d.x, (i - fvcVar6.b.getRight()) - this.c);
                    ofFloat2.addUpdateListener(this.f.Q);
                    this.f.P.playTogether(ofFloat2);
                }
                if (top < f5) {
                    fvc fvcVar7 = this.f;
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(fvcVar7.d.y, f5 - fvcVar7.b.getTop());
                    ofFloat3.addUpdateListener(this.f.R);
                    this.f.P.playTogether(ofFloat3);
                } else if (measuredHeight > i2 - f6) {
                    fvc fvcVar8 = this.f;
                    ValueAnimator ofFloat4 = ValueAnimator.ofFloat(fvcVar8.d.y, (i2 - fvcVar8.b.getMeasuredHeight()) - f6);
                    ofFloat4.addUpdateListener(this.f.R);
                    this.f.P.playTogether(ofFloat4);
                }
                this.f.P.setDuration(150L).setInterpolator(f73.f);
                this.f.P.start();
            }
            this.f.L = false;
            fvc.U.getClass();
            return true;
        }
        fvc fvcVar9 = this.f;
        fvcVar9.J = rawX;
        fvcVar9.K = rawY;
        fvcVar9.M = System.currentTimeMillis();
        AnimatorSet animatorSet2 = this.f.P;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        return true;
    }
}
