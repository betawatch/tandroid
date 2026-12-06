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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ctc extends FrameLayout {
    public static final /* synthetic */ int h = 0;
    public final float a;
    public float b;
    public float c;
    public float d;
    public float e;
    public final /* synthetic */ dtc f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ctc(dtc dtcVar, Context context) {
        super(context);
        this.f = dtcVar;
        this.a = ViewConfiguration.get(context).getScaledTouchSlop();
        setOutlineProvider(new mj((byte) 22));
        setClipToOutline(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        dtc dtcVar = this.f;
        guc gucVar = dtcVar.r;
        guc gucVar2 = dtcVar.s;
        gucVar.setPivotX(gucVar2.getMeasuredWidth());
        gucVar.setPivotY(gucVar2.getMeasuredHeight());
        gucVar.setTranslationX((1.0f / getScaleX()) * (-ul.M(4.0f)) * dtcVar.w);
        gucVar.setTranslationY((1.0f / getScaleY()) * (-ul.M(4.0f)) * dtcVar.w);
        gucVar.setRoundCorners((1.0f / getScaleY()) * ul.M(8.0f) * dtcVar.w);
        gucVar.setScaleX(((1.0f - dtcVar.w) * 0.6f) + 0.4f);
        gucVar.setScaleY(((1.0f - dtcVar.w) * 0.6f) + 0.4f);
        gucVar.setAlpha(Math.min(1.0f, 1.0f - dtcVar.w));
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.b = ul.M(16.0f);
        this.c = ul.M(16.0f);
        this.d = ul.M(60.0f);
        this.e = ul.M(16.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0029, code lost:
    
        if (r4 != 3) goto L61;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        dtc dtcVar = this.f;
        if (dtc.T || dtc.U == null) {
            return false;
        }
        ul.r(dtcVar.O);
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        ViewParent parent = getParent();
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    dtc dtcVar2 = this.f;
                    float f = rawX - dtcVar2.J;
                    float f2 = rawY - dtcVar2.K;
                    if (!dtcVar2.L) {
                        float f3 = (f2 * f2) + (f * f);
                        float f4 = this.a;
                        if (f3 > f4 * f4) {
                            if (parent != null) {
                                parent.requestDisallowInterceptTouchEvent(true);
                            }
                            dtcVar2 = this.f;
                            dtcVar2.L = true;
                            dtcVar2.J = rawX;
                            dtcVar2.K = rawY;
                            f = 0.0f;
                            f2 = 0.0f;
                        }
                    }
                    if (dtcVar2.L) {
                        WindowManager.LayoutParams layoutParams = dtcVar2.d;
                        layoutParams.x = (int) (layoutParams.x + f);
                        layoutParams.y = (int) (layoutParams.y + f2);
                        dtcVar2.J = rawX;
                        dtcVar2.K = rawY;
                        ul.P3(dtcVar2.c, dtcVar2.a, layoutParams);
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
                        msc.n((Activity) context, this.f.N);
                    }
                }
                this.f.L = false;
                return false;
            }
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(false);
                Point point = ul.q;
                int i = point.x;
                int i2 = point.y + dtc.W;
                float f5 = this.d;
                float f6 = this.e;
                dtc dtcVar3 = this.f;
                float left = dtcVar3.b.getLeft() + dtcVar3.d.x;
                float measuredWidth = this.f.b.getMeasuredWidth() + left;
                dtc dtcVar4 = this.f;
                float top = dtcVar4.b.getTop() + dtcVar4.d.y;
                float measuredHeight = this.f.b.getMeasuredHeight() + top;
                this.f.P = new AnimatorSet();
                float f7 = this.b;
                if (left < f7) {
                    dtc dtcVar5 = this.f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(dtcVar5.d.x, f7 - dtcVar5.b.getLeft());
                    ofFloat.addUpdateListener(this.f.Q);
                    this.f.P.playTogether(ofFloat);
                } else if (measuredWidth > i - this.c) {
                    dtc dtcVar6 = this.f;
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(dtcVar6.d.x, (i - dtcVar6.b.getRight()) - this.c);
                    ofFloat2.addUpdateListener(this.f.Q);
                    this.f.P.playTogether(ofFloat2);
                }
                if (top < f5) {
                    dtc dtcVar7 = this.f;
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(dtcVar7.d.y, f5 - dtcVar7.b.getTop());
                    ofFloat3.addUpdateListener(this.f.R);
                    this.f.P.playTogether(ofFloat3);
                } else if (measuredHeight > i2 - f6) {
                    dtc dtcVar8 = this.f;
                    ValueAnimator ofFloat4 = ValueAnimator.ofFloat(dtcVar8.d.y, (i2 - dtcVar8.b.getMeasuredHeight()) - f6);
                    ofFloat4.addUpdateListener(this.f.R);
                    this.f.P.playTogether(ofFloat4);
                }
                this.f.P.setDuration(150L).setInterpolator(n63.f);
                this.f.P.start();
            }
            this.f.L = false;
            dtc.U.getClass();
            return true;
        }
        dtc dtcVar9 = this.f;
        dtcVar9.J = rawX;
        dtcVar9.K = rawY;
        dtcVar9.M = System.currentTimeMillis();
        AnimatorSet animatorSet2 = this.f.P;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        return true;
    }
}
