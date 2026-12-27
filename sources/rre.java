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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class rre extends FrameLayout {
    public static final /* synthetic */ int h = 0;
    public final float a;
    public float b;
    public float c;
    public float d;
    public float e;
    public final /* synthetic */ sre f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rre(sre sreVar, Context context) {
        super(context);
        this.f = sreVar;
        this.a = ViewConfiguration.get(context).getScaledTouchSlop();
        setOutlineProvider(new sk((byte) 20));
        setClipToOutline(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        sre sreVar = this.f;
        xse xseVar = sreVar.r;
        xse xseVar2 = sreVar.s;
        xseVar.setPivotX(xseVar2.getMeasuredWidth());
        xseVar.setPivotY(xseVar2.getMeasuredHeight());
        xseVar.setTranslationX((1.0f / getScaleX()) * (-an.M(4.0f)) * sreVar.w);
        xseVar.setTranslationY((1.0f / getScaleY()) * (-an.M(4.0f)) * sreVar.w);
        xseVar.setRoundCorners((1.0f / getScaleY()) * an.M(8.0f) * sreVar.w);
        xseVar.setScaleX(((1.0f - sreVar.w) * 0.6f) + 0.4f);
        xseVar.setScaleY(((1.0f - sreVar.w) * 0.6f) + 0.4f);
        xseVar.setAlpha(Math.min(1.0f, 1.0f - sreVar.w));
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.b = an.M(16.0f);
        this.c = an.M(16.0f);
        this.d = an.M(60.0f);
        this.e = an.M(16.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0029, code lost:
    
        if (r4 != 3) goto L61;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        sre sreVar = this.f;
        if (sre.W || sre.X == null) {
            return false;
        }
        an.r(sreVar.R);
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        ViewParent parent = getParent();
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    sre sreVar2 = this.f;
                    float f = rawX - sreVar2.M;
                    float f2 = rawY - sreVar2.N;
                    if (!sreVar2.O) {
                        float f3 = (f2 * f2) + (f * f);
                        float f4 = this.a;
                        if (f3 > f4 * f4) {
                            if (parent != null) {
                                parent.requestDisallowInterceptTouchEvent(true);
                            }
                            sreVar2 = this.f;
                            sreVar2.O = true;
                            sreVar2.M = rawX;
                            sreVar2.N = rawY;
                            f = 0.0f;
                            f2 = 0.0f;
                        }
                    }
                    if (sreVar2.O) {
                        WindowManager.LayoutParams layoutParams = sreVar2.d;
                        layoutParams.x = (int) (layoutParams.x + f);
                        layoutParams.y = (int) (layoutParams.y + f2);
                        sreVar2.M = rawX;
                        sreVar2.N = rawY;
                        an.S3(sreVar2.c, sreVar2.a, layoutParams);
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
                        yqe.n((Activity) context, this.f.Q);
                    }
                }
                this.f.O = false;
                return false;
            }
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(false);
                Point point = an.q;
                int i = point.x;
                int i2 = point.y + sre.Z;
                float f5 = this.d;
                float f6 = this.e;
                sre sreVar3 = this.f;
                float left = sreVar3.b.getLeft() + sreVar3.d.x;
                float measuredWidth = this.f.b.getMeasuredWidth() + left;
                sre sreVar4 = this.f;
                float top = sreVar4.b.getTop() + sreVar4.d.y;
                float measuredHeight = this.f.b.getMeasuredHeight() + top;
                this.f.S = new AnimatorSet();
                float f7 = this.b;
                if (left < f7) {
                    sre sreVar5 = this.f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(sreVar5.d.x, f7 - sreVar5.b.getLeft());
                    ofFloat.addUpdateListener(this.f.T);
                    this.f.S.playTogether(ofFloat);
                } else if (measuredWidth > i - this.c) {
                    sre sreVar6 = this.f;
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(sreVar6.d.x, (i - sreVar6.b.getRight()) - this.c);
                    ofFloat2.addUpdateListener(this.f.T);
                    this.f.S.playTogether(ofFloat2);
                }
                if (top < f5) {
                    sre sreVar7 = this.f;
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(sreVar7.d.y, f5 - sreVar7.b.getTop());
                    ofFloat3.addUpdateListener(this.f.U);
                    this.f.S.playTogether(ofFloat3);
                } else if (measuredHeight > i2 - f6) {
                    sre sreVar8 = this.f;
                    ValueAnimator ofFloat4 = ValueAnimator.ofFloat(sreVar8.d.y, (i2 - sreVar8.b.getMeasuredHeight()) - f6);
                    ofFloat4.addUpdateListener(this.f.U);
                    this.f.S.playTogether(ofFloat4);
                }
                this.f.S.setDuration(150L).setInterpolator(d93.f);
                this.f.S.start();
            }
            this.f.O = false;
            sre.X.getClass();
            return true;
        }
        sre sreVar9 = this.f;
        sreVar9.M = rawX;
        sreVar9.N = rawY;
        sreVar9.P = System.currentTimeMillis();
        AnimatorSet animatorSet2 = this.f.S;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        return true;
    }
}
