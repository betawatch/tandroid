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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class hva extends FrameLayout {
    public int E;
    public final Paint F;
    public final Paint G;
    public final Paint H;
    public boolean I;
    public boolean J;
    public boolean K;
    public float L;
    public boolean M;
    public long N;
    public Runnable O;
    public qmc P;
    public boolean Q;
    public long R;
    public float S;
    public float T;
    public float U;
    public float V;
    public boolean W;
    public float a;
    public final qo a0;
    public xr8 b;
    public final RectF b0;
    public final o89 c;
    public final RectF c0;
    public q87 d;
    public final RectF d0;
    public t7 e;
    public final RectF e0;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout f;
    public final RectF f0;
    public final float[] g0;
    public rm0 h;
    private final Path h0;
    public final ArrayList i0;
    public float j0;
    public float k0;
    public float l0;
    public int m0;
    public q87 n;
    public int n0;
    public final int[] o0;
    public final float[] p0;
    public final RectF q0;
    public final WeakHashMap r;
    public boolean s;
    public boolean w;
    public boolean x;
    public int y;

    public hva(Context context) {
        super(context);
        this.a = 1.0f;
        this.c = new o89((Object) this, (byte) 11);
        this.r = new WeakHashMap();
        this.F = new Paint(1);
        this.G = new Paint(1);
        Paint paint = new Paint();
        this.H = paint;
        this.a0 = new qo((int[]) null);
        this.b0 = new RectF();
        this.c0 = new RectF();
        this.d0 = new RectF();
        this.e0 = new RectF();
        this.f0 = new RectF();
        this.g0 = new float[8];
        this.h0 = new Path();
        this.i0 = new ArrayList();
        this.o0 = new int[2];
        this.p0 = new float[2];
        this.q0 = new RectF();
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
        int i = (int) this.b0.bottom;
        this.d.getClass();
        return this.d.getMenuExtraBelow() + i;
    }

    private int getRawContentTop() {
        int menuShiftY = this.d.getMenuShiftY() + ((int) this.b0.top);
        return Math.max(Math.min(menuShiftY, 0), menuShiftY - this.d.getMenuRise());
    }

    public static float h(float f, float f2, float f3) {
        float l = Utilities.l((f3 - f) / (f2 - f));
        return c4c.z(l, 2.0f, 3.0f, l * l);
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
        if (this.W == z) {
            return;
        }
        this.W = z;
        qo qoVar = this.a0;
        if (z) {
            qoVar.d();
        } else {
            qoVar.e();
        }
    }

    public final void a(boolean z) {
        if (this.I) {
            this.I = false;
            if (z && isAttachedToWindow() && isLaidOut()) {
                j();
                return;
            }
        } else if (!this.W) {
            return;
        }
        c();
    }

    public final void b() {
        q87 q87Var = this.d;
        if (q87Var == null) {
            return;
        }
        t7 t7Var = this.e;
        RectF rectF = this.b0;
        boolean c = q87Var.c(t7Var, rectF);
        this.J = c;
        this.K = c && this.d.j(this.e);
        View menuHostView = this.d.getMenuHostView();
        RectF rectF2 = this.q0;
        boolean c2 = ysc.c(menuHostView, this, rectF2);
        float[] fArr = this.p0;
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
        rm0 rm0Var = this.h;
        if (rm0Var != null) {
            rm0Var.a.setEmpty();
        }
        setAnimating(false);
        this.I = false;
        this.x = false;
        this.V = 0.0f;
        this.U = 0.0f;
        this.T = 0.0f;
        clearFocus();
        setVisibility(8);
        int i = 0;
        while (true) {
            arrayList = this.i0;
            if (i >= arrayList.size()) {
                break;
            }
            gva gvaVar = (gva) arrayList.get(i);
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = gvaVar.a;
            actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(gvaVar.b);
            Drawable drawable = gvaVar.c;
            actionBarPopupWindow$ActionBarPopupWindowLayout.setBackgroundDrawable(drawable);
            if (drawable != null) {
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackgroundColor(gvaVar.d);
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.setPadding(gvaVar.e, gvaVar.f, gvaVar.g, gvaVar.h);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setEdgeRowsInset(0);
            i++;
        }
        arrayList.clear();
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = this.f;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout2 != null && actionBarPopupWindow$ActionBarPopupWindowLayout2.getSwipeBack() != null) {
            this.f.getSwipeBack().setForegroundOnGlass(false);
        }
        t7 t7Var = this.e;
        q87 q87Var = this.d;
        this.e = null;
        this.d = null;
        if (q87Var != null) {
            q87Var.b(null, null);
        }
        if (t7Var != null) {
            t7Var.getIconView().setAlpha(1.0f);
            q7 q7Var = t7Var.R;
            if (q7Var != null) {
                q7Var.m();
            }
        }
        if (this.Q) {
            this.Q = false;
            qmc qmcVar = this.P;
            if (qmcVar != null) {
                qmcVar.a(Boolean.FALSE);
            }
        }
        Runnable runnable = this.O;
        if (runnable != null) {
            this.O = null;
            runnable.run();
        }
    }

    public final boolean d(t7 t7Var) {
        if (this.e == t7Var) {
            return this.I || this.W;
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
        q87 q87Var;
        rm0 rm0Var;
        if (this.d == null || this.f == null) {
            return;
        }
        if (this.W) {
            long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            if (this.R == 0) {
                this.R = currentAnimationTimeMillis;
            }
            float animatorDurationScale = getAnimatorDurationScale();
            float f8 = animatorDurationScale <= 0.0f ? 10.0f : ((currentAnimationTimeMillis - this.R) / 1000.0f) / animatorDurationScale;
            float f9 = this.S;
            if (this.I) {
                this.V = 0.0f;
                this.T = f8 > 0.7f ? 1.0f : ((1.0f - f9) * ((float) i(f8, 0.78d, 0.3d))) + f9;
                this.U = f8 > 0.7f ? 1.0f : ((1.0f - f9) * ((float) i(f8 - 0.02d, 0.8d, 0.34d))) + f9;
                if (f8 > 0.7f) {
                    setAnimating(false);
                }
            } else {
                float l2 = Utilities.l(f8 / 0.2f);
                float l3 = Utilities.l(f8 / 0.17f);
                this.T = (1.0f - ((3.0f - (l3 * 2.0f)) * (l3 * l3))) * f9;
                this.U = (1.0f - ((3.0f - (l2 * 2.0f)) * (l2 * l2))) * f9;
                float f10 = f8 - 0.2f;
                this.V = (f10 <= 0.0f || !this.K) ? 0.0f : f9 * 0.07f * ((float) Math.exp((-f10) / 0.11f)) * ((float) Math.sin((f10 * 6.283185307179586d) / 0.17000000178813934d));
                if (!this.K ? f10 >= 0.0f : f10 > 0.45f) {
                    this.V = 0.0f;
                    post(new ky0(this, (byte) 3));
                }
            }
            float f11 = this.l0;
            float f12 = f11 == 0.0f ? 0.0f : f8 - f11;
            if (f12 > 0.001f) {
                this.k0 = (this.U - this.j0) / f12;
            } else if (f11 == 0.0f) {
                this.k0 = 0.0f;
            }
            this.j0 = this.U;
            this.l0 = Math.max(f8, 1.0E-4f);
        }
        b();
        float backScaleX = this.f.getBackScaleX() * this.f.getMeasuredWidth();
        float backScaleY = this.f.getBackScaleY() * this.f.getMeasuredHeight();
        xr8 swipeBack = this.f.getSwipeBack();
        RectF rectF2 = this.c0;
        if (swipeBack == null || !(swipeBack.R || this.f.c)) {
            rectF2.set(this.f.getLeft(), this.f.getTop(), this.f.getLeft() + backScaleX, this.f.getTop() + backScaleY);
        } else {
            rectF2.set(this.f.getRight() - backScaleX, this.f.getTop(), this.f.getRight(), this.f.getTop() + backScaleY);
        }
        float f13 = this.T;
        float f14 = this.U;
        float l4 = Utilities.l(Math.max(f13, f14));
        RectF rectF3 = this.b0;
        float U1 = bm.U1(rectF3.left, rectF2.left, f13);
        float U12 = bm.U1(rectF3.top, rectF2.top, f14);
        float U13 = bm.U1(rectF3.right, rectF2.right, f13);
        float U14 = bm.U1(rectF3.bottom, rectF2.bottom, f14);
        RectF rectF4 = this.d0;
        rectF4.set(U1, U12, U13, U14);
        if (this.V != 0.0f) {
            float centerX = rectF4.centerX();
            float centerY = rectF4.centerY();
            float f15 = c4c.f(this.V, 0.5f, 1.0f, rectF4.width() / 2.0f);
            float height = (1.0f - this.V) * (rectF4.height() / 2.0f);
            rectF4.set(centerX - f15, centerY - height, centerX + f15, centerY + height);
        }
        float min = Math.min(Math.min(rectF4.height(), rectF4.width()) / 2.0f, bm.U1(rectF3.height() / 2.0f, bm.M(22.0f), Utilities.l(f14)));
        float l5 = this.s ? Utilities.l(this.k0 / 9.0f) * bm.M(5.0f) * 0.75f : 0.0f;
        float f16 = min + l5;
        float[] fArr2 = this.g0;
        fArr2[3] = f16;
        fArr2[2] = f16;
        fArr2[1] = f16;
        fArr2[0] = f16;
        fArr2[7] = min;
        fArr2[6] = min;
        fArr2[5] = min;
        fArr2[4] = min;
        float f17 = rectF4.left;
        float f18 = rectF4.top - l5;
        float f19 = rectF4.right;
        float f20 = rectF4.bottom;
        RectF rectF5 = this.f0;
        rectF5.set(f17, f18, f19, f20);
        q87 q87Var2 = this.d;
        int menuDimAlpha = (q87Var2 == null || q87Var2.getMenuDimAlpha() < 0) ? 26 : this.d.getMenuDimAlpha();
        Paint paint = this.H;
        paint.setAlpha((int) (menuDimAlpha * l4));
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        int M = bm.M(6.0f);
        boolean z2 = this.K && this.d.e() && this.d.l();
        float l6 = (this.K && this.d.e() && !z2) ? 1.0f : Utilities.l(l4 / 0.25f);
        float f21 = this.L;
        boolean z3 = (!z2 || (rm0Var = this.h) == null || rm0Var.e()) ? false : true;
        if (z3) {
            l6 = l6 > 0.0f ? 0.005882353f : 0.0f;
            this.L = 0.0f;
            f = 0.0f;
        } else {
            this.L = l6;
            f = l6;
        }
        if (f != f21) {
            this.d.getMenuHostView().invalidate();
        }
        rm0 rm0Var2 = this.h;
        RectF rectF6 = this.e0;
        if (rm0Var2 != null) {
            float l7 = this.K ? Utilities.l(l4) : 1.0f;
            this.a = l7;
            this.d.setMenuGlassFrostedProgress(l7);
            this.h.updateColors();
            rm0 rm0Var3 = this.h;
            float k = k(this.d.getButtonsGlassColorProvider(), true);
            f2 = 0.0f;
            o89 o89Var = this.c;
            c = 1;
            float U15 = bm.U1(k, k(o89Var, true), this.a);
            float U16 = bm.U1(k(this.d.getButtonsGlassColorProvider(), false), k(o89Var, false), this.a);
            qm0 qm0Var = rm0Var3.T;
            qm0Var.i = U15;
            qm0Var.j = U16;
            rm0Var3.R = null;
            rm0 rm0Var4 = this.h;
            if (l5 > 0.0f) {
                rm0Var4.u(f16, f16, min, min, false);
            } else {
                rm0Var4.s(min);
            }
            this.h.setBounds(Math.round(rectF5.left) - M, Math.round(rectF5.top) - M, Math.round(rectF5.right) + M, Math.round(rectF5.bottom) + M);
            rectF6.set(this.f.getLeft(), this.f.getTop(), this.f.getRight(), this.f.getBottom());
            rectF = rectF3;
            rectF6.union(rectF);
            float max = (Math.max(rectF6.width(), rectF6.height()) * 0.04f) + bm.M(4.0f);
            this.h.a.set((int) Math.floor(rectF6.left - max), (int) Math.floor(rectF6.top - max), (int) Math.ceil(rectF6.right + max), (int) Math.ceil(rectF6.bottom + max));
            this.h.setAlpha((int) (255.0f * l6));
            this.h.draw(canvas);
            fArr = fArr2;
        } else {
            float f22 = l6;
            c = 1;
            f2 = 0.0f;
            rectF = rectF3;
            int u0 = vxb.u0(vxb.A8, this.d.getMenuResourcesProvider());
            Paint paint2 = this.F;
            paint2.setColor(u0);
            paint2.setAlpha((int) (paint2.getAlpha() * f22));
            this.h0.rewind();
            fArr = fArr2;
            this.h0.addRoundRect(rectF5, fArr, Path.Direction.CW);
            canvas.drawPath(this.h0, paint2);
        }
        int menuAnchorTint = this.J ? this.d.getMenuAnchorTint() : 0;
        if (menuAnchorTint != 0 && l4 < 1.0f) {
            Paint paint3 = this.G;
            paint3.setColor(menuAnchorTint);
            paint3.setAlpha((int) ((1.0f - l4) * Color.alpha(menuAnchorTint)));
            this.h0.rewind();
            this.h0.addRoundRect(rectF5, fArr, Path.Direction.CW);
            canvas.drawPath(this.h0, paint3);
        }
        canvas.save();
        this.h0.rewind();
        this.h0.addRoundRect(rectF5, fArr, Path.Direction.CW);
        canvas.clipPath(this.h0);
        if (this.J && (q87Var = this.d) != null && q87Var.h()) {
            float abs = Math.abs(rectF2.width() - rectF.width());
            float abs2 = Math.abs(rectF2.height() - rectF.height());
            float f23 = abs + abs2;
            if (f23 >= 1.0f) {
                f3 = Utilities.l(((abs2 * f14) + (abs * f13)) / f23);
                char c3 = (this.J || !this.d.h()) ? (char) 0 : c;
                float f24 = c3 == 0 ? 0.5f : 0.3f;
                l = 1.0f - Utilities.l(f3 / (!this.I ? f24 : c3 != 0 ? 0.45f : 0.7f));
                View menuView = !this.J ? this.d.getMenuView() : this.e.getIconView();
                if (l > 0.004f || menuView == null) {
                    f4 = 0.004f;
                    f5 = 0.25f;
                    f6 = 0.15f;
                } else {
                    RectF rectF7 = this.q0;
                    boolean c4 = ysc.c(menuView, this, rectF7);
                    f4 = 0.004f;
                    float[] fArr3 = this.p0;
                    if (c4) {
                        c2 = 0;
                        fArr3[0] = rectF7.left;
                        fArr3[c] = rectF7.top;
                    } else {
                        c2 = 0;
                        fArr3[c] = f2;
                        fArr3[0] = f2;
                    }
                    float f25 = fArr3[c2];
                    f6 = 0.15f;
                    rectF6.set(f25, fArr3[c], menuView.getWidth() + f25, fArr3[c] + menuView.getHeight());
                    float l8 = 1.0f - (Utilities.l(f3 / f24) * 0.15f);
                    f5 = 0.25f;
                    g(canvas, rectF6.left, rectF6.top, rectF6.right, rectF6.bottom, l);
                    float f26 = this.V;
                    canvas.scale(c4c.f(f26, 0.5f, 1.0f, l8), (1.0f - f26) * l8, rectF6.centerX(), rectF6.centerY());
                    canvas.translate(rectF6.left, rectF6.top);
                    menuView.draw(canvas);
                    canvas.restore();
                }
                z = this.s;
                boolean z4 = this.I;
                if (z) {
                    h = z4 ? c3 != 0 ? h(0.4f, 0.85f, f3) : h(f5, 0.75f, f3) : h(0.5f, 0.95f, f3);
                } else {
                    if (!z4) {
                        f7 = h(0.6f, 1.0f, l4);
                        if (f7 > f4) {
                            if (this.s) {
                                float centerX2 = rectF4.centerX() - rectF2.centerX();
                                float f27 = rectF4.top - rectF2.top;
                                if (Math.abs(this.k0) < 0.6f) {
                                    centerX2 = Math.round(centerX2);
                                    f27 = Math.round(f27);
                                }
                                g(canvas, rectF5.left, rectF5.top, rectF5.right, rectF5.bottom, f7);
                                canvas.translate(centerX2, f27);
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
                        if (!this.W || (z3 && this.I)) {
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
                if (this.W) {
                }
                invalidate();
            }
        }
        f3 = l4;
        if (this.J) {
        }
        if (c3 == 0) {
        }
        l = 1.0f - Utilities.l(f3 / (!this.I ? f24 : c3 != 0 ? 0.45f : 0.7f));
        View menuView2 = !this.J ? this.d.getMenuView() : this.e.getIconView();
        if (l > 0.004f) {
        }
        f4 = 0.004f;
        f5 = 0.25f;
        f6 = 0.15f;
        z = this.s;
        boolean z42 = this.I;
        if (z) {
        }
        f7 = h;
        if (f7 > f4) {
        }
        canvas.restore();
        if (this.W) {
        }
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!this.I || keyEvent.getAction() != 1 || keyEvent.getRepeatCount() != 0 || (keyEvent.getKeyCode() != 82 && keyEvent.getKeyCode() != 4)) {
            return super.dispatchKeyEvent(keyEvent);
        }
        a(true);
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0031, code lost:
    
        if (r7.b0.contains(r8.getX(), r8.getY()) == false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0043, code lost:
    
        r1 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0044, code lost:
    
        r7.M = r1;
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
    
        if (r7.c0.contains(r8.getX(), r8.getY()) == false) goto L16;
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z = false;
        if (!this.I) {
            return false;
        }
        if (motionEvent.getActionMasked() == 0) {
            ViewParent parent = getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            if (SystemClock.uptimeMillis() - this.N < 300) {
            }
        }
        if (this.M) {
            return true;
        }
        super.dispatchTouchEvent(motionEvent);
        return true;
    }

    public final boolean e(q87 q87Var) {
        if (this.d == q87Var && this.e == null) {
            return this.I || this.W;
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
    public final void f(q87 q87Var, t7 t7Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        ViewParent parent;
        View findFocus;
        if (this.I && this.d == q87Var && this.e == t7Var) {
            return;
        }
        q87 q87Var2 = this.d;
        if (q87Var2 != null && (q87Var2 != q87Var || this.e != t7Var)) {
            c();
        }
        this.d = q87Var;
        this.e = t7Var;
        this.s = q87Var.i();
        this.w = q87Var.a() || q87Var.f(t7Var);
        this.x = false;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = this.f;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout2 != actionBarPopupWindow$ActionBarPopupWindowLayout) {
            if (actionBarPopupWindow$ActionBarPopupWindowLayout2 != null) {
                bm.E2(actionBarPopupWindow$ActionBarPopupWindowLayout2);
            }
            this.f = actionBarPopupWindow$ActionBarPopupWindowLayout;
        }
        l(actionBarPopupWindow$ActionBarPopupWindowLayout, bm.M(5.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationX(0.0f);
        actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY(0.0f);
        actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(1.0f);
        xyb.c0(actionBarPopupWindow$ActionBarPopupWindowLayout, false);
        q06.X(actionBarPopupWindow$ActionBarPopupWindowLayout, vxb.p1(0.06f, vxb.u0(vxb.y8, this.d.getMenuResourcesProvider())));
        actionBarPopupWindow$ActionBarPopupWindowLayout.f();
        xr8 swipeBack = actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack();
        if (swipeBack != null) {
            swipeBack.b(false);
            swipeBack.setForegroundOnGlass(true);
            if (this.b != swipeBack) {
                this.b = swipeBack;
                swipeBack.y.add(new yf2(this, (byte) 1));
            }
            for (int i = 1; i < swipeBack.getChildCount(); i++) {
                if (swipeBack.getChildAt(i) instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout3 = (ActionBarPopupWindow$ActionBarPopupWindowLayout) swipeBack.getChildAt(i);
                    l(actionBarPopupWindow$ActionBarPopupWindowLayout3, bm.M(5.0f));
                    xyb.c0(actionBarPopupWindow$ActionBarPopupWindowLayout3, false);
                    q06.X(actionBarPopupWindow$ActionBarPopupWindowLayout3, vxb.p1(0.06f, vxb.u0(vxb.y8, this.d.getMenuResourcesProvider())));
                }
            }
        }
        ScrollView scrollView = actionBarPopupWindow$ActionBarPopupWindowLayout.L;
        if (scrollView != null) {
            scrollView.scrollTo(0, 0);
        }
        if (actionBarPopupWindow$ActionBarPopupWindowLayout.getParent() != this) {
            bm.E2(actionBarPopupWindow$ActionBarPopupWindowLayout);
            addView(actionBarPopupWindow$ActionBarPopupWindowLayout, new FrameLayout.LayoutParams(-2, -2));
        }
        rm0 rm0Var = this.h;
        if (rm0Var != null) {
            if (this.n != q87Var) {
                rm0Var.a.setEmpty();
                this.h.setBounds(0, 0, 0, 0);
            }
            parent = getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).bringChildToFront(this);
            }
            setVisibility(0);
            this.I = true;
            this.N = SystemClock.uptimeMillis();
            if (!this.Q) {
                this.Q = true;
                qmc qmcVar = this.P;
                if (qmcVar != null) {
                    qmcVar.a(Boolean.TRUE);
                }
            }
            j();
            q87Var.b(this, t7Var);
            b();
            if (!this.J && t7Var != null) {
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
        rm0 rm0Var2 = (rm0) weakHashMap.get(q87Var);
        this.h = rm0Var2;
        if (rm0Var2 == null) {
            rm0 k = q87Var.k(this);
            this.h = k;
            if (k != null) {
                k.q(this.c);
                weakHashMap.put(q87Var, this.h);
            }
        }
        this.n = q87Var;
        parent = getParent();
        if (parent instanceof ViewGroup) {
        }
        setVisibility(0);
        this.I = true;
        this.N = SystemClock.uptimeMillis();
        if (!this.Q) {
        }
        j();
        q87Var.b(this, t7Var);
        b();
        if (!this.J) {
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
        return this.L;
    }

    public t7 getItem() {
        return this.e;
    }

    public final void j() {
        this.S = Math.max(this.T, this.U);
        this.j0 = this.U;
        this.l0 = 0.0f;
        this.R = 0L;
        setAnimating(true);
        invalidate();
    }

    public final float k(jm0 jm0Var, boolean z) {
        if (jm0Var == this.c) {
            q87 q87Var = this.d;
            jm0Var = q87Var != null ? q87Var.getMenuGlassColorProvider() : null;
        }
        if (!(jm0Var instanceof um0)) {
            return bm.O(z ? 1.0f : 0.6666667f);
        }
        um0 um0Var = (um0) jm0Var;
        return z ? um0Var.i0() : um0Var.O();
    }

    public final void l(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.i0;
            if (i2 >= arrayList.size()) {
                arrayList.add(new gva(actionBarPopupWindow$ActionBarPopupWindowLayout));
                break;
            } else if (((gva) arrayList.get(i2)).a == actionBarPopupWindow$ActionBarPopupWindowLayout) {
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
        if (this.I || this.W) {
            c();
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout;
        if (this.d == null || (actionBarPopupWindow$ActionBarPopupWindowLayout = this.f) == null || actionBarPopupWindow$ActionBarPopupWindowLayout.getParent() != this) {
            return;
        }
        b();
        int measuredWidth = this.f.getMeasuredWidth();
        int measuredHeight = this.f.getMeasuredHeight();
        boolean z2 = this.s;
        RectF rectF = this.b0;
        if (z2) {
            this.d.getClass();
            int max = (int) Math.max(bm.M(8.0f), Math.min(a37.x(8.0f, getWidth(), measuredWidth), rectF.centerX() - (measuredWidth / 2.0f)));
            int rawContentBottom = getRawContentBottom();
            if (rawContentBottom - measuredHeight < this.m0) {
                rawContentBottom = Math.min(Math.max(rawContentBottom, this.n0), this.m0 + measuredHeight);
            }
            this.f.layout(max, rawContentBottom - measuredHeight, measuredWidth + max, rawContentBottom);
            return;
        }
        if (!this.w) {
            int menuShiftX = this.d.getMenuShiftX() + ((int) rectF.right);
            int rawContentTop = getRawContentTop();
            if (rawContentTop + measuredHeight > this.n0) {
                rawContentTop = Math.max(Math.min(rawContentTop, this.m0), this.n0 - measuredHeight);
            }
            int max2 = Math.max(bm.M(8.0f), menuShiftX - measuredWidth);
            this.f.layout(max2, rawContentTop, measuredWidth + max2, measuredHeight + rawContentTop);
            return;
        }
        if (!this.x) {
            this.x = true;
            int rawContentTop2 = getRawContentTop();
            if (rawContentTop2 + measuredHeight > this.n0) {
                rawContentTop2 = Math.max(Math.min(rawContentTop2, this.m0), this.n0 - measuredHeight);
            }
            this.E = rawContentTop2;
            this.y = (int) Math.max(bm.M(8.0f), Math.min(a37.x(8.0f, getWidth(), measuredWidth), rectF.centerX() - (measuredWidth / 2.0f)));
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = this.f;
        int i5 = this.y;
        int i6 = this.E;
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
        WeakHashMap weakHashMap = jrc.a;
        edd a = crc.a(this);
        if (rootView == null || a == null) {
            this.m0 = bm.M(8.0f);
            M = (size2 - bm.M(16.0f)) - bm.n;
            this.n0 = M;
        } else {
            bdd bddVar = a.a;
            int[] iArr = this.o0;
            getLocationInWindow(iArr);
            int i3 = bddVar.f(1).b;
            int i4 = bddVar.f(10).d;
            this.m0 = bm.M(8.0f) + Math.max(0, i3 - iArr[1]);
            M = Math.min(size2, (rootView.getHeight() - i4) - iArr[1]) - bm.M(16.0f);
            this.n0 = M;
        }
        if (this.s) {
            M = Math.max(M, getRawContentBottom());
            min = this.m0;
        } else {
            min = Math.min(getRawContentTop(), this.m0);
        }
        int i5 = M - min;
        int menuMaxHeight = this.d.getMenuMaxHeight();
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = this.f;
        int f = zs8.f(16.0f, size, TLObject.FLAG_31);
        int M2 = bm.M(48.0f);
        if (menuMaxHeight > 0) {
            i5 = Math.min(menuMaxHeight, i5);
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout2.measure(f, View.MeasureSpec.makeMeasureSpec(Math.max(M2, i5), TLObject.FLAG_31));
    }

    public void setOnClosed(Runnable runnable) {
        this.O = runnable;
    }

    public void setOnShownChanged(qmc qmcVar) {
        this.P = qmcVar;
    }
}
