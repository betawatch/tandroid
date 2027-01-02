// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class fw1 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fw1(ChatActivityEnterView chatActivityEnterView, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = chatActivityEnterView;
    }

    public final /* synthetic */ Boolean a(Canvas canvas, View view, long j) {
        return Boolean.valueOf(super.drawChild(canvas, view, j));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        RectF rectF;
        zm0 zm0Var;
        switch (this.a) {
            case 3:
                ChatActivityEnterView chatActivityEnterView = this.b;
                if (chatActivityEnterView.M1) {
                    float f3 = chatActivityEnterView.R1;
                    float f4 = 0.0f;
                    if (f3 > 0.0f) {
                        Paint paint = chatActivityEnterView.Q1;
                        int[] iArr = chatActivityEnterView.U1;
                        int[] iArr2 = chatActivityEnterView.T1;
                        float f5 = 1.0f;
                        float i = Utilities.i(f3 * 1.25f, 1.0f, 0.0f);
                        float i2 = Utilities.i((f3 - 0.18f) * 1.25f, 1.0f, 0.0f);
                        float height = getHeight();
                        float min = Math.min(height - pm.M(44.0f), chatActivityEnterView.l1(this));
                        float width = getWidth() - pm.M(2.5f);
                        qw1 qw1Var = chatActivityEnterView.N0;
                        int i3 = 0;
                        if (qw1Var == null || qw1Var.getVisibility() != 0) {
                            f = 44.0f;
                        } else {
                            f = 44.0f;
                            RectF rectF2 = pm.P;
                            qw1Var.c(rectF2);
                            qw1Var.getLocationInWindow(iArr2);
                            getLocationInWindow(iArr);
                            float f6 = (iArr2[0] - iArr[0]) + rectF2.left;
                            if (f6 > pm.M(120.0f)) {
                                width = f6 - pm.M(6.0f);
                            }
                        }
                        float f7 = 22.0f;
                        if (chatActivityEnterView.O1 == null && chatActivityEnterView.N1 != null) {
                            r92 I0 = chatActivityEnterView.I0();
                            rm0 rm0Var = (I0 == null || (zm0Var = I0.r) == null) ? null : zm0Var.w;
                            if (rm0Var != null) {
                                zm0 c = chatActivityEnterView.N1.c(this, rm0Var, false);
                                chatActivityEnterView.O1 = c;
                                c.s(pm.M(22.0f));
                                zm0 c2 = chatActivityEnterView.N1.c(this, rm0Var, false);
                                chatActivityEnterView.P1 = c2;
                                c2.s(pm.M(22.0f));
                            }
                        }
                        while (i3 < 2) {
                            float f8 = i3 == 0 ? i : i2;
                            if (f8 <= f4) {
                                f2 = f7;
                            } else {
                                if (i3 == 0) {
                                    rectF = pm.P;
                                    f2 = f7;
                                    rectF.set(f4, height - pm.M(f), pm.M(f), height);
                                } else {
                                    f2 = f7;
                                    rectF = pm.P;
                                    rectF.set(pm.M(48.0f), min, width, height);
                                }
                                float V1 = pm.V1(0.92f, f5, f8);
                                canvas.save();
                                canvas.scale(V1, V1, rectF.centerX(), height - (pm.M(f) / 2.0f));
                                zm0 zm0Var2 = i3 == 0 ? chatActivityEnterView.O1 : chatActivityEnterView.P1;
                                if (zm0Var2 != null) {
                                    zm0Var2.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                                    zm0Var2.setAlpha((int) (f8 * 255.0f));
                                    zm0Var2.draw(canvas);
                                } else {
                                    paint.setColor(eve.q1(f8, chatActivityEnterView.M0(eve.De)));
                                    canvas.drawRoundRect(rectF, pm.M(f2), pm.M(f2), paint);
                                }
                                canvas.restore();
                            }
                            i3++;
                            f7 = f2;
                            f4 = 0.0f;
                            f5 = 1.0f;
                        }
                    }
                }
                super.dispatchDraw(canvas);
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 2:
                if (motionEvent.getAction() != 10) {
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    for (int i = 0; i < getChildCount(); i++) {
                        View childAt = getChildAt(i);
                        if (childAt.getVisibility() == 0 && childAt.getAlpha() > 0.0f) {
                            float x2 = childAt.getX() + childAt.getWidth();
                            if (x >= (childAt == this.b.N0 ? x2 - r6.l() : childAt.getX()) && x < x2 && y >= childAt.getY() && y < childAt.getY() + childAt.getHeight()) {
                            }
                        }
                    }
                    return false;
                }
                return super.dispatchHoverEvent(motionEvent);
            default:
                return super.dispatchHoverEvent(motionEvent);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        byte b = this.a;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                pu1 pu1Var = chatActivityEnterView.o0;
                return (pu1Var == null || pu1Var.getVisibility() != 0) ? super.dispatchTouchEvent(motionEvent) : chatActivityEnterView.o0.dispatchTouchEvent(motionEvent);
            case 1:
            default:
                return super.dispatchTouchEvent(motionEvent);
            case 2:
                float f = ChatActivityEnterView.s9;
                if (!chatActivityEnterView.N || chatActivityEnterView.q9 == 2) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(final Canvas canvas, final View view, final long j) {
        byte b = this.a;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 1:
                if (view != null && view == chatActivityEnterView.I0) {
                    return chatActivityEnterView.z0(canvas, new pjf() { // from class: gw1
                        @Override // pjf
                        public final Object run() {
                            return fw1.this.a(canvas, view, j);
                        }
                    });
                }
                if (chatActivityEnterView.m6 && view == chatActivityEnterView.i1) {
                    return true;
                }
                return super.drawChild(canvas, view, j);
            case 2:
                if (view == chatActivityEnterView.N0 && chatActivityEnterView.l0) {
                    return true;
                }
                return super.drawChild(canvas, view, j);
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        switch (this.a) {
            case 3:
                return !this.b.M1 && super.hasOverlappingRendering();
            default:
                return super.hasOverlappingRendering();
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 1:
                super.onLayout(z, i, i2, i3, i4);
                ChatActivityEnterView chatActivityEnterView = this.b;
                HashMap hashMap = chatActivityEnterView.F0;
                float f = ChatActivityEnterView.s9;
                if (chatActivityEnterView.X0()) {
                    rve rveVar = chatActivityEnterView.h2;
                    int width = chatActivityEnterView.q2.getWidth();
                    jw1 jw1Var = chatActivityEnterView.j2;
                    if (chatActivityEnterView.f1(jw1Var)) {
                        width = Math.min(width, jw1Var.getLeft());
                    }
                    if (chatActivityEnterView.f1(chatActivityEnterView.B2)) {
                        width = Math.min(width, chatActivityEnterView.B2.getLeft());
                    }
                    if (chatActivityEnterView.f1(rveVar)) {
                        for (int i5 = 0; i5 < rveVar.getChildCount(); i5++) {
                            View childAt = rveVar.getChildAt(i5);
                            if (chatActivityEnterView.f1(childAt) && childAt.getWidth() > 0) {
                                width = Math.min(width, childAt.getLeft() + rveVar.getLeft());
                            }
                        }
                    }
                    wc wcVar = chatActivityEnterView.j7;
                    wcVar.setChipMaxWidth((width - wcVar.getLeft()) - pm.M(4.0f));
                }
                if (!hashMap.isEmpty()) {
                    for (int i6 = 0; i6 < getChildCount(); i6++) {
                        View childAt2 = getChildAt(i6);
                        Float f2 = (Float) hashMap.get(childAt2);
                        if (f2 != null) {
                            childAt2.setTranslationX(f2.floatValue() - childAt2.getLeft());
                            childAt2.animate().translationX(0.0f).setDuration(150L).setInterpolator(q33.f).start();
                        }
                    }
                    hashMap.clear();
                    break;
                }
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        q33 q33Var;
        switch (this.a) {
            case 1:
                super.onMeasure(i, i2);
                int max = Math.max(pm.M(44.0f), getMeasuredHeight());
                ChatActivityEnterView chatActivityEnterView = this.b;
                t84 t84Var = chatActivityEnterView.f9;
                float f = t84Var.f;
                if (f > 0.0f) {
                    if (t84Var.h) {
                        f = t84Var.g;
                    }
                    float f2 = max;
                    if (f != f2) {
                        t84Var.d = chatActivityEnterView.J0();
                        t84Var.e = (byte) 0;
                        q33 q33Var2 = oa2.V;
                        if (chatActivityEnterView.I1 > 0 && SystemClock.uptimeMillis() < chatActivityEnterView.I1 && (q33Var = chatActivityEnterView.J1) != null) {
                            q33Var2 = q33Var;
                        }
                        t84Var.c = q33Var2;
                    }
                    t84Var.a(f2);
                } else {
                    t84Var.c(max);
                }
                chatActivityEnterView.U();
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 2:
                super.onSizeChanged(i, i2, i3, i4);
                setPivotX(i - pm.M(22.0f));
                setPivotY(i2 - pm.M(22.0f));
                break;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                break;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 2:
                float f = ChatActivityEnterView.s9;
                ChatActivityEnterView chatActivityEnterView = this.b;
                if (!chatActivityEnterView.N || chatActivityEnterView.q9 == 2) {
                    return false;
                }
                return super.onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        switch (this.a) {
            case 3:
                super.setVisibility(i);
                this.b.Q2(true);
                break;
            default:
                super.setVisibility(i);
                break;
        }
    }
}
