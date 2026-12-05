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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class usc extends FrameLayout {
    public static final /* synthetic */ int h = 0;
    public final float a;
    public float b;
    public float c;
    public float d;
    public float e;
    public final /* synthetic */ vsc f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public usc(vsc vscVar, Context context) {
        super(context);
        this.f = vscVar;
        this.a = ViewConfiguration.get(context).getScaledTouchSlop();
        setOutlineProvider(new gj((byte) 22));
        setClipToOutline(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        vsc vscVar = this.f;
        ztc ztcVar = vscVar.r;
        ztc ztcVar2 = vscVar.s;
        ztcVar.setPivotX(ztcVar2.getMeasuredWidth());
        ztcVar.setPivotY(ztcVar2.getMeasuredHeight());
        ztcVar.setTranslationX((1.0f / getScaleX()) * (-pl.M(4.0f)) * vscVar.w);
        ztcVar.setTranslationY((1.0f / getScaleY()) * (-pl.M(4.0f)) * vscVar.w);
        ztcVar.setRoundCorners((1.0f / getScaleY()) * pl.M(8.0f) * vscVar.w);
        ztcVar.setScaleX(((1.0f - vscVar.w) * 0.6f) + 0.4f);
        ztcVar.setScaleY(((1.0f - vscVar.w) * 0.6f) + 0.4f);
        ztcVar.setAlpha(Math.min(1.0f, 1.0f - vscVar.w));
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.b = pl.M(16.0f);
        this.c = pl.M(16.0f);
        this.d = pl.M(60.0f);
        this.e = pl.M(16.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0029, code lost:
    
        if (r4 != 3) goto L61;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        vsc vscVar = this.f;
        if (vsc.T || vsc.U == null) {
            return false;
        }
        pl.r(vscVar.O);
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        ViewParent parent = getParent();
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    vsc vscVar2 = this.f;
                    float f = rawX - vscVar2.J;
                    float f2 = rawY - vscVar2.K;
                    if (!vscVar2.L) {
                        float f3 = (f2 * f2) + (f * f);
                        float f4 = this.a;
                        if (f3 > f4 * f4) {
                            if (parent != null) {
                                parent.requestDisallowInterceptTouchEvent(true);
                            }
                            vscVar2 = this.f;
                            vscVar2.L = true;
                            vscVar2.J = rawX;
                            vscVar2.K = rawY;
                            f = 0.0f;
                            f2 = 0.0f;
                        }
                    }
                    if (vscVar2.L) {
                        WindowManager.LayoutParams layoutParams = vscVar2.d;
                        layoutParams.x = (int) (layoutParams.x + f);
                        layoutParams.y = (int) (layoutParams.y + f2);
                        vscVar2.J = rawX;
                        vscVar2.K = rawY;
                        pl.P3(vscVar2.c, vscVar2.a, layoutParams);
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
                        esc.n((Activity) context, this.f.N);
                    }
                }
                this.f.L = false;
                return false;
            }
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(false);
                Point point = pl.q;
                int i = point.x;
                int i2 = point.y + vsc.W;
                float f5 = this.d;
                float f6 = this.e;
                vsc vscVar3 = this.f;
                float left = vscVar3.b.getLeft() + vscVar3.d.x;
                float measuredWidth = this.f.b.getMeasuredWidth() + left;
                vsc vscVar4 = this.f;
                float top = vscVar4.b.getTop() + vscVar4.d.y;
                float measuredHeight = this.f.b.getMeasuredHeight() + top;
                this.f.P = new AnimatorSet();
                float f7 = this.b;
                if (left < f7) {
                    vsc vscVar5 = this.f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(vscVar5.d.x, f7 - vscVar5.b.getLeft());
                    ofFloat.addUpdateListener(this.f.Q);
                    this.f.P.playTogether(ofFloat);
                } else if (measuredWidth > i - this.c) {
                    vsc vscVar6 = this.f;
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(vscVar6.d.x, (i - vscVar6.b.getRight()) - this.c);
                    ofFloat2.addUpdateListener(this.f.Q);
                    this.f.P.playTogether(ofFloat2);
                }
                if (top < f5) {
                    vsc vscVar7 = this.f;
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(vscVar7.d.y, f5 - vscVar7.b.getTop());
                    ofFloat3.addUpdateListener(this.f.R);
                    this.f.P.playTogether(ofFloat3);
                } else if (measuredHeight > i2 - f6) {
                    vsc vscVar8 = this.f;
                    ValueAnimator ofFloat4 = ValueAnimator.ofFloat(vscVar8.d.y, (i2 - vscVar8.b.getMeasuredHeight()) - f6);
                    ofFloat4.addUpdateListener(this.f.R);
                    this.f.P.playTogether(ofFloat4);
                }
                this.f.P.setDuration(150L).setInterpolator(j63.f);
                this.f.P.start();
            }
            this.f.L = false;
            vsc.U.getClass();
            return true;
        }
        vsc vscVar9 = this.f;
        vscVar9.J = rawX;
        vscVar9.K = rawY;
        vscVar9.M = System.currentTimeMillis();
        AnimatorSet animatorSet2 = this.f.P;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        return true;
    }
}
