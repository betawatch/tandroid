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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class auf extends FrameLayout {
    public static final /* synthetic */ int h = 0;
    public final float a;
    public float b;
    public float c;
    public float d;
    public float e;
    public final /* synthetic */ buf f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public auf(buf bufVar, Context context) {
        super(context);
        this.f = bufVar;
        this.a = ViewConfiguration.get(context).getScaledTouchSlop();
        setOutlineProvider(new jk((byte) 25));
        setClipToOutline(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        buf bufVar = this.f;
        fvf fvfVar = bufVar.r;
        fvf fvfVar2 = bufVar.s;
        fvfVar.setPivotX(fvfVar2.getMeasuredWidth());
        fvfVar.setPivotY(fvfVar2.getMeasuredHeight());
        fvfVar.setTranslationX((1.0f / getScaleX()) * (-pm.M(4.0f)) * bufVar.w);
        fvfVar.setTranslationY((1.0f / getScaleY()) * (-pm.M(4.0f)) * bufVar.w);
        fvfVar.setRoundCorners((1.0f / getScaleY()) * pm.M(8.0f) * bufVar.w);
        fvfVar.setScaleX(((1.0f - bufVar.w) * 0.6f) + 0.4f);
        fvfVar.setScaleY(((1.0f - bufVar.w) * 0.6f) + 0.4f);
        fvfVar.setAlpha(Math.min(1.0f, 1.0f - bufVar.w));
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
        buf bufVar = this.f;
        if (buf.W || buf.X == null) {
            return false;
        }
        pm.r(bufVar.R);
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        ViewParent parent = getParent();
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    buf bufVar2 = this.f;
                    float f = rawX - bufVar2.M;
                    float f2 = rawY - bufVar2.N;
                    if (!bufVar2.O) {
                        float f3 = (f2 * f2) + (f * f);
                        float f4 = this.a;
                        if (f3 > f4 * f4) {
                            if (parent != null) {
                                parent.requestDisallowInterceptTouchEvent(true);
                            }
                            bufVar2 = this.f;
                            bufVar2.O = true;
                            bufVar2.M = rawX;
                            bufVar2.N = rawY;
                            f = 0.0f;
                            f2 = 0.0f;
                        }
                    }
                    if (bufVar2.O) {
                        WindowManager.LayoutParams layoutParams = bufVar2.d;
                        layoutParams.x = (int) (layoutParams.x + f);
                        layoutParams.y = (int) (layoutParams.y + f2);
                        bufVar2.M = rawX;
                        bufVar2.N = rawY;
                        pm.S3(bufVar2.c, bufVar2.a, layoutParams);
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
                        ktf.n((Activity) context, this.f.Q);
                    }
                }
                this.f.O = false;
                return false;
            }
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(false);
                Point point = pm.q;
                int i = point.x;
                int i2 = point.y + buf.Z;
                float f5 = this.d;
                float f6 = this.e;
                buf bufVar3 = this.f;
                float left = bufVar3.b.getLeft() + bufVar3.d.x;
                float measuredWidth = this.f.b.getMeasuredWidth() + left;
                buf bufVar4 = this.f;
                float top = bufVar4.b.getTop() + bufVar4.d.y;
                float measuredHeight = this.f.b.getMeasuredHeight() + top;
                this.f.S = new AnimatorSet();
                float f7 = this.b;
                if (left < f7) {
                    buf bufVar5 = this.f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(bufVar5.d.x, f7 - bufVar5.b.getLeft());
                    ofFloat.addUpdateListener(this.f.T);
                    this.f.S.playTogether(ofFloat);
                } else if (measuredWidth > i - this.c) {
                    buf bufVar6 = this.f;
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(bufVar6.d.x, (i - bufVar6.b.getRight()) - this.c);
                    ofFloat2.addUpdateListener(this.f.T);
                    this.f.S.playTogether(ofFloat2);
                }
                if (top < f5) {
                    buf bufVar7 = this.f;
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(bufVar7.d.y, f5 - bufVar7.b.getTop());
                    ofFloat3.addUpdateListener(this.f.U);
                    this.f.S.playTogether(ofFloat3);
                } else if (measuredHeight > i2 - f6) {
                    buf bufVar8 = this.f;
                    ValueAnimator ofFloat4 = ValueAnimator.ofFloat(bufVar8.d.y, (i2 - bufVar8.b.getMeasuredHeight()) - f6);
                    ofFloat4.addUpdateListener(this.f.U);
                    this.f.S.playTogether(ofFloat4);
                }
                this.f.S.setDuration(150L).setInterpolator(q33.f);
                this.f.S.start();
            }
            this.f.O = false;
            buf.X.getClass();
            return true;
        }
        buf bufVar9 = this.f;
        bufVar9.M = rawX;
        bufVar9.N = rawY;
        bufVar9.P = System.currentTimeMillis();
        AnimatorSet animatorSet2 = this.f.S;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        return true;
    }
}
