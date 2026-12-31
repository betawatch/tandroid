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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class cuf extends FrameLayout {
    public static final /* synthetic */ int h = 0;
    public final float a;
    public float b;
    public float c;
    public float d;
    public float e;
    public final /* synthetic */ duf f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cuf(duf dufVar, Context context) {
        super(context);
        this.f = dufVar;
        this.a = ViewConfiguration.get(context).getScaledTouchSlop();
        setOutlineProvider(new jk((byte) 25));
        setClipToOutline(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        duf dufVar = this.f;
        hvf hvfVar = dufVar.r;
        hvf hvfVar2 = dufVar.s;
        hvfVar.setPivotX(hvfVar2.getMeasuredWidth());
        hvfVar.setPivotY(hvfVar2.getMeasuredHeight());
        hvfVar.setTranslationX((1.0f / getScaleX()) * (-pm.M(4.0f)) * dufVar.w);
        hvfVar.setTranslationY((1.0f / getScaleY()) * (-pm.M(4.0f)) * dufVar.w);
        hvfVar.setRoundCorners((1.0f / getScaleY()) * pm.M(8.0f) * dufVar.w);
        hvfVar.setScaleX(((1.0f - dufVar.w) * 0.6f) + 0.4f);
        hvfVar.setScaleY(((1.0f - dufVar.w) * 0.6f) + 0.4f);
        hvfVar.setAlpha(Math.min(1.0f, 1.0f - dufVar.w));
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.b = pm.M(16.0f);
        this.c = pm.M(16.0f);
        this.d = pm.M(60.0f);
        this.e = pm.M(16.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0029, code lost:
    
        if (r4 != 3) goto L61;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        duf dufVar = this.f;
        if (duf.W || duf.X == null) {
            return false;
        }
        pm.r(dufVar.R);
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        ViewParent parent = getParent();
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    duf dufVar2 = this.f;
                    float f = rawX - dufVar2.M;
                    float f2 = rawY - dufVar2.N;
                    if (!dufVar2.O) {
                        float f3 = (f2 * f2) + (f * f);
                        float f4 = this.a;
                        if (f3 > f4 * f4) {
                            if (parent != null) {
                                parent.requestDisallowInterceptTouchEvent(true);
                            }
                            dufVar2 = this.f;
                            dufVar2.O = true;
                            dufVar2.M = rawX;
                            dufVar2.N = rawY;
                            f = 0.0f;
                            f2 = 0.0f;
                        }
                    }
                    if (dufVar2.O) {
                        WindowManager.LayoutParams layoutParams = dufVar2.d;
                        layoutParams.x = (int) (layoutParams.x + f);
                        layoutParams.y = (int) (layoutParams.y + f2);
                        dufVar2.M = rawX;
                        dufVar2.N = rawY;
                        pm.S3(dufVar2.c, dufVar2.a, layoutParams);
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
                        mtf.n((Activity) context, this.f.Q);
                    }
                }
                this.f.O = false;
                return false;
            }
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(false);
                Point point = pm.q;
                int i = point.x;
                int i2 = point.y + duf.Z;
                float f5 = this.d;
                float f6 = this.e;
                duf dufVar3 = this.f;
                float left = dufVar3.b.getLeft() + dufVar3.d.x;
                float measuredWidth = this.f.b.getMeasuredWidth() + left;
                duf dufVar4 = this.f;
                float top = dufVar4.b.getTop() + dufVar4.d.y;
                float measuredHeight = this.f.b.getMeasuredHeight() + top;
                this.f.S = new AnimatorSet();
                float f7 = this.b;
                if (left < f7) {
                    duf dufVar5 = this.f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(dufVar5.d.x, f7 - dufVar5.b.getLeft());
                    ofFloat.addUpdateListener(this.f.T);
                    this.f.S.playTogether(ofFloat);
                } else if (measuredWidth > i - this.c) {
                    duf dufVar6 = this.f;
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(dufVar6.d.x, (i - dufVar6.b.getRight()) - this.c);
                    ofFloat2.addUpdateListener(this.f.T);
                    this.f.S.playTogether(ofFloat2);
                }
                if (top < f5) {
                    duf dufVar7 = this.f;
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(dufVar7.d.y, f5 - dufVar7.b.getTop());
                    ofFloat3.addUpdateListener(this.f.U);
                    this.f.S.playTogether(ofFloat3);
                } else if (measuredHeight > i2 - f6) {
                    duf dufVar8 = this.f;
                    ValueAnimator ofFloat4 = ValueAnimator.ofFloat(dufVar8.d.y, (i2 - dufVar8.b.getMeasuredHeight()) - f6);
                    ofFloat4.addUpdateListener(this.f.U);
                    this.f.S.playTogether(ofFloat4);
                }
                this.f.S.setDuration(150L).setInterpolator(t43.f);
                this.f.S.start();
            }
            this.f.O = false;
            duf.X.getClass();
            return true;
        }
        duf dufVar9 = this.f;
        dufVar9.M = rawX;
        dufVar9.N = rawY;
        dufVar9.P = System.currentTimeMillis();
        AnimatorSet animatorSet2 = this.f.S;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        return true;
    }
}
