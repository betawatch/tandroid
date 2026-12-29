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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class tx1 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tx1(ChatActivityEnterView chatActivityEnterView, Context context, byte b) {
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
        in0 in0Var;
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
                        float min = Math.min(height - nm.M(44.0f), chatActivityEnterView.k1(this));
                        float width = getWidth() - nm.M(2.5f);
                        dy1 dy1Var = chatActivityEnterView.N0;
                        int i3 = 0;
                        if (dy1Var == null || dy1Var.getVisibility() != 0) {
                            f = 44.0f;
                        } else {
                            f = 44.0f;
                            RectF rectF2 = nm.P;
                            dy1Var.d(rectF2);
                            dy1Var.getLocationInWindow(iArr2);
                            getLocationInWindow(iArr);
                            float f6 = (iArr2[0] - iArr[0]) + rectF2.left;
                            if (f6 > nm.M(120.0f)) {
                                width = f6 - nm.M(6.0f);
                            }
                        }
                        float f7 = 22.0f;
                        if (chatActivityEnterView.O1 == null && chatActivityEnterView.N1 != null) {
                            ub2 I0 = chatActivityEnterView.I0();
                            an0 an0Var = (I0 == null || (in0Var = I0.r) == null) ? null : in0Var.w;
                            if (an0Var != null) {
                                in0 c = chatActivityEnterView.N1.c(this, an0Var, false);
                                chatActivityEnterView.O1 = c;
                                c.s(nm.M(22.0f));
                                in0 c2 = chatActivityEnterView.N1.c(this, an0Var, false);
                                chatActivityEnterView.P1 = c2;
                                c2.s(nm.M(22.0f));
                            }
                        }
                        while (i3 < 2) {
                            float f8 = i3 == 0 ? i : i2;
                            if (f8 <= f4) {
                                f2 = f7;
                            } else {
                                if (i3 == 0) {
                                    rectF = nm.P;
                                    f2 = f7;
                                    rectF.set(f4, height - nm.M(f), nm.M(f), height);
                                } else {
                                    f2 = f7;
                                    rectF = nm.P;
                                    rectF.set(nm.M(48.0f), min, width, height);
                                }
                                float V1 = nm.V1(0.92f, f5, f8);
                                canvas.save();
                                canvas.scale(V1, V1, rectF.centerX(), height - (nm.M(f) / 2.0f));
                                in0 in0Var2 = i3 == 0 ? chatActivityEnterView.O1 : chatActivityEnterView.P1;
                                if (in0Var2 != null) {
                                    in0Var2.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                                    in0Var2.setAlpha((int) (f8 * 255.0f));
                                    in0Var2.draw(canvas);
                                } else {
                                    paint.setColor(yle.q1(f8, chatActivityEnterView.M0(yle.De)));
                                    canvas.drawRoundRect(rectF, nm.M(f2), nm.M(f2), paint);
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
                dw1 dw1Var = chatActivityEnterView.o0;
                return (dw1Var == null || dw1Var.getVisibility() != 0) ? super.dispatchTouchEvent(motionEvent) : chatActivityEnterView.o0.dispatchTouchEvent(motionEvent);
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
                    return chatActivityEnterView.z0(canvas, new mbf() { // from class: ux1
                        @Override // mbf
                        public final Object run() {
                            return tx1.this.a(canvas, view, j);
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
                if (chatActivityEnterView.W0()) {
                    mme mmeVar = chatActivityEnterView.h2;
                    int width = chatActivityEnterView.q2.getWidth();
                    wx1 wx1Var = chatActivityEnterView.j2;
                    if (chatActivityEnterView.e1(wx1Var)) {
                        width = Math.min(width, wx1Var.getLeft());
                    }
                    if (chatActivityEnterView.e1(chatActivityEnterView.B2)) {
                        width = Math.min(width, chatActivityEnterView.B2.getLeft());
                    }
                    if (chatActivityEnterView.e1(mmeVar)) {
                        for (int i5 = 0; i5 < mmeVar.getChildCount(); i5++) {
                            View childAt = mmeVar.getChildAt(i5);
                            if (chatActivityEnterView.e1(childAt) && childAt.getWidth() > 0) {
                                width = Math.min(width, childAt.getLeft() + mmeVar.getLeft());
                            }
                        }
                    }
                    uc ucVar = chatActivityEnterView.j7;
                    ucVar.setChipMaxWidth((width - ucVar.getLeft()) - nm.M(4.0f));
                }
                if (!hashMap.isEmpty()) {
                    for (int i6 = 0; i6 < getChildCount(); i6++) {
                        View childAt2 = getChildAt(i6);
                        Float f2 = (Float) hashMap.get(childAt2);
                        if (f2 != null) {
                            childAt2.setTranslationX(f2.floatValue() - childAt2.getLeft());
                            childAt2.animate().translationX(0.0f).setDuration(150L).setInterpolator(i63.f).start();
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
        i63 i63Var;
        switch (this.a) {
            case 1:
                super.onMeasure(i, i2);
                int max = Math.max(nm.M(44.0f), getMeasuredHeight());
                ChatActivityEnterView chatActivityEnterView = this.b;
                mc4 mc4Var = chatActivityEnterView.f9;
                float f = mc4Var.f;
                if (f > 0.0f) {
                    if (mc4Var.h) {
                        f = mc4Var.g;
                    }
                    float f2 = max;
                    if (f != f2) {
                        mc4Var.d = chatActivityEnterView.J0();
                        mc4Var.e = (byte) 0;
                        i63 i63Var2 = rc2.V;
                        if (chatActivityEnterView.I1 > 0 && SystemClock.uptimeMillis() < chatActivityEnterView.I1 && (i63Var = chatActivityEnterView.J1) != null) {
                            i63Var2 = i63Var;
                        }
                        mc4Var.c = i63Var2;
                    }
                    mc4Var.a(f2);
                } else {
                    mc4Var.c(max);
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
                setPivotX(i - nm.M(22.0f));
                setPivotY(i2 - nm.M(22.0f));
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
                this.b.O2(true);
                break;
            default:
                super.setVisibility(i);
                break;
        }
    }
}
