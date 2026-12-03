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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class grc extends FrameLayout {
    public static final /* synthetic */ int h = 0;
    public final float a;
    public float b;
    public float c;
    public float d;
    public float e;
    public final /* synthetic */ hrc f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public grc(hrc hrcVar, Context context) {
        super(context);
        this.f = hrcVar;
        this.a = ViewConfiguration.get(context).getScaledTouchSlop();
        setOutlineProvider(new gj((byte) 22));
        setClipToOutline(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        hrc hrcVar = this.f;
        ksc kscVar = hrcVar.r;
        ksc kscVar2 = hrcVar.s;
        kscVar.setPivotX(kscVar2.getMeasuredWidth());
        kscVar.setPivotY(kscVar2.getMeasuredHeight());
        kscVar.setTranslationX((1.0f / getScaleX()) * (-pl.M(4.0f)) * hrcVar.w);
        kscVar.setTranslationY((1.0f / getScaleY()) * (-pl.M(4.0f)) * hrcVar.w);
        kscVar.setRoundCorners((1.0f / getScaleY()) * pl.M(8.0f) * hrcVar.w);
        kscVar.setScaleX(((1.0f - hrcVar.w) * 0.6f) + 0.4f);
        kscVar.setScaleY(((1.0f - hrcVar.w) * 0.6f) + 0.4f);
        kscVar.setAlpha(Math.min(1.0f, 1.0f - hrcVar.w));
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
        hrc hrcVar = this.f;
        if (hrc.T || hrc.U == null) {
            return false;
        }
        pl.r(hrcVar.O);
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        ViewParent parent = getParent();
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    hrc hrcVar2 = this.f;
                    float f = rawX - hrcVar2.J;
                    float f2 = rawY - hrcVar2.K;
                    if (!hrcVar2.L) {
                        float f3 = (f2 * f2) + (f * f);
                        float f4 = this.a;
                        if (f3 > f4 * f4) {
                            if (parent != null) {
                                parent.requestDisallowInterceptTouchEvent(true);
                            }
                            hrcVar2 = this.f;
                            hrcVar2.L = true;
                            hrcVar2.J = rawX;
                            hrcVar2.K = rawY;
                            f = 0.0f;
                            f2 = 0.0f;
                        }
                    }
                    if (hrcVar2.L) {
                        WindowManager.LayoutParams layoutParams = hrcVar2.d;
                        layoutParams.x = (int) (layoutParams.x + f);
                        layoutParams.y = (int) (layoutParams.y + f2);
                        hrcVar2.J = rawX;
                        hrcVar2.K = rawY;
                        pl.P3(hrcVar2.c, hrcVar2.a, layoutParams);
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
                        qqc.n((Activity) context, this.f.N);
                    }
                }
                this.f.L = false;
                return false;
            }
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(false);
                Point point = pl.q;
                int i = point.x;
                int i2 = point.y + hrc.W;
                float f5 = this.d;
                float f6 = this.e;
                hrc hrcVar3 = this.f;
                float left = hrcVar3.b.getLeft() + hrcVar3.d.x;
                float measuredWidth = this.f.b.getMeasuredWidth() + left;
                hrc hrcVar4 = this.f;
                float top = hrcVar4.b.getTop() + hrcVar4.d.y;
                float measuredHeight = this.f.b.getMeasuredHeight() + top;
                this.f.P = new AnimatorSet();
                float f7 = this.b;
                if (left < f7) {
                    hrc hrcVar5 = this.f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(hrcVar5.d.x, f7 - hrcVar5.b.getLeft());
                    ofFloat.addUpdateListener(this.f.Q);
                    this.f.P.playTogether(ofFloat);
                } else if (measuredWidth > i - this.c) {
                    hrc hrcVar6 = this.f;
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(hrcVar6.d.x, (i - hrcVar6.b.getRight()) - this.c);
                    ofFloat2.addUpdateListener(this.f.Q);
                    this.f.P.playTogether(ofFloat2);
                }
                if (top < f5) {
                    hrc hrcVar7 = this.f;
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(hrcVar7.d.y, f5 - hrcVar7.b.getTop());
                    ofFloat3.addUpdateListener(this.f.R);
                    this.f.P.playTogether(ofFloat3);
                } else if (measuredHeight > i2 - f6) {
                    hrc hrcVar8 = this.f;
                    ValueAnimator ofFloat4 = ValueAnimator.ofFloat(hrcVar8.d.y, (i2 - hrcVar8.b.getMeasuredHeight()) - f6);
                    ofFloat4.addUpdateListener(this.f.R);
                    this.f.P.playTogether(ofFloat4);
                }
                this.f.P.setDuration(150L).setInterpolator(k63.f);
                this.f.P.start();
            }
            this.f.L = false;
            hrc.U.getClass();
            return true;
        }
        hrc hrcVar9 = this.f;
        hrcVar9.J = rawX;
        hrcVar9.K = rawY;
        hrcVar9.M = System.currentTimeMillis();
        AnimatorSet animatorSet2 = this.f.P;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        return true;
    }
}
