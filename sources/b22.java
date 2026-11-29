// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.MotionEvent;
import android.view.RoundedCorner;
import android.view.View;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class b22 extends rpa {
    public int m0;
    public final RectF n0;
    public boolean o0;
    public float p0;
    public final a22 q0;
    public final /* synthetic */ o22 r0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b22(o22 o22Var, Context context) {
        super(context, null);
        this.r0 = o22Var;
        this.n0 = new RectF();
        this.q0 = new a22(this, this);
    }

    @Override // rpa, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        int L;
        int L2;
        float f2;
        float f3;
        float f4;
        int v0;
        float alpha;
        float f5;
        g22 g22Var;
        canvas.save();
        o22 o22Var = this.r0;
        g22 g22Var2 = o22Var.v2;
        f72 f72Var = o22Var.k2;
        if ((g22Var2 == f72Var || (g22Var = o22Var.w2) == f72Var || (g22Var2 == o22Var.d2 && g22Var == null)) && g22Var2 != null) {
            canvas.save();
            float f6 = o22Var.i4;
            boolean z = o22Var.a2;
            m12 m12Var = o22Var.L2;
            l12 l12Var = o22Var.f3;
            canvas.translate(0.0f, f6);
            int alpha2 = (int) (g22Var2.getAlpha() * 255.0f);
            int j = g22Var2.j();
            int L3 = hm.L(13.0f) + ((int) ((l12Var != null ? l12Var.getAlpha() : 0.0f) * hm.L(26.0f))) + ((int) (m12Var != null ? m12Var.getAlpha() * m12Var.getMeasuredHeight() : 0.0f));
            int Y0 = (o22Var.Y0(0) - o22Var.t0) - L3;
            if (o22Var.B0 == 1 || o22Var.q3 != null) {
                Y0 = (int) (g22Var2.getTranslationY() + Y0);
            }
            int L4 = hm.L(20.0f) + Y0;
            getMeasuredHeight();
            int i = o22Var.t0;
            if (j != 0) {
                i = a.getCurrentActionBarHeight();
            }
            if (j != 2) {
                float f7 = L3;
                f = 1.0f;
                if (g22Var2 == o22Var.i2) {
                    L = hm.L(11.0f);
                } else {
                    if (g22Var2 == o22Var.g2) {
                        L2 = hm.L(3.0f);
                    } else if (g22Var2 == o22Var.h2) {
                        L2 = hm.L(3.0f);
                    } else {
                        L = hm.L(4.0f);
                    }
                    f2 = f7 - L2;
                    float alpha3 = o22Var.U2.getAlpha();
                    int i2 = (int) (((i - f2) + hm.m) * alpha3);
                    Y0 -= i2;
                    L4 -= i2;
                    f3 = 1.0f - alpha3;
                }
                f2 = f7 + L;
                float alpha32 = o22Var.U2.getAlpha();
                int i22 = (int) (((i - f2) + hm.m) * alpha32);
                Y0 -= i22;
                L4 -= i22;
                f3 = 1.0f - alpha32;
            } else if (Y0 < i) {
                f3 = bq1.x(i - Y0, o22Var.t0, 1.0f, 0.0f);
                f = 1.0f;
            } else {
                f3 = 1.0f;
                f = 1.0f;
            }
            if (!z) {
                int i3 = hm.m;
                Y0 += i3;
                L4 += i3;
            }
            int customBackground = o22Var.v2.h() ? o22Var.v2.getCustomBackground() : o22Var.Z0(true);
            o22Var.s0.setAlpha(alpha2);
            o22Var.s0.setBounds(0, Y0, getMeasuredWidth(), hm.L(45.0f) + getMeasuredHeight() + o22Var.t0);
            o22Var.s0.draw(canvas);
            RectF rectF = this.n0;
            if (j == 2) {
                brb.s0.setColor(customBackground);
                brb.s0.setAlpha(alpha2);
                f4 = 24.0f;
                rectF.set(o22Var.u0, o22Var.t0 + Y0, getMeasuredWidth() - o22Var.u0, hm.L(24.0f) + o22Var.t0 + Y0);
            } else {
                f4 = 24.0f;
            }
            if ((f3 != f && j != 2) || o22Var.v2.g()) {
                Paint paint = brb.s0;
                if (o22Var.v2.g()) {
                    customBackground = o22Var.v2.getCustomActionBarBackground();
                }
                paint.setColor(customBackground);
                brb.s0.setAlpha(alpha2);
                rectF.set(o22Var.u0, o22Var.t0 + Y0, getMeasuredWidth() - o22Var.u0, hm.L(f4) + o22Var.t0 + Y0);
            }
            if (o22Var.v2.g()) {
                brb.s0.setColor(o22Var.v2.getCustomActionBarBackground());
                brb.s0.setAlpha(alpha2);
                int Y02 = o22Var.Y0(0);
                if (!z) {
                    Y02 += hm.m;
                }
                rectF.set(o22Var.u0, (hm.L(12.0f) + o22Var.t0 + Y0) * f3, getMeasuredWidth() - o22Var.u0, hm.L(12.0f) + Y02);
                canvas.save();
                canvas.drawRect(rectF, brb.s0);
                canvas.restore();
            }
            if ((l12Var == null || l12Var.getAlpha() != f) && f3 != 0.0f) {
                int L5 = hm.L(36.0f);
                rectF.set((getMeasuredWidth() - L5) / 2, L4, (getMeasuredWidth() + L5) / 2, hm.L(4.0f) + L4);
                if (j == 2) {
                    v0 = TLObject.FLAG_29;
                    f5 = f3;
                } else if (o22Var.v2.g()) {
                    int customActionBarBackground = o22Var.v2.getCustomActionBarBackground();
                    v0 = co2.f(0.5f, customActionBarBackground, co2.h(customActionBarBackground) < 0.5d ? -1 : -16777216);
                    if (l12Var != null) {
                        alpha = l12Var.getAlpha();
                        f5 = f - alpha;
                    }
                    f5 = f;
                } else {
                    v0 = brb.v0(brb.zj, o22Var.J0);
                    if (l12Var != null) {
                        alpha = l12Var.getAlpha();
                        f5 = f - alpha;
                    }
                    f5 = f;
                }
                int alpha4 = Color.alpha(v0);
                brb.s0.setColor(v0);
                brb.s0.setAlpha((int) (g22Var2.getAlpha() * alpha4 * f5 * f3));
                canvas.drawRoundRect(rectF, hm.L(2.0f), hm.L(2.0f), brb.s0);
            }
            canvas.restore();
        }
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        float f;
        int L;
        int L2;
        float f2;
        float f3;
        int L3;
        int L4;
        float f4;
        float f5;
        float f6;
        boolean drawChild;
        int v0;
        float alpha;
        g22 g22Var;
        o22 o22Var = this.r0;
        boolean z = o22Var.a2;
        m12 m12Var = o22Var.L2;
        jm0 jm0Var = o22Var.x2;
        l12 l12Var = o22Var.f3;
        x20 x20Var = o22Var.U2;
        if (!(view instanceof g22) || view.getAlpha() <= 0.0f) {
            if (view != x20Var) {
                if (!(view instanceof t34) || jm0Var == null) {
                    return super.drawChild(canvas, view, j);
                }
                canvas.save();
                jm0Var.setBounds(0, view.getTop(), getMeasuredWidth(), getMeasuredHeight());
                canvas.clipPath(jm0Var.m());
                jm0Var.draw(canvas);
                boolean drawChild2 = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild2;
            }
            float alpha2 = x20Var.getAlpha();
            if (alpha2 <= 0.0f) {
                return false;
            }
            if (alpha2 >= 1.0f) {
                return super.drawChild(canvas, view, j);
            }
            canvas.save();
            float x = x20Var.getX();
            g22 g22Var2 = o22Var.v2;
            if (g22Var2 != null) {
                int j2 = g22Var2.j();
                int L5 = hm.L(13.0f) + ((int) ((l12Var != null ? l12Var.getAlpha() : 0.0f) * hm.L(26.0f))) + ((int) (m12Var != null ? m12Var.getAlpha() * m12Var.getMeasuredHeight() : 0.0f));
                int Y0 = (o22Var.Y0(0) - o22Var.t0) - L5;
                if (o22Var.B0 == 1 || o22Var.q3 != null) {
                    Y0 = (int) (g22Var2.getTranslationY() + Y0);
                }
                int L6 = hm.L(20.0f) + Y0;
                int currentActionBarHeight = j2 != 0 ? a.getCurrentActionBarHeight() : o22Var.t0;
                if (j2 != 2 && Y0 + o22Var.t0 < currentActionBarHeight) {
                    float f7 = L5;
                    if (g22Var2 == o22Var.i2) {
                        L = hm.L(11.0f);
                    } else {
                        if (g22Var2 == o22Var.g2) {
                            L2 = hm.L(3.0f);
                        } else if (g22Var2 == o22Var.h2) {
                            L2 = hm.L(3.0f);
                        } else {
                            L = hm.L(4.0f);
                        }
                        f2 = f7 - L2;
                        L6 -= (int) (x20Var.getAlpha() * ((currentActionBarHeight - f2) + hm.m));
                    }
                    f2 = f7 + L;
                    L6 -= (int) (x20Var.getAlpha() * ((currentActionBarHeight - f2) + hm.m));
                }
                if (!z) {
                    L6 += hm.m;
                }
                f = L6;
            } else {
                f = 0.0f;
            }
            canvas.clipRect(x, f, x20Var.getX() + x20Var.getWidth(), x20Var.getY() + x20Var.getHeight());
            boolean drawChild3 = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild3;
        }
        canvas.save();
        canvas.translate(0.0f, o22Var.i4);
        int alpha3 = (int) (view.getAlpha() * 255.0f);
        g22 g22Var3 = (g22) view;
        int j3 = g22Var3.j();
        int L7 = hm.L(13.0f) + (l12Var != null ? hm.L(l12Var.getAlpha() * 26.0f) : 0) + ((int) (m12Var != null ? m12Var.getAlpha() * m12Var.getMeasuredHeight() : 0.0f));
        int Y02 = (o22Var.Y0(g22Var3 == o22Var.v2 ? 0 : 1) - o22Var.t0) - L7;
        if (o22Var.B0 == 1 || o22Var.q3 != null) {
            Y02 = (int) (view.getTranslationY() + Y02);
        }
        int L8 = hm.L(20.0f) + Y02;
        int L9 = hm.L(45.0f) + getMeasuredHeight();
        int i = o22Var.t0;
        int i2 = L9 + i;
        if (j3 != 0) {
            i = a.getCurrentActionBarHeight();
        }
        if (j3 != 2) {
            f3 = 0.0f;
            if (o22Var.t0 + Y02 < i) {
                float f8 = L7;
                if (g22Var3 == o22Var.i2) {
                    L3 = hm.L(11.0f);
                } else {
                    if (g22Var3 == o22Var.g2) {
                        L4 = hm.L(3.0f);
                    } else if (g22Var3 == o22Var.h2) {
                        L4 = hm.L(3.0f);
                    } else {
                        L3 = hm.L(4.0f);
                    }
                    f4 = f8 - L4;
                    float min = Math.min(1.0f, ((i - Y02) - o22Var.t0) / f4);
                    int i3 = (int) ((i - f4) * min);
                    Y02 -= i3;
                    L8 -= i3;
                    i2 += i3;
                    f5 = 1.0f - min;
                }
                f4 = f8 + L3;
                float min2 = Math.min(1.0f, ((i - Y02) - o22Var.t0) / f4);
                int i32 = (int) ((i - f4) * min2);
                Y02 -= i32;
                L8 -= i32;
                i2 += i32;
                f5 = 1.0f - min2;
            }
            f5 = 1.0f;
        } else if (Y02 < i) {
            f5 = bq1.x(i - Y02, o22Var.t0, 1.0f, 0.0f);
            f3 = 0.0f;
        } else {
            f3 = 0.0f;
            f5 = 1.0f;
        }
        if (!z) {
            int i4 = hm.m;
            Y02 += i4;
            L8 += i4;
            i2 -= i4;
        }
        int i5 = i2;
        int customBackground = o22Var.v2.h() ? o22Var.v2.getCustomBackground() : o22Var.Z0(true);
        g22 g22Var4 = o22Var.v2;
        f72 f72Var = o22Var.k2;
        boolean z2 = (g22Var4 == f72Var || (g22Var = o22Var.w2) == f72Var || (g22Var4 == o22Var.d2 && g22Var == null)) ? false : true;
        RectF rectF = this.n0;
        if (z2) {
            o22Var.s0.setAlpha(alpha3);
            f6 = 24.0f;
            o22Var.s0.setBounds(0, Y02, getMeasuredWidth(), i5);
            o22Var.s0.draw(canvas);
            if (j3 == 2) {
                brb.s0.setColor(customBackground);
                brb.s0.setAlpha(alpha3);
                rectF.set(o22Var.u0, o22Var.t0 + Y02, getMeasuredWidth() - o22Var.u0, hm.L(24.0f) + o22Var.t0 + Y02);
            }
        } else {
            f6 = 24.0f;
        }
        g22Var3.F(((o22Var.t0 + Y02) - view.getTop()) - view.getTranslationY(), f5);
        if (view == o22Var.e2 || view == o22Var.m2 || view == o22Var.f2) {
            drawChild = super.drawChild(canvas, view, j);
        } else {
            canvas.save();
            drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
        }
        if (z2) {
            if (f5 != 1.0f && j3 != 2) {
                brb.s0.setColor(customBackground);
                brb.s0.setAlpha(alpha3);
                rectF.set(o22Var.u0, o22Var.t0 + Y02, getMeasuredWidth() - o22Var.u0, hm.L(f6) + o22Var.t0 + Y02);
            }
            if ((l12Var == null || l12Var.getAlpha() != 1.0f) && f5 != f3) {
                int L10 = hm.L(36.0f);
                rectF.set((getMeasuredWidth() - L10) / 2, L8, (getMeasuredWidth() + L10) / 2, hm.L(4.0f) + L8);
                if (j3 == 2) {
                    v0 = TLObject.FLAG_29;
                    alpha = f5;
                } else {
                    v0 = brb.v0(brb.zj, o22Var.J0);
                    alpha = l12Var == null ? 1.0f : 1.0f - l12Var.getAlpha();
                }
                int alpha4 = Color.alpha(v0);
                brb.s0.setColor(v0);
                brb.s0.setAlpha((int) (view.getAlpha() * alpha4 * alpha * f5));
                canvas.drawRoundRect(rectF, hm.L(2.0f), hm.L(2.0f), brb.s0);
            }
        }
        canvas.restore();
        return drawChild;
    }

    @Override // rpa, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a22 a22Var = this.q0;
        a22Var.b = this;
        a22Var.c();
        o22 o22Var = this.r0;
        o22Var.B2.setAdjustPanLayoutHelper(a22Var);
        o22Var.M2.setAdjustPanLayoutHelper(a22Var);
    }

    @Override // rpa, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.q0.d();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        o22 o22Var = this.r0;
        int[] iArr = o22Var.Y3;
        if (o22Var.v2.o(motionEvent)) {
            return true;
        }
        if (motionEvent.getAction() == 0) {
            if (iArr[0] != 0) {
                float y = motionEvent.getY();
                m12 m12Var = o22Var.L2;
                int i = iArr[0] - (o22Var.t0 << 1);
                int L = hm.L(13.0f);
                l12 l12Var = o22Var.f3;
                int L2 = hm.L(20.0f) + ((i - (L + (l12Var != null ? hm.L(l12Var.getAlpha() * 26.0f) : 0))) - ((int) (m12Var != null ? m12Var.getAlpha() * m12Var.getMeasuredHeight() : 0.0f)));
                if (!o22Var.a2) {
                    L2 += hm.m;
                }
                if (y < L2 && o22Var.U2.getAlpha() == 0.0f) {
                    o22Var.m0();
                    return true;
                }
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0167  */
    @Override // rpa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        j62 j62Var;
        m12 m12Var;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        q12 q12Var;
        s12 s12Var;
        d82 d82Var;
        d82 d82Var2;
        int i13;
        int max;
        int measuredHeight;
        int measuredHeight2;
        int emojiPadding;
        b22 b22Var = this;
        o22 o22Var = b22Var.r0;
        m12 m12Var2 = o22Var.L2;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = o22Var.d2;
        int i14 = i3 - i;
        if (b22Var.m0 != i14) {
            b22Var.m0 = i14;
            py1 py1Var = o22Var.b2;
            if (py1Var != null && !py1Var.u0) {
                py1Var.dismiss();
            }
        }
        int childCount = b22Var.getChildCount();
        if (Build.VERSION.SDK_INT >= 29) {
            o22Var.h4.set(i, i2, i3, i4);
            b22Var.setSystemGestureExclusionRects(o22Var.g4);
        }
        WeakHashMap weakHashMap = lkc.a;
        t5d a = ekc.a(b22Var);
        int i15 = 8;
        int i16 = a != null ? a.a.f(8).d : 0;
        int paddingBottom = b22Var.getPaddingBottom();
        if (!o22Var.d) {
            d82 d82Var3 = o22Var.g2;
            if (d82Var3 == null || o22Var.v2 != d82Var3 || d82Var3.F == null) {
                d82 d82Var4 = o22Var.h2;
                if (d82Var4 == null || o22Var.v2 != d82Var4 || d82Var4.F == null) {
                    if (i16 <= hm.L(20.0f) && !hm.E && !hm.O1()) {
                        emojiPadding = o22Var.V0().getEmojiPadding();
                        if (emojiPadding > 0) {
                            paddingBottom += emojiPadding;
                        }
                    }
                    emojiPadding = 0;
                    if (emojiPadding > 0) {
                    }
                } else {
                    if (i16 <= hm.L(20.0f) && !hm.E && !hm.O1()) {
                        emojiPadding = o22Var.h2.getEmojiPadding();
                        if (emojiPadding > 0) {
                        }
                    }
                    emojiPadding = 0;
                    if (emojiPadding > 0) {
                    }
                }
            } else {
                if (i16 <= hm.L(20.0f) && !hm.E && !hm.O1()) {
                    emojiPadding = o22Var.g2.getEmojiPadding();
                    if (emojiPadding > 0) {
                    }
                }
                emojiPadding = 0;
                if (emojiPadding > 0) {
                }
            }
        }
        b22Var.setBottomClip(paddingBottom);
        int i17 = 0;
        while (i17 < childCount) {
            View childAt = b22Var.getChildAt(i17);
            if (childAt.getVisibility() == i15) {
                m12Var = m12Var2;
                i5 = childCount;
                i6 = i14;
            } else {
                int i18 = hm.m;
                int max2 = i16 == 0 ? Math.max(hm.n, paddingBottom) : 0;
                if (childAt instanceof g22) {
                    g22 g22Var = (g22) childAt;
                    if (g22Var.h) {
                        i18 = 0;
                    }
                    if (g22Var.f) {
                        max2 = 0;
                    }
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight3 = childAt.getMeasuredHeight();
                m12Var = m12Var2;
                int i19 = layoutParams.gravity;
                i5 = childCount;
                if (i19 == -1) {
                    i19 = 51;
                }
                int i20 = i19 & op7.w1;
                int i21 = i19 & 7;
                i6 = i14;
                if (i21 == 1) {
                    i7 = ((i6 - measuredWidth) / 2) + layoutParams.leftMargin;
                    i8 = layoutParams.rightMargin;
                } else if (i21 != 5) {
                    i9 = getPaddingLeft() + layoutParams.leftMargin;
                    if (i20 == 16) {
                        if (i20 == 48) {
                            i12 = layoutParams.topMargin + i18;
                        } else if (i20 != 80) {
                            i12 = layoutParams.topMargin;
                        } else {
                            i10 = te4.f(i4, max2, i2, measuredHeight3);
                            i11 = layoutParams.bottomMargin;
                        }
                        if (childAt != o22Var.U2 || childAt == o22Var.s3) {
                            i12 = 0;
                        }
                        q12Var = o22Var.B2;
                        if ((q12Var == null && q12Var.l(childAt)) || (((s12Var = o22Var.M2) != null && s12Var.l(childAt)) || (((d82Var = o22Var.g2) != null && childAt == d82Var.F) || ((d82Var2 = o22Var.h2) != null && childAt == d82Var2.F)))) {
                            if (hm.O1()) {
                                measuredHeight = getMeasuredHeight();
                                measuredHeight2 = childAt.getMeasuredHeight();
                            } else {
                                measuredHeight = getMeasuredHeight() + i16;
                                measuredHeight2 = childAt.getMeasuredHeight();
                            }
                            i12 = measuredHeight - measuredHeight2;
                        } else if (childAt == o22Var.B4) {
                            if (o22Var.W1) {
                                i13 = hm.m;
                                max = a.getCurrentActionBarHeight();
                                i12 = i13 + max;
                            }
                        } else if (childAt == o22Var.t3) {
                            i13 = i12 + hm.n;
                            max = Math.max(i16, o22Var.X0());
                            i12 = i13 + max;
                        }
                        childAt.layout(i9, i12, measuredWidth + i9, measuredHeight3 + i12);
                    } else {
                        i10 = ((((i4 - max2) - i2) - measuredHeight3) / 2) + layoutParams.topMargin;
                        i11 = layoutParams.bottomMargin;
                    }
                    i12 = i10 - i11;
                    if (childAt != o22Var.U2) {
                    }
                    i12 = 0;
                    q12Var = o22Var.B2;
                    if (q12Var == null) {
                    }
                    if (childAt == o22Var.B4) {
                    }
                } else {
                    i7 = ((i6 - measuredWidth) - layoutParams.rightMargin) - getPaddingRight();
                    i8 = o22Var.u0;
                }
                i9 = i7 - i8;
                if (i20 == 16) {
                }
                i12 = i10 - i11;
                if (childAt != o22Var.U2) {
                }
                i12 = 0;
                q12Var = o22Var.B2;
                if (q12Var == null) {
                }
                if (childAt == o22Var.B4) {
                }
            }
            i17++;
            b22Var = this;
            m12Var2 = m12Var;
            childCount = i5;
            i14 = i6;
            i15 = 8;
        }
        m12 m12Var3 = m12Var2;
        R();
        o22Var.I1(o22Var.v2, 0);
        o22Var.I1(o22Var.w2, 0);
        if (o22Var.W1) {
            o22Var.F1();
        }
        if (chatAttachAlertPhotoLayout == null || (j62Var = chatAttachAlertPhotoLayout.F) == null || j62Var.getFastScroll() == null) {
            return;
        }
        chatAttachAlertPhotoLayout.F.getFastScroll().i0 = a.getCurrentActionBarHeight() + chatAttachAlertPhotoLayout.w1 + (o22Var.W1 ? (int) (m12Var3.getAlpha() * m12Var3.getMeasuredHeight()) : 0);
        chatAttachAlertPhotoLayout.F.getFastScroll().invalidate();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        d82 d82Var;
        d82 d82Var2;
        int X0;
        b22 b22Var = this;
        o22 o22Var = b22Var.r0;
        r7 r7Var = o22Var.X2;
        boolean z = o22Var.a2;
        int size = b22Var.getLayoutParams().height > 0 ? b22Var.getLayoutParams().height : View.MeasureSpec.getSize(i2);
        if (!z) {
            b22Var.o0 = true;
            int i4 = o22Var.u0;
            b22Var.setPadding(i4, 0, i4, 0);
            b22Var.o0 = false;
        }
        int size2 = View.MeasureSpec.getSize(i) - (o22Var.u0 << 1);
        if (hm.O1()) {
            r7Var.setAdditionalYOffset(-hm.L(3.0f));
        } else {
            Point point = hm.q;
            if (point.x > point.y) {
                r7Var.setAdditionalYOffset(0);
            } else {
                r7Var.setAdditionalYOffset(-hm.L(3.0f));
            }
        }
        ((FrameLayout.LayoutParams) o22Var.c3.getLayoutParams()).height = a.getCurrentActionBarHeight();
        b22Var.o0 = true;
        int min = (int) (size2 / Math.min(4.5f, o22Var.x3.b()));
        if (o22Var.V3 != min) {
            o22Var.V3 = min;
            hm.c3(new zo1(b22Var, (byte) 21));
        }
        b22Var.o0 = false;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
        int size3 = View.MeasureSpec.getSize(i);
        int size4 = View.MeasureSpec.getSize(makeMeasureSpec);
        b22Var.setMeasuredDimension(size3, size4);
        int i5 = o22Var.u0;
        s12 s12Var = o22Var.M2;
        q12 q12Var = o22Var.B2;
        int i6 = size3 - (i5 << 1);
        if (!q12Var.O && hm.L(20.0f) >= 0 && !q12Var.e && !q12Var.P) {
            b22Var.o0 = true;
            q12Var.j();
            b22Var.o0 = false;
        }
        if (!s12Var.O && hm.L(20.0f) >= 0 && !s12Var.e && !s12Var.P) {
            b22Var.o0 = true;
            s12Var.j();
            b22Var.o0 = false;
        }
        if (o22Var.g2 != null && hm.L(20.0f) >= 0) {
            d82 d82Var3 = o22Var.g2;
            if (!d82Var3.H && !d82Var3.b1 && !d82Var3.g1 && !d82Var3.i1) {
                b22Var.o0 = true;
                d82Var3.a0();
                b22Var.o0 = false;
            }
        }
        if (o22Var.h2 != null && hm.L(20.0f) >= 0) {
            d82 d82Var4 = o22Var.h2;
            if (!d82Var4.H && !d82Var4.b1 && !d82Var4.g1 && !d82Var4.i1) {
                b22Var.o0 = true;
                d82Var4.a0();
                b22Var.o0 = false;
            }
        }
        if (hm.L(20.0f) >= 0) {
            if (o22Var.d) {
                g22 g22Var = o22Var.v2;
                d82 d82Var5 = o22Var.g2;
                if (g22Var == d82Var5 && d82Var5.F != null && d82Var5.i1) {
                    X0 = hm.L(120.0f);
                } else {
                    d82 d82Var6 = o22Var.h2;
                    X0 = (g22Var == d82Var6 && d82Var6.F != null && d82Var6.i1) ? hm.L(120.0f) : 0;
                }
            } else {
                X0 = o22Var.X0();
            }
            WeakHashMap weakHashMap = lkc.a;
            t5d a = ekc.a(b22Var);
            int i7 = a != null ? a.a.f(8).d : 0;
            t5d a2 = ekc.a(b22Var);
            if (a2 != null) {
                int i8 = a2.a.f(527).d;
            }
            int max = Math.max(i7 > 0 ? 0 : hm.n, X0);
            b22Var.o0 = true;
            g22 g22Var2 = o22Var.v2;
            if (g22Var2.f) {
                g22Var2.e = hm.L(62.0f) + max;
                o22Var.v2.C(i6, size4);
            } else {
                g22Var2.e = hm.n;
                g22Var2.C(i6, size4 - X0);
            }
            g22 g22Var3 = o22Var.w2;
            if (g22Var3 != null) {
                if (g22Var3.f) {
                    g22Var3.e = hm.L(62.0f) + max;
                    o22Var.w2.C(i6, size4);
                } else {
                    g22Var3.e = hm.n;
                    g22Var3.C(i6, size4 - X0);
                }
            }
            b22Var.o0 = false;
        }
        int childCount = b22Var.getChildCount();
        int i9 = 0;
        while (i9 < childCount) {
            int i10 = i9;
            View childAt = b22Var.getChildAt(i10);
            if (childAt == null || childAt.getVisibility() == 8) {
                i3 = i10;
            } else if (childAt == o22Var.s3) {
                i3 = i10;
                b22Var.measureChildWithMargins(childAt, i, 0, makeMeasureSpec, 0);
            } else {
                i3 = i10;
                int i11 = hm.m;
                int i12 = hm.n;
                if (childAt instanceof g22) {
                    g22 g22Var4 = (g22) childAt;
                    if (g22Var4.h) {
                        i11 = 0;
                    }
                    if (g22Var4.f) {
                        i12 = 0;
                    }
                }
                if (!q12Var.l(childAt) && !s12Var.l(childAt) && (((d82Var = o22Var.g2) == null || childAt != d82Var.F) && ((d82Var2 = o22Var.h2) == null || childAt != d82Var2.F))) {
                    measureChildWithMargins(childAt, i, 0, makeMeasureSpec, i11 + i12);
                } else if (z) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i6, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + size4, TLObject.FLAG_30));
                } else if (!hm.E && !hm.O1()) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i6, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                } else if (hm.O1()) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i6, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(hm.L(hm.O1() ? 200.0f : 320.0f), getPaddingTop() + (size4 - hm.m)), TLObject.FLAG_30));
                } else {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i6, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (size4 - hm.m), TLObject.FLAG_30));
                }
            }
            i9 = i3 + 1;
            b22Var = this;
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        int i5;
        WindowInsets rootWindowInsets;
        super.onSizeChanged(i, i2, i3, i4);
        int i6 = 0;
        if (Build.VERSION.SDK_INT < 31 || (rootWindowInsets = getRootWindowInsets()) == null) {
            i5 = 0;
        } else {
            RoundedCorner roundedCorner = rootWindowInsets.getRoundedCorner(3);
            RoundedCorner roundedCorner2 = rootWindowInsets.getRoundedCorner(2);
            i5 = roundedCorner == null ? 0 : roundedCorner.getRadius();
            if (roundedCorner2 != null) {
                i6 = roundedCorner2.getRadius();
            }
        }
        jm0 jm0Var = this.r0.x2;
        if (jm0Var != null) {
            jm0Var.u(hm.L(29.0f), hm.L(29.0f), i6, i5, true);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        o22 o22Var = this.r0;
        if (o22Var.v2.o(motionEvent)) {
            return true;
        }
        return !o22Var.J && super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.o0) {
            return;
        }
        super.requestLayout();
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        o22 o22Var = this.r0;
        l12 l12Var = o22Var.u3;
        float f2 = f + o22Var.i4;
        byte b = o22Var.B0;
        if (b == 0) {
            this.p0 = f2;
        }
        if (b == 1) {
            g22 g22Var = o22Var.v2;
            if (f2 < 0.0f) {
                g22Var.setTranslationY(f2);
                if (o22Var.N2 != 0 || o22Var.Q2) {
                    o22Var.f3.setTranslationY((o22Var.m3 + f2) - o22Var.i4);
                }
                l12Var.setTranslationY(0.0f);
                f2 = 0.0f;
            } else {
                g22Var.setTranslationY(0.0f);
                l12Var.setTranslationY(((f2 / this.p0) * l12Var.getMeasuredHeight()) + (-f2));
            }
            o22Var.b.invalidate();
        }
        super.setTranslationY((f2 - o22Var.i4) + o22Var.s2);
        if (o22Var.B0 != 1) {
            o22Var.v2.m(o22Var.i4);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
    }

    @Override // rpa
    public final void H(Canvas canvas, float f, Rect rect, Paint paint, boolean z) {
    }
}
