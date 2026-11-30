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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class f12 extends jpa {
    public int g0;
    public final RectF h0;
    public boolean i0;
    public float j0;
    public final e12 k0;
    public final /* synthetic */ s12 l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f12(s12 s12Var, Context context) {
        super(context, null);
        this.l0 = s12Var;
        this.h0 = new RectF();
        this.k0 = new e12(this, this);
    }

    @Override // jpa, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        int M;
        int M2;
        float f2;
        float f3;
        float f4;
        int v0;
        float alpha;
        float f5;
        k12 k12Var;
        canvas.save();
        s12 s12Var = this.l0;
        k12 k12Var2 = s12Var.v2;
        i62 i62Var = s12Var.k2;
        if ((k12Var2 == i62Var || (k12Var = s12Var.w2) == i62Var || (k12Var2 == s12Var.d2 && k12Var == null)) && k12Var2 != null) {
            canvas.save();
            float f6 = s12Var.i4;
            boolean z = s12Var.a2;
            q02 q02Var = s12Var.L2;
            p02 p02Var = s12Var.f3;
            canvas.translate(0.0f, f6);
            int alpha2 = (int) (k12Var2.getAlpha() * 255.0f);
            int j = k12Var2.j();
            int M3 = gl.M(13.0f) + ((int) ((p02Var != null ? p02Var.getAlpha() : 0.0f) * gl.M(26.0f))) + ((int) (q02Var != null ? q02Var.getAlpha() * q02Var.getMeasuredHeight() : 0.0f));
            int Y0 = (s12Var.Y0(0) - s12Var.t0) - M3;
            if (s12Var.B0 == 1 || s12Var.q3 != null) {
                Y0 = (int) (k12Var2.getTranslationY() + Y0);
            }
            int M4 = gl.M(20.0f) + Y0;
            getMeasuredHeight();
            int i = s12Var.t0;
            if (j != 0) {
                i = a.getCurrentActionBarHeight();
            }
            if (j != 2) {
                float f7 = M3;
                f = 1.0f;
                if (k12Var2 == s12Var.i2) {
                    M = gl.M(11.0f);
                } else {
                    if (k12Var2 == s12Var.g2) {
                        M2 = gl.M(3.0f);
                    } else if (k12Var2 == s12Var.h2) {
                        M2 = gl.M(3.0f);
                    } else {
                        M = gl.M(4.0f);
                    }
                    f2 = f7 - M2;
                    float alpha3 = s12Var.U2.getAlpha();
                    int i2 = (int) (((i - f2) + gl.m) * alpha3);
                    Y0 -= i2;
                    M4 -= i2;
                    f3 = 1.0f - alpha3;
                }
                f2 = f7 + M;
                float alpha32 = s12Var.U2.getAlpha();
                int i22 = (int) (((i - f2) + gl.m) * alpha32);
                Y0 -= i22;
                M4 -= i22;
                f3 = 1.0f - alpha32;
            } else if (Y0 < i) {
                f3 = dp1.x(i - Y0, s12Var.t0, 1.0f, 0.0f);
                f = 1.0f;
            } else {
                f3 = 1.0f;
                f = 1.0f;
            }
            if (!z) {
                int i3 = gl.m;
                Y0 += i3;
                M4 += i3;
            }
            int customBackground = s12Var.v2.h() ? s12Var.v2.getCustomBackground() : s12Var.Z0(true);
            s12Var.s0.setAlpha(alpha2);
            s12Var.s0.setBounds(0, Y0, getMeasuredWidth(), gl.M(45.0f) + getMeasuredHeight() + s12Var.t0);
            s12Var.s0.draw(canvas);
            RectF rectF = this.h0;
            if (j == 2) {
                pqb.s0.setColor(customBackground);
                pqb.s0.setAlpha(alpha2);
                f4 = 24.0f;
                rectF.set(s12Var.u0, s12Var.t0 + Y0, getMeasuredWidth() - s12Var.u0, gl.M(24.0f) + s12Var.t0 + Y0);
            } else {
                f4 = 24.0f;
            }
            if ((f3 != f && j != 2) || s12Var.v2.g()) {
                Paint paint = pqb.s0;
                if (s12Var.v2.g()) {
                    customBackground = s12Var.v2.getCustomActionBarBackground();
                }
                paint.setColor(customBackground);
                pqb.s0.setAlpha(alpha2);
                rectF.set(s12Var.u0, s12Var.t0 + Y0, getMeasuredWidth() - s12Var.u0, gl.M(f4) + s12Var.t0 + Y0);
            }
            if (s12Var.v2.g()) {
                pqb.s0.setColor(s12Var.v2.getCustomActionBarBackground());
                pqb.s0.setAlpha(alpha2);
                int Y02 = s12Var.Y0(0);
                if (!z) {
                    Y02 += gl.m;
                }
                rectF.set(s12Var.u0, (gl.M(12.0f) + s12Var.t0 + Y0) * f3, getMeasuredWidth() - s12Var.u0, gl.M(12.0f) + Y02);
                canvas.save();
                canvas.drawRect(rectF, pqb.s0);
                canvas.restore();
            }
            if ((p02Var == null || p02Var.getAlpha() != f) && f3 != 0.0f) {
                int M5 = gl.M(36.0f);
                rectF.set((getMeasuredWidth() - M5) / 2, M4, (getMeasuredWidth() + M5) / 2, gl.M(4.0f) + M4);
                if (j == 2) {
                    v0 = TLObject.FLAG_29;
                    f5 = f3;
                } else if (s12Var.v2.g()) {
                    int customActionBarBackground = s12Var.v2.getCustomActionBarBackground();
                    v0 = en2.f(0.5f, customActionBarBackground, en2.h(customActionBarBackground) < 0.5d ? -1 : -16777216);
                    if (p02Var != null) {
                        alpha = p02Var.getAlpha();
                        f5 = f - alpha;
                    }
                    f5 = f;
                } else {
                    v0 = pqb.v0(pqb.zj, s12Var.J0);
                    if (p02Var != null) {
                        alpha = p02Var.getAlpha();
                        f5 = f - alpha;
                    }
                    f5 = f;
                }
                int alpha4 = Color.alpha(v0);
                pqb.s0.setColor(v0);
                pqb.s0.setAlpha((int) (k12Var2.getAlpha() * alpha4 * f5 * f3));
                canvas.drawRoundRect(rectF, gl.M(2.0f), gl.M(2.0f), pqb.s0);
            }
            canvas.restore();
        }
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        float f;
        int M;
        int M2;
        float f2;
        float f3;
        int M3;
        int M4;
        float f4;
        float f5;
        float f6;
        boolean drawChild;
        int v0;
        float alpha;
        k12 k12Var;
        s12 s12Var = this.l0;
        boolean z = s12Var.a2;
        q02 q02Var = s12Var.L2;
        jl0 jl0Var = s12Var.x2;
        p02 p02Var = s12Var.f3;
        x10 x10Var = s12Var.U2;
        if (!(view instanceof k12) || view.getAlpha() <= 0.0f) {
            if (view != x10Var) {
                if (!(view instanceof x24) || jl0Var == null) {
                    return super.drawChild(canvas, view, j);
                }
                canvas.save();
                jl0Var.setBounds(0, view.getTop(), getMeasuredWidth(), getMeasuredHeight());
                canvas.clipPath(jl0Var.m());
                jl0Var.draw(canvas);
                boolean drawChild2 = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild2;
            }
            float alpha2 = x10Var.getAlpha();
            if (alpha2 <= 0.0f) {
                return false;
            }
            if (alpha2 >= 1.0f) {
                return super.drawChild(canvas, view, j);
            }
            canvas.save();
            float x = x10Var.getX();
            k12 k12Var2 = s12Var.v2;
            if (k12Var2 != null) {
                int j2 = k12Var2.j();
                int M5 = gl.M(13.0f) + ((int) ((p02Var != null ? p02Var.getAlpha() : 0.0f) * gl.M(26.0f))) + ((int) (q02Var != null ? q02Var.getAlpha() * q02Var.getMeasuredHeight() : 0.0f));
                int Y0 = (s12Var.Y0(0) - s12Var.t0) - M5;
                if (s12Var.B0 == 1 || s12Var.q3 != null) {
                    Y0 = (int) (k12Var2.getTranslationY() + Y0);
                }
                int M6 = gl.M(20.0f) + Y0;
                int currentActionBarHeight = j2 != 0 ? a.getCurrentActionBarHeight() : s12Var.t0;
                if (j2 != 2 && Y0 + s12Var.t0 < currentActionBarHeight) {
                    float f7 = M5;
                    if (k12Var2 == s12Var.i2) {
                        M = gl.M(11.0f);
                    } else {
                        if (k12Var2 == s12Var.g2) {
                            M2 = gl.M(3.0f);
                        } else if (k12Var2 == s12Var.h2) {
                            M2 = gl.M(3.0f);
                        } else {
                            M = gl.M(4.0f);
                        }
                        f2 = f7 - M2;
                        M6 -= (int) (x10Var.getAlpha() * ((currentActionBarHeight - f2) + gl.m));
                    }
                    f2 = f7 + M;
                    M6 -= (int) (x10Var.getAlpha() * ((currentActionBarHeight - f2) + gl.m));
                }
                if (!z) {
                    M6 += gl.m;
                }
                f = M6;
            } else {
                f = 0.0f;
            }
            canvas.clipRect(x, f, x10Var.getX() + x10Var.getWidth(), x10Var.getY() + x10Var.getHeight());
            boolean drawChild3 = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild3;
        }
        canvas.save();
        canvas.translate(0.0f, s12Var.i4);
        int alpha3 = (int) (view.getAlpha() * 255.0f);
        k12 k12Var3 = (k12) view;
        int j3 = k12Var3.j();
        int M7 = gl.M(13.0f) + (p02Var != null ? gl.M(p02Var.getAlpha() * 26.0f) : 0) + ((int) (q02Var != null ? q02Var.getAlpha() * q02Var.getMeasuredHeight() : 0.0f));
        int Y02 = (s12Var.Y0(k12Var3 == s12Var.v2 ? 0 : 1) - s12Var.t0) - M7;
        if (s12Var.B0 == 1 || s12Var.q3 != null) {
            Y02 = (int) (view.getTranslationY() + Y02);
        }
        int M8 = gl.M(20.0f) + Y02;
        int M9 = gl.M(45.0f) + getMeasuredHeight();
        int i = s12Var.t0;
        int i2 = M9 + i;
        if (j3 != 0) {
            i = a.getCurrentActionBarHeight();
        }
        if (j3 != 2) {
            f3 = 0.0f;
            if (s12Var.t0 + Y02 < i) {
                float f8 = M7;
                if (k12Var3 == s12Var.i2) {
                    M3 = gl.M(11.0f);
                } else {
                    if (k12Var3 == s12Var.g2) {
                        M4 = gl.M(3.0f);
                    } else if (k12Var3 == s12Var.h2) {
                        M4 = gl.M(3.0f);
                    } else {
                        M3 = gl.M(4.0f);
                    }
                    f4 = f8 - M4;
                    float min = Math.min(1.0f, ((i - Y02) - s12Var.t0) / f4);
                    int i3 = (int) ((i - f4) * min);
                    Y02 -= i3;
                    M8 -= i3;
                    i2 += i3;
                    f5 = 1.0f - min;
                }
                f4 = f8 + M3;
                float min2 = Math.min(1.0f, ((i - Y02) - s12Var.t0) / f4);
                int i32 = (int) ((i - f4) * min2);
                Y02 -= i32;
                M8 -= i32;
                i2 += i32;
                f5 = 1.0f - min2;
            }
            f5 = 1.0f;
        } else if (Y02 < i) {
            f5 = dp1.x(i - Y02, s12Var.t0, 1.0f, 0.0f);
            f3 = 0.0f;
        } else {
            f3 = 0.0f;
            f5 = 1.0f;
        }
        if (!z) {
            int i4 = gl.m;
            Y02 += i4;
            M8 += i4;
            i2 -= i4;
        }
        int i5 = i2;
        int customBackground = s12Var.v2.h() ? s12Var.v2.getCustomBackground() : s12Var.Z0(true);
        k12 k12Var4 = s12Var.v2;
        i62 i62Var = s12Var.k2;
        boolean z2 = (k12Var4 == i62Var || (k12Var = s12Var.w2) == i62Var || (k12Var4 == s12Var.d2 && k12Var == null)) ? false : true;
        RectF rectF = this.h0;
        if (z2) {
            s12Var.s0.setAlpha(alpha3);
            f6 = 24.0f;
            s12Var.s0.setBounds(0, Y02, getMeasuredWidth(), i5);
            s12Var.s0.draw(canvas);
            if (j3 == 2) {
                pqb.s0.setColor(customBackground);
                pqb.s0.setAlpha(alpha3);
                rectF.set(s12Var.u0, s12Var.t0 + Y02, getMeasuredWidth() - s12Var.u0, gl.M(24.0f) + s12Var.t0 + Y02);
            }
        } else {
            f6 = 24.0f;
        }
        k12Var3.F(((s12Var.t0 + Y02) - view.getTop()) - view.getTranslationY(), f5);
        if (view == s12Var.e2 || view == s12Var.m2 || view == s12Var.f2) {
            drawChild = super.drawChild(canvas, view, j);
        } else {
            canvas.save();
            drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
        }
        if (z2) {
            if (f5 != 1.0f && j3 != 2) {
                pqb.s0.setColor(customBackground);
                pqb.s0.setAlpha(alpha3);
                rectF.set(s12Var.u0, s12Var.t0 + Y02, getMeasuredWidth() - s12Var.u0, gl.M(f6) + s12Var.t0 + Y02);
            }
            if ((p02Var == null || p02Var.getAlpha() != 1.0f) && f5 != f3) {
                int M10 = gl.M(36.0f);
                rectF.set((getMeasuredWidth() - M10) / 2, M8, (getMeasuredWidth() + M10) / 2, gl.M(4.0f) + M8);
                if (j3 == 2) {
                    v0 = TLObject.FLAG_29;
                    alpha = f5;
                } else {
                    v0 = pqb.v0(pqb.zj, s12Var.J0);
                    alpha = p02Var == null ? 1.0f : 1.0f - p02Var.getAlpha();
                }
                int alpha4 = Color.alpha(v0);
                pqb.s0.setColor(v0);
                pqb.s0.setAlpha((int) (view.getAlpha() * alpha4 * alpha * f5));
                canvas.drawRoundRect(rectF, gl.M(2.0f), gl.M(2.0f), pqb.s0);
            }
        }
        canvas.restore();
        return drawChild;
    }

    @Override // jpa, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        e12 e12Var = this.k0;
        e12Var.b = this;
        e12Var.c();
        s12 s12Var = this.l0;
        s12Var.B2.setAdjustPanLayoutHelper(e12Var);
        s12Var.M2.setAdjustPanLayoutHelper(e12Var);
    }

    @Override // jpa, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.k0.d();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        s12 s12Var = this.l0;
        int[] iArr = s12Var.Y3;
        if (s12Var.v2.o(motionEvent)) {
            return true;
        }
        if (motionEvent.getAction() == 0) {
            if (iArr[0] != 0) {
                float y = motionEvent.getY();
                q02 q02Var = s12Var.L2;
                int i = iArr[0] - (s12Var.t0 << 1);
                int M = gl.M(13.0f);
                p02 p02Var = s12Var.f3;
                int M2 = gl.M(20.0f) + ((i - (M + (p02Var != null ? gl.M(p02Var.getAlpha() * 26.0f) : 0))) - ((int) (q02Var != null ? q02Var.getAlpha() * q02Var.getMeasuredHeight() : 0.0f)));
                if (!s12Var.a2) {
                    M2 += gl.m;
                }
                if (y < M2 && s12Var.U2.getAlpha() == 0.0f) {
                    s12Var.l0();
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
    @Override // jpa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        o52 o52Var;
        q02 q02Var;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        u02 u02Var;
        w02 w02Var;
        g72 g72Var;
        g72 g72Var2;
        int i13;
        int max;
        int measuredHeight;
        int measuredHeight2;
        int emojiPadding;
        f12 f12Var = this;
        s12 s12Var = f12Var.l0;
        q02 q02Var2 = s12Var.L2;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = s12Var.d2;
        int i14 = i3 - i;
        if (f12Var.g0 != i14) {
            f12Var.g0 = i14;
            rx1 rx1Var = s12Var.b2;
            if (rx1Var != null && !rx1Var.u0) {
                rx1Var.dismiss();
            }
        }
        int childCount = f12Var.getChildCount();
        if (Build.VERSION.SDK_INT >= 29) {
            s12Var.h4.set(i, i2, i3, i4);
            f12Var.setSystemGestureExclusionRects(s12Var.g4);
        }
        WeakHashMap weakHashMap = zjc.a;
        i5d a = sjc.a(f12Var);
        int i15 = 8;
        int i16 = a != null ? a.a.f(8).d : 0;
        int paddingBottom = f12Var.getPaddingBottom();
        if (!s12Var.d) {
            g72 g72Var3 = s12Var.g2;
            if (g72Var3 == null || s12Var.v2 != g72Var3 || g72Var3.F == null) {
                g72 g72Var4 = s12Var.h2;
                if (g72Var4 == null || s12Var.v2 != g72Var4 || g72Var4.F == null) {
                    if (i16 <= gl.M(20.0f) && !gl.E && !gl.P1()) {
                        emojiPadding = s12Var.V0().getEmojiPadding();
                        if (emojiPadding > 0) {
                            paddingBottom += emojiPadding;
                        }
                    }
                    emojiPadding = 0;
                    if (emojiPadding > 0) {
                    }
                } else {
                    if (i16 <= gl.M(20.0f) && !gl.E && !gl.P1()) {
                        emojiPadding = s12Var.h2.getEmojiPadding();
                        if (emojiPadding > 0) {
                        }
                    }
                    emojiPadding = 0;
                    if (emojiPadding > 0) {
                    }
                }
            } else {
                if (i16 <= gl.M(20.0f) && !gl.E && !gl.P1()) {
                    emojiPadding = s12Var.g2.getEmojiPadding();
                    if (emojiPadding > 0) {
                    }
                }
                emojiPadding = 0;
                if (emojiPadding > 0) {
                }
            }
        }
        f12Var.setBottomClip(paddingBottom);
        int i17 = 0;
        while (i17 < childCount) {
            View childAt = f12Var.getChildAt(i17);
            if (childAt.getVisibility() == i15) {
                q02Var = q02Var2;
                i5 = childCount;
                i6 = i14;
            } else {
                int i18 = gl.m;
                int max2 = i16 == 0 ? Math.max(gl.n, paddingBottom) : 0;
                if (childAt instanceof k12) {
                    k12 k12Var = (k12) childAt;
                    if (k12Var.h) {
                        i18 = 0;
                    }
                    if (k12Var.f) {
                        max2 = 0;
                    }
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight3 = childAt.getMeasuredHeight();
                q02Var = q02Var2;
                int i19 = layoutParams.gravity;
                i5 = childCount;
                if (i19 == -1) {
                    i19 = 51;
                }
                int i20 = i19 & ep7.w1;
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
                            i10 = me4.f(i4, max2, i2, measuredHeight3);
                            i11 = layoutParams.bottomMargin;
                        }
                        if (childAt != s12Var.U2 || childAt == s12Var.s3) {
                            i12 = 0;
                        }
                        u02Var = s12Var.B2;
                        if ((u02Var == null && u02Var.l(childAt)) || (((w02Var = s12Var.M2) != null && w02Var.l(childAt)) || (((g72Var = s12Var.g2) != null && childAt == g72Var.F) || ((g72Var2 = s12Var.h2) != null && childAt == g72Var2.F)))) {
                            if (gl.P1()) {
                                measuredHeight = getMeasuredHeight();
                                measuredHeight2 = childAt.getMeasuredHeight();
                            } else {
                                measuredHeight = getMeasuredHeight() + i16;
                                measuredHeight2 = childAt.getMeasuredHeight();
                            }
                            i12 = measuredHeight - measuredHeight2;
                        } else if (childAt == s12Var.B4) {
                            if (s12Var.W1) {
                                i13 = gl.m;
                                max = a.getCurrentActionBarHeight();
                                i12 = i13 + max;
                            }
                        } else if (childAt == s12Var.t3) {
                            i13 = i12 + gl.n;
                            max = Math.max(i16, s12Var.X0());
                            i12 = i13 + max;
                        }
                        childAt.layout(i9, i12, measuredWidth + i9, measuredHeight3 + i12);
                    } else {
                        i10 = ((((i4 - max2) - i2) - measuredHeight3) / 2) + layoutParams.topMargin;
                        i11 = layoutParams.bottomMargin;
                    }
                    i12 = i10 - i11;
                    if (childAt != s12Var.U2) {
                    }
                    i12 = 0;
                    u02Var = s12Var.B2;
                    if (u02Var == null) {
                    }
                    if (childAt == s12Var.B4) {
                    }
                } else {
                    i7 = ((i6 - measuredWidth) - layoutParams.rightMargin) - getPaddingRight();
                    i8 = s12Var.u0;
                }
                i9 = i7 - i8;
                if (i20 == 16) {
                }
                i12 = i10 - i11;
                if (childAt != s12Var.U2) {
                }
                i12 = 0;
                u02Var = s12Var.B2;
                if (u02Var == null) {
                }
                if (childAt == s12Var.B4) {
                }
            }
            i17++;
            f12Var = this;
            q02Var2 = q02Var;
            childCount = i5;
            i14 = i6;
            i15 = 8;
        }
        q02 q02Var3 = q02Var2;
        R();
        s12Var.I1(s12Var.v2, 0);
        s12Var.I1(s12Var.w2, 0);
        if (s12Var.W1) {
            s12Var.F1();
        }
        if (chatAttachAlertPhotoLayout == null || (o52Var = chatAttachAlertPhotoLayout.F) == null || o52Var.getFastScroll() == null) {
            return;
        }
        chatAttachAlertPhotoLayout.F.getFastScroll().i0 = a.getCurrentActionBarHeight() + chatAttachAlertPhotoLayout.s1 + (s12Var.W1 ? (int) (q02Var3.getAlpha() * q02Var3.getMeasuredHeight()) : 0);
        chatAttachAlertPhotoLayout.F.getFastScroll().invalidate();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        g72 g72Var;
        g72 g72Var2;
        int X0;
        f12 f12Var = this;
        s12 s12Var = f12Var.l0;
        r7 r7Var = s12Var.X2;
        boolean z = s12Var.a2;
        int size = f12Var.getLayoutParams().height > 0 ? f12Var.getLayoutParams().height : View.MeasureSpec.getSize(i2);
        if (!z) {
            f12Var.i0 = true;
            int i4 = s12Var.u0;
            f12Var.setPadding(i4, 0, i4, 0);
            f12Var.i0 = false;
        }
        int size2 = View.MeasureSpec.getSize(i) - (s12Var.u0 << 1);
        if (gl.P1()) {
            r7Var.setAdditionalYOffset(-gl.M(3.0f));
        } else {
            Point point = gl.q;
            if (point.x > point.y) {
                r7Var.setAdditionalYOffset(0);
            } else {
                r7Var.setAdditionalYOffset(-gl.M(3.0f));
            }
        }
        ((FrameLayout.LayoutParams) s12Var.c3.getLayoutParams()).height = a.getCurrentActionBarHeight();
        f12Var.i0 = true;
        int min = (int) (size2 / Math.min(4.5f, s12Var.x3.b()));
        if (s12Var.V3 != min) {
            s12Var.V3 = min;
            gl.d3(new io1(f12Var, (byte) 19));
        }
        f12Var.i0 = false;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
        int size3 = View.MeasureSpec.getSize(i);
        int size4 = View.MeasureSpec.getSize(makeMeasureSpec);
        f12Var.setMeasuredDimension(size3, size4);
        int i5 = s12Var.u0;
        w02 w02Var = s12Var.M2;
        u02 u02Var = s12Var.B2;
        int i6 = size3 - (i5 << 1);
        if (!u02Var.O && gl.M(20.0f) >= 0 && !u02Var.e && !u02Var.P) {
            f12Var.i0 = true;
            u02Var.j();
            f12Var.i0 = false;
        }
        if (!w02Var.O && gl.M(20.0f) >= 0 && !w02Var.e && !w02Var.P) {
            f12Var.i0 = true;
            w02Var.j();
            f12Var.i0 = false;
        }
        if (s12Var.g2 != null && gl.M(20.0f) >= 0) {
            g72 g72Var3 = s12Var.g2;
            if (!g72Var3.H && !g72Var3.b1 && !g72Var3.g1 && !g72Var3.i1) {
                f12Var.i0 = true;
                g72Var3.Z();
                f12Var.i0 = false;
            }
        }
        if (s12Var.h2 != null && gl.M(20.0f) >= 0) {
            g72 g72Var4 = s12Var.h2;
            if (!g72Var4.H && !g72Var4.b1 && !g72Var4.g1 && !g72Var4.i1) {
                f12Var.i0 = true;
                g72Var4.Z();
                f12Var.i0 = false;
            }
        }
        if (gl.M(20.0f) >= 0) {
            if (s12Var.d) {
                k12 k12Var = s12Var.v2;
                g72 g72Var5 = s12Var.g2;
                if (k12Var == g72Var5 && g72Var5.F != null && g72Var5.i1) {
                    X0 = gl.M(120.0f);
                } else {
                    g72 g72Var6 = s12Var.h2;
                    X0 = (k12Var == g72Var6 && g72Var6.F != null && g72Var6.i1) ? gl.M(120.0f) : 0;
                }
            } else {
                X0 = s12Var.X0();
            }
            WeakHashMap weakHashMap = zjc.a;
            i5d a = sjc.a(f12Var);
            int i7 = a != null ? a.a.f(8).d : 0;
            i5d a2 = sjc.a(f12Var);
            if (a2 != null) {
                int i8 = a2.a.f(527).d;
            }
            int max = Math.max(i7 > 0 ? 0 : gl.n, X0);
            f12Var.i0 = true;
            k12 k12Var2 = s12Var.v2;
            if (k12Var2.f) {
                k12Var2.e = gl.M(62.0f) + max;
                s12Var.v2.C(i6, size4);
            } else {
                k12Var2.e = gl.n;
                k12Var2.C(i6, size4 - X0);
            }
            k12 k12Var3 = s12Var.w2;
            if (k12Var3 != null) {
                if (k12Var3.f) {
                    k12Var3.e = gl.M(62.0f) + max;
                    s12Var.w2.C(i6, size4);
                } else {
                    k12Var3.e = gl.n;
                    k12Var3.C(i6, size4 - X0);
                }
            }
            f12Var.i0 = false;
        }
        int childCount = f12Var.getChildCount();
        int i9 = 0;
        while (i9 < childCount) {
            int i10 = i9;
            View childAt = f12Var.getChildAt(i10);
            if (childAt == null || childAt.getVisibility() == 8) {
                i3 = i10;
            } else if (childAt == s12Var.s3) {
                i3 = i10;
                f12Var.measureChildWithMargins(childAt, i, 0, makeMeasureSpec, 0);
            } else {
                i3 = i10;
                int i11 = gl.m;
                int i12 = gl.n;
                if (childAt instanceof k12) {
                    k12 k12Var4 = (k12) childAt;
                    if (k12Var4.h) {
                        i11 = 0;
                    }
                    if (k12Var4.f) {
                        i12 = 0;
                    }
                }
                if (!u02Var.l(childAt) && !w02Var.l(childAt) && (((g72Var = s12Var.g2) == null || childAt != g72Var.F) && ((g72Var2 = s12Var.h2) == null || childAt != g72Var2.F))) {
                    measureChildWithMargins(childAt, i, 0, makeMeasureSpec, i11 + i12);
                } else if (z) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i6, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + size4, TLObject.FLAG_30));
                } else if (!gl.E && !gl.P1()) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i6, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                } else if (gl.P1()) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i6, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(gl.M(gl.P1() ? 200.0f : 320.0f), getPaddingTop() + (size4 - gl.m)), TLObject.FLAG_30));
                } else {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i6, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (size4 - gl.m), TLObject.FLAG_30));
                }
            }
            i9 = i3 + 1;
            f12Var = this;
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
        jl0 jl0Var = this.l0.x2;
        if (jl0Var != null) {
            jl0Var.u(gl.M(29.0f), gl.M(29.0f), i6, i5, true);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        s12 s12Var = this.l0;
        if (s12Var.v2.o(motionEvent)) {
            return true;
        }
        return !s12Var.J && super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.i0) {
            return;
        }
        super.requestLayout();
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        s12 s12Var = this.l0;
        p02 p02Var = s12Var.u3;
        float f2 = f + s12Var.i4;
        byte b = s12Var.B0;
        if (b == 0) {
            this.j0 = f2;
        }
        if (b == 1) {
            k12 k12Var = s12Var.v2;
            if (f2 < 0.0f) {
                k12Var.setTranslationY(f2);
                if (s12Var.N2 != 0 || s12Var.Q2) {
                    s12Var.f3.setTranslationY((s12Var.m3 + f2) - s12Var.i4);
                }
                p02Var.setTranslationY(0.0f);
                f2 = 0.0f;
            } else {
                k12Var.setTranslationY(0.0f);
                p02Var.setTranslationY(((f2 / this.j0) * p02Var.getMeasuredHeight()) + (-f2));
            }
            s12Var.b.invalidate();
        }
        super.setTranslationY((f2 - s12Var.i4) + s12Var.s2);
        if (s12Var.B0 != 1) {
            s12Var.v2.m(s12Var.i4);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
    }

    @Override // jpa
    public final void H(Canvas canvas, float f, Rect rect, Paint paint, boolean z) {
    }
}
