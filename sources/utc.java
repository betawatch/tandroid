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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class utc extends FrameLayout {
    public static final /* synthetic */ int h = 0;
    public final float a;
    public float b;
    public float c;
    public float d;
    public float e;
    public final /* synthetic */ vtc f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public utc(vtc vtcVar, Context context) {
        super(context);
        this.f = vtcVar;
        this.a = ViewConfiguration.get(context).getScaledTouchSlop();
        setOutlineProvider(new sj((byte) 22));
        setClipToOutline(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        vtc vtcVar = this.f;
        yuc yucVar = vtcVar.r;
        yuc yucVar2 = vtcVar.s;
        yucVar.setPivotX(yucVar2.getMeasuredWidth());
        yucVar.setPivotY(yucVar2.getMeasuredHeight());
        yucVar.setTranslationX((1.0f / getScaleX()) * (-bm.M(4.0f)) * vtcVar.w);
        yucVar.setTranslationY((1.0f / getScaleY()) * (-bm.M(4.0f)) * vtcVar.w);
        yucVar.setRoundCorners((1.0f / getScaleY()) * bm.M(8.0f) * vtcVar.w);
        yucVar.setScaleX(((1.0f - vtcVar.w) * 0.6f) + 0.4f);
        yucVar.setScaleY(((1.0f - vtcVar.w) * 0.6f) + 0.4f);
        yucVar.setAlpha(Math.min(1.0f, 1.0f - vtcVar.w));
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
        vtc vtcVar = this.f;
        if (vtc.T || vtc.U == null) {
            return false;
        }
        bm.r(vtcVar.O);
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        ViewParent parent = getParent();
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    vtc vtcVar2 = this.f;
                    float f = rawX - vtcVar2.J;
                    float f2 = rawY - vtcVar2.K;
                    if (!vtcVar2.L) {
                        float f3 = (f2 * f2) + (f * f);
                        float f4 = this.a;
                        if (f3 > f4 * f4) {
                            if (parent != null) {
                                parent.requestDisallowInterceptTouchEvent(true);
                            }
                            vtcVar2 = this.f;
                            vtcVar2.L = true;
                            vtcVar2.J = rawX;
                            vtcVar2.K = rawY;
                            f = 0.0f;
                            f2 = 0.0f;
                        }
                    }
                    if (vtcVar2.L) {
                        WindowManager.LayoutParams layoutParams = vtcVar2.d;
                        layoutParams.x = (int) (layoutParams.x + f);
                        layoutParams.y = (int) (layoutParams.y + f2);
                        vtcVar2.J = rawX;
                        vtcVar2.K = rawY;
                        bm.Q3(vtcVar2.c, vtcVar2.a, layoutParams);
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
                        etc.n((Activity) context, this.f.N);
                    }
                }
                this.f.L = false;
                return false;
            }
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(false);
                Point point = bm.q;
                int i = point.x;
                int i2 = point.y + vtc.W;
                float f5 = this.d;
                float f6 = this.e;
                vtc vtcVar3 = this.f;
                float left = vtcVar3.b.getLeft() + vtcVar3.d.x;
                float measuredWidth = this.f.b.getMeasuredWidth() + left;
                vtc vtcVar4 = this.f;
                float top = vtcVar4.b.getTop() + vtcVar4.d.y;
                float measuredHeight = this.f.b.getMeasuredHeight() + top;
                this.f.P = new AnimatorSet();
                float f7 = this.b;
                if (left < f7) {
                    vtc vtcVar5 = this.f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(vtcVar5.d.x, f7 - vtcVar5.b.getLeft());
                    ofFloat.addUpdateListener(this.f.Q);
                    this.f.P.playTogether(ofFloat);
                } else if (measuredWidth > i - this.c) {
                    vtc vtcVar6 = this.f;
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(vtcVar6.d.x, (i - vtcVar6.b.getRight()) - this.c);
                    ofFloat2.addUpdateListener(this.f.Q);
                    this.f.P.playTogether(ofFloat2);
                }
                if (top < f5) {
                    vtc vtcVar7 = this.f;
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(vtcVar7.d.y, f5 - vtcVar7.b.getTop());
                    ofFloat3.addUpdateListener(this.f.R);
                    this.f.P.playTogether(ofFloat3);
                } else if (measuredHeight > i2 - f6) {
                    vtc vtcVar8 = this.f;
                    ValueAnimator ofFloat4 = ValueAnimator.ofFloat(vtcVar8.d.y, (i2 - vtcVar8.b.getMeasuredHeight()) - f6);
                    ofFloat4.addUpdateListener(this.f.R);
                    this.f.P.playTogether(ofFloat4);
                }
                this.f.P.setDuration(150L).setInterpolator(t63.f);
                this.f.P.start();
            }
            this.f.L = false;
            vtc.U.getClass();
            return true;
        }
        vtc vtcVar9 = this.f;
        vtcVar9.J = rawX;
        vtcVar9.K = rawY;
        vtcVar9.M = System.currentTimeMillis();
        AnimatorSet animatorSet2 = this.f.P;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        return true;
    }
}
