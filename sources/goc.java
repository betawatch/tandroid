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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class goc extends FrameLayout {
    public static final /* synthetic */ int h = 0;
    public final float a;
    public float b;
    public float c;
    public float d;
    public float e;
    public final /* synthetic */ hoc f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public goc(hoc hocVar, Context context) {
        super(context);
        this.f = hocVar;
        this.a = ViewConfiguration.get(context).getScaledTouchSlop();
        setOutlineProvider(new yj((byte) 22));
        setClipToOutline(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        hoc hocVar = this.f;
        kpc kpcVar = hocVar.r;
        kpc kpcVar2 = hocVar.s;
        kpcVar.setPivotX(kpcVar2.getMeasuredWidth());
        kpcVar.setPivotY(kpcVar2.getMeasuredHeight());
        kpcVar.setTranslationX((1.0f / getScaleX()) * (-hm.L(4.0f)) * hocVar.w);
        kpcVar.setTranslationY((1.0f / getScaleY()) * (-hm.L(4.0f)) * hocVar.w);
        kpcVar.setRoundCorners((1.0f / getScaleY()) * hm.L(8.0f) * hocVar.w);
        kpcVar.setScaleX(((1.0f - hocVar.w) * 0.6f) + 0.4f);
        kpcVar.setScaleY(((1.0f - hocVar.w) * 0.6f) + 0.4f);
        kpcVar.setAlpha(Math.min(1.0f, 1.0f - hocVar.w));
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.b = hm.L(16.0f);
        this.c = hm.L(16.0f);
        this.d = hm.L(60.0f);
        this.e = hm.L(16.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0029, code lost:
    
        if (r4 != 3) goto L61;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        hoc hocVar = this.f;
        if (hoc.T || hoc.U == null) {
            return false;
        }
        hm.r(hocVar.O);
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        ViewParent parent = getParent();
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    hoc hocVar2 = this.f;
                    float f = rawX - hocVar2.J;
                    float f2 = rawY - hocVar2.K;
                    if (!hocVar2.L) {
                        float f3 = (f2 * f2) + (f * f);
                        float f4 = this.a;
                        if (f3 > f4 * f4) {
                            if (parent != null) {
                                parent.requestDisallowInterceptTouchEvent(true);
                            }
                            hocVar2 = this.f;
                            hocVar2.L = true;
                            hocVar2.J = rawX;
                            hocVar2.K = rawY;
                            f = 0.0f;
                            f2 = 0.0f;
                        }
                    }
                    if (hocVar2.L) {
                        WindowManager.LayoutParams layoutParams = hocVar2.d;
                        layoutParams.x = (int) (layoutParams.x + f);
                        layoutParams.y = (int) (layoutParams.y + f2);
                        hocVar2.J = rawX;
                        hocVar2.K = rawY;
                        hm.N3(hocVar2.c, hocVar2.a, layoutParams);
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
                        pnc.n((Activity) context, this.f.N);
                    }
                }
                this.f.L = false;
                return false;
            }
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(false);
                Point point = hm.q;
                int i = point.x;
                int i2 = point.y + hoc.W;
                float f5 = this.d;
                float f6 = this.e;
                hoc hocVar3 = this.f;
                float left = hocVar3.b.getLeft() + hocVar3.d.x;
                float measuredWidth = this.f.b.getMeasuredWidth() + left;
                hoc hocVar4 = this.f;
                float top = hocVar4.b.getTop() + hocVar4.d.y;
                float measuredHeight = this.f.b.getMeasuredHeight() + top;
                this.f.P = new AnimatorSet();
                float f7 = this.b;
                if (left < f7) {
                    hoc hocVar5 = this.f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(hocVar5.d.x, f7 - hocVar5.b.getLeft());
                    ofFloat.addUpdateListener(this.f.Q);
                    this.f.P.playTogether(ofFloat);
                } else if (measuredWidth > i - this.c) {
                    hoc hocVar6 = this.f;
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(hocVar6.d.x, (i - hocVar6.b.getRight()) - this.c);
                    ofFloat2.addUpdateListener(this.f.Q);
                    this.f.P.playTogether(ofFloat2);
                }
                if (top < f5) {
                    hoc hocVar7 = this.f;
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(hocVar7.d.y, f5 - hocVar7.b.getTop());
                    ofFloat3.addUpdateListener(this.f.R);
                    this.f.P.playTogether(ofFloat3);
                } else if (measuredHeight > i2 - f6) {
                    hoc hocVar8 = this.f;
                    ValueAnimator ofFloat4 = ValueAnimator.ofFloat(hocVar8.d.y, (i2 - hocVar8.b.getMeasuredHeight()) - f6);
                    ofFloat4.addUpdateListener(this.f.R);
                    this.f.P.playTogether(ofFloat4);
                }
                this.f.P.setDuration(150L).setInterpolator(r53.f);
                this.f.P.start();
            }
            this.f.L = false;
            hoc.U.getClass();
            return true;
        }
        hoc hocVar9 = this.f;
        hocVar9.J = rawX;
        hocVar9.K = rawY;
        hocVar9.M = System.currentTimeMillis();
        AnimatorSet animatorSet2 = this.f.P;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        return true;
    }
}
