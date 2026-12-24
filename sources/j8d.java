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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class j8d extends FrameLayout {
    public static final /* synthetic */ int h = 0;
    public final float a;
    public float b;
    public float c;
    public float d;
    public float e;
    public final /* synthetic */ k8d f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j8d(k8d k8dVar, Context context) {
        super(context);
        this.f = k8dVar;
        this.a = ViewConfiguration.get(context).getScaledTouchSlop();
        setOutlineProvider(new tk((byte) 20));
        setClipToOutline(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        k8d k8dVar = this.f;
        r9d r9dVar = k8dVar.r;
        r9d r9dVar2 = k8dVar.s;
        r9dVar.setPivotX(r9dVar2.getMeasuredWidth());
        r9dVar.setPivotY(r9dVar2.getMeasuredHeight());
        r9dVar.setTranslationX((1.0f / getScaleX()) * (-cn.M(4.0f)) * k8dVar.w);
        r9dVar.setTranslationY((1.0f / getScaleY()) * (-cn.M(4.0f)) * k8dVar.w);
        r9dVar.setRoundCorners((1.0f / getScaleY()) * cn.M(8.0f) * k8dVar.w);
        r9dVar.setScaleX(((1.0f - k8dVar.w) * 0.6f) + 0.4f);
        r9dVar.setScaleY(((1.0f - k8dVar.w) * 0.6f) + 0.4f);
        r9dVar.setAlpha(Math.min(1.0f, 1.0f - k8dVar.w));
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.b = cn.M(16.0f);
        this.c = cn.M(16.0f);
        this.d = cn.M(60.0f);
        this.e = cn.M(16.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0029, code lost:
    
        if (r4 != 3) goto L61;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        k8d k8dVar = this.f;
        if (k8d.W || k8d.X == null) {
            return false;
        }
        cn.r(k8dVar.R);
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        ViewParent parent = getParent();
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    k8d k8dVar2 = this.f;
                    float f = rawX - k8dVar2.M;
                    float f2 = rawY - k8dVar2.N;
                    if (!k8dVar2.O) {
                        float f3 = (f2 * f2) + (f * f);
                        float f4 = this.a;
                        if (f3 > f4 * f4) {
                            if (parent != null) {
                                parent.requestDisallowInterceptTouchEvent(true);
                            }
                            k8dVar2 = this.f;
                            k8dVar2.O = true;
                            k8dVar2.M = rawX;
                            k8dVar2.N = rawY;
                            f = 0.0f;
                            f2 = 0.0f;
                        }
                    }
                    if (k8dVar2.O) {
                        WindowManager.LayoutParams layoutParams = k8dVar2.d;
                        layoutParams.x = (int) (layoutParams.x + f);
                        layoutParams.y = (int) (layoutParams.y + f2);
                        k8dVar2.M = rawX;
                        k8dVar2.N = rawY;
                        cn.R3(k8dVar2.c, k8dVar2.a, layoutParams);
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
                        r7d.n((Activity) context, this.f.Q);
                    }
                }
                this.f.O = false;
                return false;
            }
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(false);
                Point point = cn.q;
                int i = point.x;
                int i2 = point.y + k8d.Z;
                float f5 = this.d;
                float f6 = this.e;
                k8d k8dVar3 = this.f;
                float left = k8dVar3.b.getLeft() + k8dVar3.d.x;
                float measuredWidth = this.f.b.getMeasuredWidth() + left;
                k8d k8dVar4 = this.f;
                float top = k8dVar4.b.getTop() + k8dVar4.d.y;
                float measuredHeight = this.f.b.getMeasuredHeight() + top;
                this.f.S = new AnimatorSet();
                float f7 = this.b;
                if (left < f7) {
                    k8d k8dVar5 = this.f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(k8dVar5.d.x, f7 - k8dVar5.b.getLeft());
                    ofFloat.addUpdateListener(this.f.T);
                    this.f.S.playTogether(ofFloat);
                } else if (measuredWidth > i - this.c) {
                    k8d k8dVar6 = this.f;
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(k8dVar6.d.x, (i - k8dVar6.b.getRight()) - this.c);
                    ofFloat2.addUpdateListener(this.f.T);
                    this.f.S.playTogether(ofFloat2);
                }
                if (top < f5) {
                    k8d k8dVar7 = this.f;
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(k8dVar7.d.y, f5 - k8dVar7.b.getTop());
                    ofFloat3.addUpdateListener(this.f.U);
                    this.f.S.playTogether(ofFloat3);
                } else if (measuredHeight > i2 - f6) {
                    k8d k8dVar8 = this.f;
                    ValueAnimator ofFloat4 = ValueAnimator.ofFloat(k8dVar8.d.y, (i2 - k8dVar8.b.getMeasuredHeight()) - f6);
                    ofFloat4.addUpdateListener(this.f.U);
                    this.f.S.playTogether(ofFloat4);
                }
                this.f.S.setDuration(150L).setInterpolator(m93.f);
                this.f.S.start();
            }
            this.f.O = false;
            k8d.X.getClass();
            return true;
        }
        k8d k8dVar9 = this.f;
        k8dVar9.M = rawX;
        k8dVar9.N = rawY;
        k8dVar9.P = System.currentTimeMillis();
        AnimatorSet animatorSet2 = this.f.S;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        return true;
    }
}
