// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.SystemClock;
import android.provider.Settings;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AnimationUtils;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import java.util.ArrayList;
import java.util.WeakHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class e5b extends FrameLayout {
    public int H;
    public final Paint I;
    public final Paint J;
    public final Paint K;
    public boolean L;
    public boolean M;
    public boolean N;
    public float O;
    public boolean P;
    public long Q;
    public Runnable R;
    public kyc S;
    public boolean T;
    public long U;
    public float V;
    public float W;
    public float a;
    public float a0;
    public h09 b;
    public float b0;
    public final zp8 c;
    public boolean c0;
    public zf7 d;
    public final rp d0;
    public t7 e;
    public final RectF e0;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout f;
    public final RectF f0;
    public final RectF g0;
    public io0 h;
    public final RectF h0;
    public final RectF i0;
    public final float[] j0;
    private final Path k0;
    public final ArrayList l0;
    public float m0;
    public zf7 n;
    public float n0;
    public float o0;
    public int p0;
    public int q0;
    public final WeakHashMap r;
    public final int[] r0;
    public boolean s;
    public final float[] s0;
    public final RectF t0;
    public boolean w;
    public boolean x;
    public int y;

    public e5b(Context context) {
        super(context);
        this.a = 1.0f;
        this.c = new zp8(this, (byte) 20);
        this.r = new WeakHashMap();
        this.I = new Paint(1);
        this.J = new Paint(1);
        Paint paint = new Paint();
        this.K = paint;
        this.d0 = new rp((int[]) null);
        this.e0 = new RectF();
        this.f0 = new RectF();
        this.g0 = new RectF();
        this.h0 = new RectF();
        this.i0 = new RectF();
        this.j0 = new float[8];
        this.k0 = new Path();
        this.l0 = new ArrayList();
        this.r0 = new int[2];
        this.s0 = new float[2];
        this.t0 = new RectF();
        setWillNotDraw(false);
        setClipChildren(false);
        setVisibility(8);
        paint.setColor(-16777216);
    }

    public static void g(Canvas canvas, float f, float f2, float f3, float f4, float f5) {
        if (f5 >= 1.0f) {
            canvas.save();
        } else {
            canvas.saveLayerAlpha(f, f2, f3, f4, (int) (f5 * 255.0f));
        }
    }

    private float getAnimatorDurationScale() {
        if (Build.VERSION.SDK_INT >= 33) {
            return ValueAnimator.getDurationScale();
        }
        try {
            return Settings.Global.getFloat(getContext().getContentResolver(), "animator_duration_scale", 1.0f);
        } catch (Exception unused) {
            return 1.0f;
        }
    }

    private int getRawContentBottom() {
        return this.d.getMenuExtraBelow() + ((int) this.e0.bottom) + (this.d.d() ? cn.M(6.0f) : 0);
    }

    private int getRawContentTop() {
        int menuShiftY = this.d.getMenuShiftY() + ((int) this.e0.top);
        return Math.max(Math.min(menuShiftY, 0), menuShiftY - this.d.getMenuRise());
    }

    public static float h(float f, float f2, float f3) {
        float l = Utilities.l((f3 - f) / (f2 - f));
        return xyb.B(l, 2.0f, 3.0f, l * l);
    }

    public static double i(double d, double d2, double d3) {
        if (d <= 0.0d) {
            return 0.0d;
        }
        double d4 = 6.283185307179586d / d3;
        double d5 = 1.0d - (d2 * d2);
        double sqrt = Math.sqrt(d5) * d4;
        double d6 = sqrt * d;
        return 1.0d - (((Math.sin(d6) * (d2 / Math.sqrt(d5))) + Math.cos(d6)) * Math.exp(((-d2) * d4) * d));
    }

    private void setAnimating(boolean z) {
        if (this.c0 == z) {
            return;
        }
        this.c0 = z;
        rp rpVar = this.d0;
        if (z) {
            rpVar.d();
        } else {
            rpVar.e();
        }
    }

    public final void a(boolean z) {
        if (this.L) {
            this.L = false;
            if (z && isAttachedToWindow() && isLaidOut()) {
                j();
                return;
            }
        } else if (!this.c0) {
            return;
        }
        c();
    }

    public final void b() {
        zf7 zf7Var = this.d;
        if (zf7Var == null) {
            return;
        }
        t7 t7Var = this.e;
        RectF rectF = this.e0;
        boolean c = zf7Var.c(t7Var, rectF);
        this.M = c;
        this.N = c && this.d.k(this.e);
        View menuHostView = this.d.getMenuHostView();
        RectF rectF2 = this.t0;
        boolean c2 = c6d.c(menuHostView, this, rectF2);
        float[] fArr = this.s0;
        if (c2) {
            fArr[0] = rectF2.left;
            fArr[1] = rectF2.top;
        } else {
            fArr[1] = 0.0f;
            fArr[0] = 0.0f;
        }
        rectF.offset(fArr[0], fArr[1]);
    }

    public final void c() {
        ArrayList arrayList;
        io0 io0Var = this.h;
        if (io0Var != null) {
            io0Var.a.setEmpty();
        }
        setAnimating(false);
        this.L = false;
        this.x = false;
        this.b0 = 0.0f;
        this.a0 = 0.0f;
        this.W = 0.0f;
        clearFocus();
        setVisibility(8);
        int i = 0;
        while (true) {
            arrayList = this.l0;
            if (i >= arrayList.size()) {
                break;
            }
            d5b d5bVar = (d5b) arrayList.get(i);
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = d5bVar.a;
            actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(d5bVar.b);
            Drawable drawable = d5bVar.c;
            actionBarPopupWindow$ActionBarPopupWindowLayout.setBackgroundDrawable(drawable);
            if (drawable != null) {
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackgroundColor(d5bVar.d);
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.setPadding(d5bVar.e, d5bVar.f, d5bVar.g, d5bVar.h);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setEdgeRowsInset(0);
            i++;
        }
        arrayList.clear();
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = this.f;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout2 != null && actionBarPopupWindow$ActionBarPopupWindowLayout2.getSwipeBack() != null) {
            this.f.getSwipeBack().setForegroundOnGlass(false);
        }
        t7 t7Var = this.e;
        zf7 zf7Var = this.d;
        this.e = null;
        this.d = null;
        if (zf7Var != null) {
            zf7Var.b(null, null);
        }
        if (t7Var != null) {
            t7Var.getIconView().setAlpha(1.0f);
            q7 q7Var = t7Var.U;
            if (q7Var != null) {
                q7Var.q();
            }
        }
        if (this.T) {
            this.T = false;
            kyc kycVar = this.S;
            if (kycVar != null) {
                kycVar.a(Boolean.FALSE);
            }
        }
        Runnable runnable = this.R;
        if (runnable != null) {
            this.R = null;
            runnable.run();
        }
    }

    public final boolean d(t7 t7Var) {
        if (this.e == t7Var) {
            return this.L || this.c0;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x04e0  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x04ea  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0502  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x05a2  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x05d8  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x067a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:170:0x05b4  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x050a  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x04ed  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x04e3  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        float f;
        char c;
        float f2;
        RectF rectF;
        float[] fArr;
        float f3;
        float l;
        float f4;
        float f5;
        float f6;
        boolean z;
        float h;
        float f7;
        char c2;
        zf7 zf7Var;
        io0 io0Var;
        if (this.d == null || this.f == null) {
            return;
        }
        if (this.c0) {
            long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            if (this.U == 0) {
                this.U = currentAnimationTimeMillis;
            }
            float animatorDurationScale = getAnimatorDurationScale();
            float f8 = animatorDurationScale <= 0.0f ? 10.0f : ((currentAnimationTimeMillis - this.U) / 1000.0f) / animatorDurationScale;
            float f9 = this.V;
            if (this.L) {
                this.b0 = 0.0f;
                this.W = f8 > 0.7f ? 1.0f : ((1.0f - f9) * ((float) i(f8, 0.78d, 0.3d))) + f9;
                this.a0 = f8 > 0.7f ? 1.0f : ((1.0f - f9) * ((float) i(f8 - 0.02d, 0.8d, 0.34d))) + f9;
                if (f8 > 0.7f) {
                    setAnimating(false);
                }
            } else {
                float l2 = Utilities.l(f8 / 0.2f);
                float l3 = Utilities.l(f8 / 0.17f);
                this.W = (1.0f - ((3.0f - (l3 * 2.0f)) * (l3 * l3))) * f9;
                this.a0 = (1.0f - ((3.0f - (l2 * 2.0f)) * (l2 * l2))) * f9;
                float f10 = f8 - 0.2f;
                this.b0 = (f10 <= 0.0f || !this.N) ? 0.0f : f9 * 0.07f * ((float) Math.exp((-f10) / 0.11f)) * ((float) Math.sin((f10 * 6.283185307179586d) / 0.17000000178813934d));
                if (!this.N ? f10 >= 0.0f : f10 > 0.45f) {
                    this.b0 = 0.0f;
                    post(new xz0(this, (byte) 3));
                }
            }
            float f11 = this.o0;
            float f12 = f11 == 0.0f ? 0.0f : f8 - f11;
            if (f12 > 0.001f) {
                this.n0 = (this.a0 - this.m0) / f12;
            } else if (f11 == 0.0f) {
                this.n0 = 0.0f;
            }
            this.m0 = this.a0;
            this.o0 = Math.max(f8, 1.0E-4f);
        }
        b();
        float backScaleX = this.f.getBackScaleX() * this.f.getMeasuredWidth();
        float backScaleY = this.f.getBackScaleY() * this.f.getMeasuredHeight();
        h09 swipeBack = this.f.getSwipeBack();
        RectF rectF2 = this.f0;
        if (swipeBack == null || !(swipeBack.U || this.f.c)) {
            rectF2.set(this.f.getLeft(), this.f.getTop(), this.f.getLeft() + backScaleX, this.f.getTop() + backScaleY);
        } else {
            rectF2.set(this.f.getRight() - backScaleX, this.f.getTop(), this.f.getRight(), this.f.getTop() + backScaleY);
        }
        float f13 = this.W;
        float f14 = this.a0;
        float l4 = Utilities.l(Math.max(f13, f14));
        RectF rectF3 = this.e0;
        float V1 = cn.V1(rectF3.left, rectF2.left, f13);
        float V12 = cn.V1(rectF3.top, rectF2.top, f14);
        float V13 = cn.V1(rectF3.right, rectF2.right, f13);
        float V14 = cn.V1(rectF3.bottom, rectF2.bottom, f14);
        RectF rectF4 = this.g0;
        rectF4.set(V1, V12, V13, V14);
        if (this.b0 != 0.0f) {
            float centerX = rectF4.centerX();
            float centerY = rectF4.centerY();
            float A = xyb.A(this.b0, 0.5f, 1.0f, rectF4.width() / 2.0f);
            float height = (1.0f - this.b0) * (rectF4.height() / 2.0f);
            rectF4.set(centerX - A, centerY - height, centerX + A, centerY + height);
        }
        float min = Math.min(Math.min(rectF4.height(), rectF4.width()) / 2.0f, cn.V1(rectF3.height() / 2.0f, cn.M(22.0f), Utilities.l(f14)));
        float l5 = this.s ? Utilities.l(this.n0 / 9.0f) * cn.M(5.0f) * 0.75f : 0.0f;
        float f15 = min + l5;
        float[] fArr2 = this.j0;
        fArr2[3] = f15;
        fArr2[2] = f15;
        fArr2[1] = f15;
        fArr2[0] = f15;
        fArr2[7] = min;
        fArr2[6] = min;
        fArr2[5] = min;
        fArr2[4] = min;
        float f16 = rectF4.left;
        float f17 = rectF4.top - l5;
        float f18 = rectF4.right;
        float f19 = rectF4.bottom;
        RectF rectF5 = this.i0;
        rectF5.set(f16, f17, f18, f19);
        zf7 zf7Var2 = this.d;
        int menuDimAlpha = (zf7Var2 == null || zf7Var2.getMenuDimAlpha() < 0) ? 26 : this.d.getMenuDimAlpha();
        Paint paint = this.K;
        paint.setAlpha((int) (menuDimAlpha * l4));
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        int M = cn.M(6.0f);
        boolean z2 = this.N && this.d.f() && this.d.m();
        float l6 = (this.N && this.d.f() && !z2) ? 1.0f : Utilities.l(l4 / 0.25f);
        float f20 = this.O;
        boolean z3 = (!z2 || (io0Var = this.h) == null || io0Var.e()) ? false : true;
        if (z3) {
            l6 = l6 > 0.0f ? 0.005882353f : 0.0f;
            this.O = 0.0f;
            f = 0.0f;
        } else {
            this.O = l6;
            f = l6;
        }
        if (f != f20) {
            this.d.getMenuHostView().invalidate();
        }
        io0 io0Var2 = this.h;
        RectF rectF6 = this.h0;
        if (io0Var2 != null) {
            float l7 = this.N ? Utilities.l(l4) : 1.0f;
            this.a = l7;
            this.d.setMenuGlassFrostedProgress(l7);
            this.h.updateColors();
            io0 io0Var3 = this.h;
            float k = k(this.d.getButtonsGlassColorProvider(), true);
            f2 = 0.0f;
            zp8 zp8Var = this.c;
            c = 1;
            float V15 = cn.V1(k, k(zp8Var, true), this.a);
            float V16 = cn.V1(k(this.d.getButtonsGlassColorProvider(), false), k(zp8Var, false), this.a);
            ho0 ho0Var = io0Var3.V;
            ho0Var.i = V15;
            ho0Var.j = V16;
            io0Var3.T = null;
            io0 io0Var4 = this.h;
            if (l5 > 0.0f) {
                io0Var4.u(f15, f15, min, min, false);
            } else {
                io0Var4.s(min);
            }
            this.h.setBounds(Math.round(rectF5.left) - M, Math.round(rectF5.top) - M, Math.round(rectF5.right) + M, Math.round(rectF5.bottom) + M);
            rectF6.set(this.f.getLeft(), this.f.getTop(), this.f.getRight(), this.f.getBottom());
            rectF = rectF3;
            rectF6.union(rectF);
            float max = (Math.max(rectF6.width(), rectF6.height()) * 0.04f) + cn.M(4.0f);
            this.h.a.set((int) Math.floor(rectF6.left - max), (int) Math.floor(rectF6.top - max), (int) Math.ceil(rectF6.right + max), (int) Math.ceil(rectF6.bottom + max));
            this.h.setAlpha((int) (255.0f * l6));
            this.h.draw(canvas);
            fArr = fArr2;
        } else {
            float f21 = l6;
            c = 1;
            f2 = 0.0f;
            rectF = rectF3;
            int u0 = l8c.u0(l8c.A8, this.d.getMenuResourcesProvider());
            Paint paint2 = this.I;
            paint2.setColor(u0);
            paint2.setAlpha((int) (paint2.getAlpha() * f21));
            this.k0.rewind();
            fArr = fArr2;
            this.k0.addRoundRect(rectF5, fArr, Path.Direction.CW);
            canvas.drawPath(this.k0, paint2);
        }
        int menuAnchorTint = this.M ? this.d.getMenuAnchorTint() : 0;
        if (menuAnchorTint != 0 && l4 < 1.0f) {
            Paint paint3 = this.J;
            paint3.setColor(menuAnchorTint);
            paint3.setAlpha((int) ((1.0f - l4) * Color.alpha(menuAnchorTint)));
            this.k0.rewind();
            this.k0.addRoundRect(rectF5, fArr, Path.Direction.CW);
            canvas.drawPath(this.k0, paint3);
        }
        canvas.save();
        this.k0.rewind();
        this.k0.addRoundRect(rectF5, fArr, Path.Direction.CW);
        canvas.clipPath(this.k0);
        if (this.M && (zf7Var = this.d) != null && zf7Var.i()) {
            float abs = Math.abs(rectF2.width() - rectF.width());
            float abs2 = Math.abs(rectF2.height() - rectF.height());
            float f22 = abs + abs2;
            if (f22 >= 1.0f) {
                f3 = Utilities.l(((abs2 * f14) + (abs * f13)) / f22);
                char c3 = (this.M || !this.d.i()) ? (char) 0 : c;
                float f23 = c3 == 0 ? 0.5f : 0.3f;
                l = 1.0f - Utilities.l(f3 / (!this.L ? f23 : c3 != 0 ? 0.45f : 0.7f));
                View menuView = !this.M ? this.d.getMenuView() : this.e.getIconView();
                if (l > 0.004f || menuView == null) {
                    f4 = 0.004f;
                    f5 = 0.25f;
                    f6 = 0.15f;
                } else {
                    RectF rectF7 = this.t0;
                    boolean c4 = c6d.c(menuView, this, rectF7);
                    f4 = 0.004f;
                    float[] fArr3 = this.s0;
                    if (c4) {
                        c2 = 0;
                        fArr3[0] = rectF7.left;
                        fArr3[c] = rectF7.top;
                    } else {
                        c2 = 0;
                        fArr3[c] = f2;
                        fArr3[0] = f2;
                    }
                    float f24 = fArr3[c2];
                    f6 = 0.15f;
                    rectF6.set(f24, fArr3[c], menuView.getWidth() + f24, fArr3[c] + menuView.getHeight());
                    float l8 = 1.0f - (Utilities.l(f3 / f23) * 0.15f);
                    f5 = 0.25f;
                    g(canvas, rectF6.left, rectF6.top, rectF6.right, rectF6.bottom, l);
                    float f25 = this.b0;
                    canvas.scale(xyb.A(f25, 0.5f, 1.0f, l8), (1.0f - f25) * l8, rectF6.centerX(), rectF6.centerY());
                    canvas.translate(rectF6.left, rectF6.top);
                    menuView.draw(canvas);
                    canvas.restore();
                }
                z = this.s;
                boolean z4 = this.L;
                if (z) {
                    h = z4 ? c3 != 0 ? h(0.4f, 0.85f, f3) : h(f5, 0.75f, f3) : h(0.5f, 0.95f, f3);
                } else {
                    if (!z4) {
                        f7 = h(0.6f, 1.0f, l4);
                        if (f7 > f4) {
                            if (this.s) {
                                float centerX2 = rectF4.centerX() - rectF2.centerX();
                                float f26 = rectF4.top - rectF2.top;
                                if (Math.abs(this.n0) < 0.6f) {
                                    centerX2 = Math.round(centerX2);
                                    f26 = Math.round(f26);
                                }
                                g(canvas, rectF5.left, rectF5.top, rectF5.right, rectF5.bottom, f7);
                                canvas.translate(centerX2, f26);
                                super.dispatchDraw(canvas);
                                canvas.restore();
                            } else {
                                float max2 = Math.max(0.3f, rectF4.width() / Math.max(1.0f, rectF2.width()));
                                g(canvas, rectF4.left, rectF4.top, rectF4.right, rectF4.bottom, f7);
                                if (this.w) {
                                    canvas.translate(rectF4.centerX() - rectF2.centerX(), rectF4.top - rectF2.top);
                                    canvas.scale(max2, max2, rectF2.centerX(), rectF2.top);
                                } else {
                                    canvas.translate(rectF4.right - rectF2.right, rectF4.top - rectF2.top);
                                    canvas.scale(max2, max2, rectF2.right, rectF2.top);
                                }
                                super.dispatchDraw(canvas);
                                canvas.restore();
                            }
                        }
                        canvas.restore();
                        if (!this.c0 || (z3 && this.L)) {
                            invalidate();
                        }
                        return;
                    }
                    h = h(f6, 0.6f, l4);
                }
                f7 = h;
                if (f7 > f4) {
                }
                canvas.restore();
                if (this.c0) {
                }
                invalidate();
            }
        }
        f3 = l4;
        if (this.M) {
        }
        if (c3 == 0) {
        }
        l = 1.0f - Utilities.l(f3 / (!this.L ? f23 : c3 != 0 ? 0.45f : 0.7f));
        View menuView2 = !this.M ? this.d.getMenuView() : this.e.getIconView();
        if (l > 0.004f) {
        }
        f4 = 0.004f;
        f5 = 0.25f;
        f6 = 0.15f;
        z = this.s;
        boolean z42 = this.L;
        if (z) {
        }
        f7 = h;
        if (f7 > f4) {
        }
        canvas.restore();
        if (this.c0) {
        }
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!this.L || keyEvent.getAction() != 1 || keyEvent.getRepeatCount() != 0 || (keyEvent.getKeyCode() != 82 && keyEvent.getKeyCode() != 4)) {
            return super.dispatchKeyEvent(keyEvent);
        }
        a(true);
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0031, code lost:
    
        if (r7.e0.contains(r8.getX(), r8.getY()) == false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0043, code lost:
    
        r1 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0044, code lost:
    
        r7.P = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0046, code lost:
    
        if (r1 == false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0048, code lost:
    
        a(true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x004b, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0041, code lost:
    
        if (r7.f0.contains(r8.getX(), r8.getY()) == false) goto L16;
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z = false;
        if (!this.L) {
            return false;
        }
        if (motionEvent.getActionMasked() == 0) {
            ViewParent parent = getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            if (SystemClock.uptimeMillis() - this.Q < 300) {
            }
        }
        if (this.P) {
            return true;
        }
        super.dispatchTouchEvent(motionEvent);
        return true;
    }

    public final boolean e(zf7 zf7Var) {
        if (this.d == zf7Var && this.e == null) {
            return this.L || this.c0;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x015c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(zf7 zf7Var, t7 t7Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        ViewParent parent;
        View findFocus;
        if (this.L && this.d == zf7Var && this.e == t7Var) {
            return;
        }
        zf7 zf7Var2 = this.d;
        if (zf7Var2 != null && (zf7Var2 != zf7Var || this.e != t7Var)) {
            c();
        }
        this.d = zf7Var;
        this.e = t7Var;
        this.s = zf7Var.j();
        this.w = zf7Var.a() || zf7Var.g(t7Var);
        this.x = false;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = this.f;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout2 != actionBarPopupWindow$ActionBarPopupWindowLayout) {
            if (actionBarPopupWindow$ActionBarPopupWindowLayout2 != null) {
                cn.F2(actionBarPopupWindow$ActionBarPopupWindowLayout2);
            }
            this.f = actionBarPopupWindow$ActionBarPopupWindowLayout;
        }
        l(actionBarPopupWindow$ActionBarPopupWindowLayout, cn.M(5.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationX(0.0f);
        actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY(0.0f);
        actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(1.0f);
        n9c.c0(actionBarPopupWindow$ActionBarPopupWindowLayout, false);
        g76.X(actionBarPopupWindow$ActionBarPopupWindowLayout, l8c.q1(0.06f, l8c.u0(l8c.y8, this.d.getMenuResourcesProvider())));
        actionBarPopupWindow$ActionBarPopupWindowLayout.f();
        h09 swipeBack = actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack();
        if (swipeBack != null) {
            swipeBack.b(false);
            swipeBack.setForegroundOnGlass(true);
            if (this.b != swipeBack) {
                this.b = swipeBack;
                swipeBack.y.add(new ei2(this, (byte) 1));
            }
            for (int i = 1; i < swipeBack.getChildCount(); i++) {
                if (swipeBack.getChildAt(i) instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout3 = (ActionBarPopupWindow$ActionBarPopupWindowLayout) swipeBack.getChildAt(i);
                    l(actionBarPopupWindow$ActionBarPopupWindowLayout3, cn.M(5.0f));
                    n9c.c0(actionBarPopupWindow$ActionBarPopupWindowLayout3, false);
                    g76.X(actionBarPopupWindow$ActionBarPopupWindowLayout3, l8c.q1(0.06f, l8c.u0(l8c.y8, this.d.getMenuResourcesProvider())));
                }
            }
        }
        ScrollView scrollView = actionBarPopupWindow$ActionBarPopupWindowLayout.O;
        if (scrollView != null) {
            scrollView.scrollTo(0, 0);
        }
        if (actionBarPopupWindow$ActionBarPopupWindowLayout.getParent() != this) {
            cn.F2(actionBarPopupWindow$ActionBarPopupWindowLayout);
            addView(actionBarPopupWindow$ActionBarPopupWindowLayout, new FrameLayout.LayoutParams(-2, -2));
        }
        io0 io0Var = this.h;
        if (io0Var != null) {
            if (this.n != zf7Var) {
                io0Var.a.setEmpty();
                this.h.setBounds(0, 0, 0, 0);
            }
            parent = getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).bringChildToFront(this);
            }
            setVisibility(0);
            this.L = true;
            this.Q = SystemClock.uptimeMillis();
            if (!this.T) {
                this.T = true;
                kyc kycVar = this.S;
                if (kycVar != null) {
                    kycVar.a(Boolean.TRUE);
                }
            }
            j();
            zf7Var.b(this, t7Var);
            b();
            if (!this.M && t7Var != null) {
                t7Var.getIconView().setAlpha(0.0f);
            }
            findFocus = getRootView() == null ? getRootView().findFocus() : null;
            if ((findFocus instanceof EditText) || !findFocus.isShown()) {
                setFocusableInTouchMode(true);
                requestFocus();
            }
            return;
        }
        WeakHashMap weakHashMap = this.r;
        io0 io0Var2 = (io0) weakHashMap.get(zf7Var);
        this.h = io0Var2;
        if (io0Var2 == null) {
            io0 l = zf7Var.l(this);
            this.h = l;
            if (l != null) {
                l.q(this.c);
                weakHashMap.put(zf7Var, this.h);
            }
        }
        this.n = zf7Var;
        parent = getParent();
        if (parent instanceof ViewGroup) {
        }
        setVisibility(0);
        this.L = true;
        this.Q = SystemClock.uptimeMillis();
        if (!this.T) {
        }
        j();
        zf7Var.b(this, t7Var);
        b();
        if (!this.M) {
            t7Var.getIconView().setAlpha(0.0f);
        }
        if (getRootView() == null) {
        }
        if (findFocus instanceof EditText) {
        }
        setFocusableInTouchMode(true);
        requestFocus();
    }

    public float getGlassAlpha() {
        if (this.h == null) {
            return 1.0f;
        }
        return this.O;
    }

    public t7 getItem() {
        return this.e;
    }

    public final void j() {
        this.V = Math.max(this.W, this.a0);
        this.m0 = this.a0;
        this.o0 = 0.0f;
        this.U = 0L;
        setAnimating(true);
        invalidate();
    }

    public final float k(ao0 ao0Var, boolean z) {
        if (ao0Var == this.c) {
            zf7 zf7Var = this.d;
            ao0Var = zf7Var != null ? zf7Var.getMenuGlassColorProvider() : null;
        }
        if (!(ao0Var instanceof no0)) {
            return cn.O(z ? 1.0f : 0.6666667f);
        }
        no0 no0Var = (no0) ao0Var;
        return z ? no0Var.f : no0Var.h;
    }

    public final void l(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.l0;
            if (i2 >= arrayList.size()) {
                arrayList.add(new d5b(actionBarPopupWindow$ActionBarPopupWindowLayout));
                break;
            } else if (((d5b) arrayList.get(i2)).a == actionBarPopupWindow$ActionBarPopupWindowLayout) {
                break;
            } else {
                i2++;
            }
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(null);
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackgroundDrawable(null);
        actionBarPopupWindow$ActionBarPopupWindowLayout.setPadding(0, 0, 0, 0);
        actionBarPopupWindow$ActionBarPopupWindowLayout.setEdgeRowsInset(i);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.L || this.c0) {
            c();
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout;
        float f;
        float M;
        float f2;
        if (this.d == null || (actionBarPopupWindow$ActionBarPopupWindowLayout = this.f) == null || actionBarPopupWindow$ActionBarPopupWindowLayout.getParent() != this) {
            return;
        }
        b();
        int measuredWidth = this.f.getMeasuredWidth();
        int measuredHeight = this.f.getMeasuredHeight();
        boolean z2 = this.s;
        RectF rectF = this.e0;
        if (z2) {
            if (this.d.d()) {
                if (xo6.a0) {
                    f = rectF.right + cn.M(6.0f);
                    M = measuredWidth;
                } else {
                    f = rectF.left;
                    M = cn.M(6.0f);
                }
                f2 = f - M;
            } else {
                f2 = rectF.centerX() - (measuredWidth / 2.0f);
            }
            int max = (int) Math.max(cn.M(8.0f), Math.min(yz6.y(8.0f, getWidth(), measuredWidth), f2));
            int rawContentBottom = getRawContentBottom();
            if (rawContentBottom - measuredHeight < this.p0) {
                rawContentBottom = Math.min(Math.max(rawContentBottom, this.q0), this.p0 + measuredHeight);
            }
            this.f.layout(max, rawContentBottom - measuredHeight, measuredWidth + max, rawContentBottom);
            return;
        }
        if (!this.w) {
            int menuShiftX = this.d.getMenuShiftX() + ((int) rectF.right);
            int rawContentTop = getRawContentTop();
            if (rawContentTop + measuredHeight > this.q0) {
                rawContentTop = Math.max(Math.min(rawContentTop, this.p0), this.q0 - measuredHeight);
            }
            int max2 = Math.max(cn.M(8.0f), menuShiftX - measuredWidth);
            this.f.layout(max2, rawContentTop, measuredWidth + max2, measuredHeight + rawContentTop);
            return;
        }
        if (!this.x) {
            this.x = true;
            int rawContentTop2 = getRawContentTop();
            if (rawContentTop2 + measuredHeight > this.q0) {
                rawContentTop2 = Math.max(Math.min(rawContentTop2, this.p0), this.q0 - measuredHeight);
            }
            this.H = rawContentTop2;
            this.y = (int) Math.max(cn.M(8.0f), Math.min(yz6.y(8.0f, getWidth(), measuredWidth), rectF.centerX() - (measuredWidth / 2.0f)));
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = this.f;
        int i5 = this.y;
        int i6 = this.H;
        actionBarPopupWindow$ActionBarPopupWindowLayout2.layout(i5, i6, measuredWidth + i5, measuredHeight + i6);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout;
        int M;
        int min;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        if (this.d == null || (actionBarPopupWindow$ActionBarPopupWindowLayout = this.f) == null || actionBarPopupWindow$ActionBarPopupWindowLayout.getParent() != this) {
            return;
        }
        b();
        View rootView = getRootView();
        WeakHashMap weakHashMap = m4d.a;
        rqd a = f4d.a(this);
        if (rootView == null || a == null) {
            this.p0 = cn.M(8.0f);
            M = (size2 - cn.M(16.0f)) - cn.n;
            this.q0 = M;
        } else {
            oqd oqdVar = a.a;
            int[] iArr = this.r0;
            getLocationInWindow(iArr);
            int i3 = oqdVar.f(1).b;
            int i4 = oqdVar.f(10).d;
            this.p0 = cn.M(8.0f) + Math.max(0, i3 - iArr[1]);
            M = Math.min(size2, (rootView.getHeight() - i4) - iArr[1]) - cn.M(16.0f);
            this.q0 = M;
        }
        if (this.s) {
            M = Math.max(M, getRawContentBottom());
            min = this.p0;
        } else {
            min = Math.min(getRawContentTop(), this.p0);
        }
        int i5 = M - min;
        int menuMaxHeight = this.d.getMenuMaxHeight();
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = this.f;
        int g = j19.g(16.0f, size, TLObject.FLAG_31);
        int M2 = cn.M(48.0f);
        if (menuMaxHeight > 0) {
            i5 = Math.min(menuMaxHeight, i5);
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout2.measure(g, View.MeasureSpec.makeMeasureSpec(Math.max(M2, i5), TLObject.FLAG_31));
    }

    public void setOnClosed(Runnable runnable) {
        this.R = runnable;
    }

    public void setOnShownChanged(kyc kycVar) {
        this.S = kycVar;
    }
}
