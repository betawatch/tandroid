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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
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
        gm0 gm0Var;
        switch (this.a) {
            case 3:
                ChatActivityEnterView chatActivityEnterView = this.b;
                if (chatActivityEnterView.J1) {
                    float f3 = chatActivityEnterView.O1;
                    float f4 = 0.0f;
                    if (f3 > 0.0f) {
                        Paint paint = chatActivityEnterView.N1;
                        int[] iArr = chatActivityEnterView.R1;
                        int[] iArr2 = chatActivityEnterView.Q1;
                        float f5 = 1.0f;
                        float i = Utilities.i(f3 * 1.25f, 1.0f, 0.0f);
                        float i2 = Utilities.i((f3 - 0.18f) * 1.25f, 1.0f, 0.0f);
                        float height = getHeight();
                        float min = Math.min(height - ol.M(44.0f), chatActivityEnterView.e1(this));
                        float width = getWidth() - ol.M(2.5f);
                        dy1 dy1Var = chatActivityEnterView.K0;
                        int i3 = 0;
                        if (dy1Var == null || dy1Var.getVisibility() != 0) {
                            f = 44.0f;
                        } else {
                            f = 44.0f;
                            RectF rectF2 = ol.P;
                            dy1Var.e(rectF2);
                            dy1Var.getLocationInWindow(iArr2);
                            getLocationInWindow(iArr);
                            float f6 = (iArr2[0] - iArr[0]) + rectF2.left;
                            if (f6 > ol.M(120.0f)) {
                                width = f6 - ol.M(6.0f);
                            }
                        }
                        float f7 = 22.0f;
                        if (chatActivityEnterView.L1 == null && chatActivityEnterView.K1 != null) {
                            ob2 G0 = chatActivityEnterView.G0();
                            yl0 yl0Var = (G0 == null || (gm0Var = G0.r) == null) ? null : gm0Var.w;
                            if (yl0Var != null) {
                                gm0 c = chatActivityEnterView.K1.c(this, yl0Var, false);
                                chatActivityEnterView.L1 = c;
                                c.s(ol.M(22.0f));
                                gm0 c2 = chatActivityEnterView.K1.c(this, yl0Var, false);
                                chatActivityEnterView.M1 = c2;
                                c2.s(ol.M(22.0f));
                            }
                        }
                        while (i3 < 2) {
                            float f8 = i3 == 0 ? i : i2;
                            if (f8 <= f4) {
                                f2 = f7;
                            } else {
                                if (i3 == 0) {
                                    rectF = ol.P;
                                    f2 = f7;
                                    rectF.set(f4, height - ol.M(f), ol.M(f), height);
                                } else {
                                    f2 = f7;
                                    rectF = ol.P;
                                    rectF.set(ol.M(48.0f), min, width, height);
                                }
                                float S1 = ol.S1(0.92f, f5, f8);
                                canvas.save();
                                canvas.scale(S1, S1, rectF.centerX(), height - (ol.M(f) / 2.0f));
                                gm0 gm0Var2 = i3 == 0 ? chatActivityEnterView.L1 : chatActivityEnterView.M1;
                                if (gm0Var2 != null) {
                                    gm0Var2.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                                    gm0Var2.setAlpha((int) (f8 * 255.0f));
                                    gm0Var2.draw(canvas);
                                } else {
                                    paint.setColor(wtb.p1(f8, chatActivityEnterView.J0(wtb.Je)));
                                    canvas.drawRoundRect(rectF, ol.M(f2), ol.M(f2), paint);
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
                            if (x >= (childAt == this.b.K0 ? x2 - r6.l() : childAt.getX()) && x < x2 && y >= childAt.getY() && y < childAt.getY() + childAt.getHeight()) {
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
                fw1 fw1Var = chatActivityEnterView.l0;
                return (fw1Var == null || fw1Var.getVisibility() != 0) ? super.dispatchTouchEvent(motionEvent) : chatActivityEnterView.l0.dispatchTouchEvent(motionEvent);
            case 1:
            default:
                return super.dispatchTouchEvent(motionEvent);
            case 2:
                if (!chatActivityEnterView.K || chatActivityEnterView.W7 == 2) {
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
                if (view != null && view == chatActivityEnterView.F0) {
                    return chatActivityEnterView.y0(canvas, new hic() { // from class: ux1
                        @Override // hic
                        public final Object run() {
                            return tx1.this.a(canvas, view, j);
                        }
                    });
                }
                if (chatActivityEnterView.k6 && view == chatActivityEnterView.f1) {
                    return true;
                }
                return super.drawChild(canvas, view, j);
            case 2:
                if (view == chatActivityEnterView.K0 && chatActivityEnterView.i0) {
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
                return !this.b.J1 && super.hasOverlappingRendering();
            default:
                return super.hasOverlappingRendering();
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 1:
                super.onLayout(z, i, i2, i3, i4);
                HashMap hashMap = this.b.C0;
                if (!hashMap.isEmpty()) {
                    for (int i5 = 0; i5 < getChildCount(); i5++) {
                        View childAt = getChildAt(i5);
                        Float f = (Float) hashMap.get(childAt);
                        if (f != null) {
                            childAt.setTranslationX(f.floatValue() - childAt.getLeft());
                            childAt.animate().translationX(0.0f).setDuration(150L).setInterpolator(j63.f).start();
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
        j63 j63Var;
        switch (this.a) {
            case 1:
                super.onMeasure(i, i2);
                int max = Math.max(ol.M(44.0f), getMeasuredHeight());
                ChatActivityEnterView chatActivityEnterView = this.b;
                ta4 ta4Var = chatActivityEnterView.L7;
                float f = ta4Var.f;
                if (f > 0.0f) {
                    if (ta4Var.h) {
                        f = ta4Var.g;
                    }
                    float f2 = max;
                    if (f != f2) {
                        ta4Var.d = chatActivityEnterView.H0();
                        ta4Var.e = (byte) 0;
                        j63 j63Var2 = pc2.V;
                        if (chatActivityEnterView.F1 > 0 && SystemClock.uptimeMillis() < chatActivityEnterView.F1 && (j63Var = chatActivityEnterView.G1) != null) {
                            j63Var2 = j63Var;
                        }
                        ta4Var.c = j63Var2;
                    }
                    ta4Var.a(f2);
                } else {
                    ta4Var.c(max);
                }
                chatActivityEnterView.T();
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
                setPivotX(i - ol.M(22.0f));
                setPivotY(i2 - ol.M(22.0f));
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
                ChatActivityEnterView chatActivityEnterView = this.b;
                if (!chatActivityEnterView.K || chatActivityEnterView.W7 == 2) {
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
                this.b.H2(true);
                break;
            default:
                super.setVisibility(i);
                break;
        }
    }
}
