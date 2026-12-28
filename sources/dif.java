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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class dif extends FrameLayout {
    public static final /* synthetic */ int h = 0;
    public final float a;
    public float b;
    public float c;
    public float d;
    public float e;
    public final /* synthetic */ eif f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dif(eif eifVar, Context context) {
        super(context);
        this.f = eifVar;
        this.a = ViewConfiguration.get(context).getScaledTouchSlop();
        setOutlineProvider(new hk((byte) 25));
        setClipToOutline(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        eif eifVar = this.f;
        jjf jjfVar = eifVar.r;
        jjf jjfVar2 = eifVar.s;
        jjfVar.setPivotX(jjfVar2.getMeasuredWidth());
        jjfVar.setPivotY(jjfVar2.getMeasuredHeight());
        jjfVar.setTranslationX((1.0f / getScaleX()) * (-nm.M(4.0f)) * eifVar.w);
        jjfVar.setTranslationY((1.0f / getScaleY()) * (-nm.M(4.0f)) * eifVar.w);
        jjfVar.setRoundCorners((1.0f / getScaleY()) * nm.M(8.0f) * eifVar.w);
        jjfVar.setScaleX(((1.0f - eifVar.w) * 0.6f) + 0.4f);
        jjfVar.setScaleY(((1.0f - eifVar.w) * 0.6f) + 0.4f);
        jjfVar.setAlpha(Math.min(1.0f, 1.0f - eifVar.w));
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.b = nm.M(16.0f);
        this.c = nm.M(16.0f);
        this.d = nm.M(60.0f);
        this.e = nm.M(16.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0029, code lost:
    
        if (r4 != 3) goto L61;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        eif eifVar = this.f;
        if (eif.W || eif.X == null) {
            return false;
        }
        nm.r(eifVar.R);
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        ViewParent parent = getParent();
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    eif eifVar2 = this.f;
                    float f = rawX - eifVar2.M;
                    float f2 = rawY - eifVar2.N;
                    if (!eifVar2.O) {
                        float f3 = (f2 * f2) + (f * f);
                        float f4 = this.a;
                        if (f3 > f4 * f4) {
                            if (parent != null) {
                                parent.requestDisallowInterceptTouchEvent(true);
                            }
                            eifVar2 = this.f;
                            eifVar2.O = true;
                            eifVar2.M = rawX;
                            eifVar2.N = rawY;
                            f = 0.0f;
                            f2 = 0.0f;
                        }
                    }
                    if (eifVar2.O) {
                        WindowManager.LayoutParams layoutParams = eifVar2.d;
                        layoutParams.x = (int) (layoutParams.x + f);
                        layoutParams.y = (int) (layoutParams.y + f2);
                        eifVar2.M = rawX;
                        eifVar2.N = rawY;
                        nm.S3(eifVar2.c, eifVar2.a, layoutParams);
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
                        lhf.n((Activity) context, this.f.Q);
                    }
                }
                this.f.O = false;
                return false;
            }
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(false);
                Point point = nm.q;
                int i = point.x;
                int i2 = point.y + eif.Z;
                float f5 = this.d;
                float f6 = this.e;
                eif eifVar3 = this.f;
                float left = eifVar3.b.getLeft() + eifVar3.d.x;
                float measuredWidth = this.f.b.getMeasuredWidth() + left;
                eif eifVar4 = this.f;
                float top = eifVar4.b.getTop() + eifVar4.d.y;
                float measuredHeight = this.f.b.getMeasuredHeight() + top;
                this.f.S = new AnimatorSet();
                float f7 = this.b;
                if (left < f7) {
                    eif eifVar5 = this.f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(eifVar5.d.x, f7 - eifVar5.b.getLeft());
                    ofFloat.addUpdateListener(this.f.T);
                    this.f.S.playTogether(ofFloat);
                } else if (measuredWidth > i - this.c) {
                    eif eifVar6 = this.f;
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(eifVar6.d.x, (i - eifVar6.b.getRight()) - this.c);
                    ofFloat2.addUpdateListener(this.f.T);
                    this.f.S.playTogether(ofFloat2);
                }
                if (top < f5) {
                    eif eifVar7 = this.f;
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(eifVar7.d.y, f5 - eifVar7.b.getTop());
                    ofFloat3.addUpdateListener(this.f.U);
                    this.f.S.playTogether(ofFloat3);
                } else if (measuredHeight > i2 - f6) {
                    eif eifVar8 = this.f;
                    ValueAnimator ofFloat4 = ValueAnimator.ofFloat(eifVar8.d.y, (i2 - eifVar8.b.getMeasuredHeight()) - f6);
                    ofFloat4.addUpdateListener(this.f.U);
                    this.f.S.playTogether(ofFloat4);
                }
                this.f.S.setDuration(150L).setInterpolator(h63.f);
                this.f.S.start();
            }
            this.f.O = false;
            eif.X.getClass();
            return true;
        }
        eif eifVar9 = this.f;
        eifVar9.M = rawX;
        eifVar9.N = rawY;
        eifVar9.P = System.currentTimeMillis();
        AnimatorSet animatorSet2 = this.f.S;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        return true;
    }
}
