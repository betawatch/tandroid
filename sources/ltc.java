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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ltc extends FrameLayout {
    public static final /* synthetic */ int h = 0;
    public final float a;
    public float b;
    public float c;
    public float d;
    public float e;
    public final /* synthetic */ mtc f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ltc(mtc mtcVar, Context context) {
        super(context);
        this.f = mtcVar;
        this.a = ViewConfiguration.get(context).getScaledTouchSlop();
        setOutlineProvider(new rj((byte) 22));
        setClipToOutline(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        mtc mtcVar = this.f;
        puc pucVar = mtcVar.r;
        puc pucVar2 = mtcVar.s;
        pucVar.setPivotX(pucVar2.getMeasuredWidth());
        pucVar.setPivotY(pucVar2.getMeasuredHeight());
        pucVar.setTranslationX((1.0f / getScaleX()) * (-am.M(4.0f)) * mtcVar.w);
        pucVar.setTranslationY((1.0f / getScaleY()) * (-am.M(4.0f)) * mtcVar.w);
        pucVar.setRoundCorners((1.0f / getScaleY()) * am.M(8.0f) * mtcVar.w);
        pucVar.setScaleX(((1.0f - mtcVar.w) * 0.6f) + 0.4f);
        pucVar.setScaleY(((1.0f - mtcVar.w) * 0.6f) + 0.4f);
        pucVar.setAlpha(Math.min(1.0f, 1.0f - mtcVar.w));
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.b = am.M(16.0f);
        this.c = am.M(16.0f);
        this.d = am.M(60.0f);
        this.e = am.M(16.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0029, code lost:
    
        if (r4 != 3) goto L61;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        mtc mtcVar = this.f;
        if (mtc.T || mtc.U == null) {
            return false;
        }
        am.r(mtcVar.O);
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        ViewParent parent = getParent();
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    mtc mtcVar2 = this.f;
                    float f = rawX - mtcVar2.J;
                    float f2 = rawY - mtcVar2.K;
                    if (!mtcVar2.L) {
                        float f3 = (f2 * f2) + (f * f);
                        float f4 = this.a;
                        if (f3 > f4 * f4) {
                            if (parent != null) {
                                parent.requestDisallowInterceptTouchEvent(true);
                            }
                            mtcVar2 = this.f;
                            mtcVar2.L = true;
                            mtcVar2.J = rawX;
                            mtcVar2.K = rawY;
                            f = 0.0f;
                            f2 = 0.0f;
                        }
                    }
                    if (mtcVar2.L) {
                        WindowManager.LayoutParams layoutParams = mtcVar2.d;
                        layoutParams.x = (int) (layoutParams.x + f);
                        layoutParams.y = (int) (layoutParams.y + f2);
                        mtcVar2.J = rawX;
                        mtcVar2.K = rawY;
                        am.Q3(mtcVar2.c, mtcVar2.a, layoutParams);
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
                        vsc.n((Activity) context, this.f.N);
                    }
                }
                this.f.L = false;
                return false;
            }
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(false);
                Point point = am.q;
                int i = point.x;
                int i2 = point.y + mtc.W;
                float f5 = this.d;
                float f6 = this.e;
                mtc mtcVar3 = this.f;
                float left = mtcVar3.b.getLeft() + mtcVar3.d.x;
                float measuredWidth = this.f.b.getMeasuredWidth() + left;
                mtc mtcVar4 = this.f;
                float top = mtcVar4.b.getTop() + mtcVar4.d.y;
                float measuredHeight = this.f.b.getMeasuredHeight() + top;
                this.f.P = new AnimatorSet();
                float f7 = this.b;
                if (left < f7) {
                    mtc mtcVar5 = this.f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(mtcVar5.d.x, f7 - mtcVar5.b.getLeft());
                    ofFloat.addUpdateListener(this.f.Q);
                    this.f.P.playTogether(ofFloat);
                } else if (measuredWidth > i - this.c) {
                    mtc mtcVar6 = this.f;
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(mtcVar6.d.x, (i - mtcVar6.b.getRight()) - this.c);
                    ofFloat2.addUpdateListener(this.f.Q);
                    this.f.P.playTogether(ofFloat2);
                }
                if (top < f5) {
                    mtc mtcVar7 = this.f;
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(mtcVar7.d.y, f5 - mtcVar7.b.getTop());
                    ofFloat3.addUpdateListener(this.f.R);
                    this.f.P.playTogether(ofFloat3);
                } else if (measuredHeight > i2 - f6) {
                    mtc mtcVar8 = this.f;
                    ValueAnimator ofFloat4 = ValueAnimator.ofFloat(mtcVar8.d.y, (i2 - mtcVar8.b.getMeasuredHeight()) - f6);
                    ofFloat4.addUpdateListener(this.f.R);
                    this.f.P.playTogether(ofFloat4);
                }
                this.f.P.setDuration(150L).setInterpolator(r63.f);
                this.f.P.start();
            }
            this.f.L = false;
            mtc.U.getClass();
            return true;
        }
        mtc mtcVar9 = this.f;
        mtcVar9.J = rawX;
        mtcVar9.K = rawY;
        mtcVar9.M = System.currentTimeMillis();
        AnimatorSet animatorSet2 = this.f.P;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        return true;
    }
}
