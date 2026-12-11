package org.telegram.ui.Components;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.shapes.RectShape;
import android.os.Build;
import android.os.Looper;
import android.os.SystemClock;
import android.text.Editable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public class EditTextBoldCursor extends mw3 {
    public static Field F1;
    public static Field G1;
    public static Field H1;
    public static boolean I1;
    public static Method J1;
    public static Class K1;
    public static Field L1;
    public static Method M1;
    public boolean A0;
    public boolean A1;
    public float B0;
    public Paint B1;
    public long C0;
    public LinearGradient C1;
    public boolean D0;
    public Matrix D1;
    public boolean E0;
    public int E1;
    public float F0;
    public boolean G0;
    public boolean H0;
    public boolean I0;
    public int J0;
    public int K0;
    public int L0;
    public float M0;
    public boolean N0;
    public float O0;
    public long P0;
    public float Q0;
    public float R0;
    public boolean S0;
    public boolean T0;
    public boolean U0;
    public boolean V0;
    public AnimatorSet W0;
    public float X0;
    public tp4 Y0;
    public jo4 Z0;
    public md a1;
    public Object b0;
    public View b1;
    public final GradientDrawable c0;
    public View c1;
    public qmb d0;
    public int d1;
    public float e0;
    public boolean e1;
    public final dn f0;
    public final aw3 f1;
    public final Paint g0;
    public final ArrayList g1;
    public final Paint h0;
    public boolean h1;
    public final TextPaint i0;
    public int i1;
    public int j0;
    public final Rect j1;
    public int k0;
    public int k1;
    public int l0;
    public int l1;
    public int m0;
    public LinearGradient m1;
    public float n0;
    public ny n1;
    public final Rect o0;
    public boolean o1;
    public StaticLayout p0;
    public float p1;
    public float q0;
    public float q1;
    public boolean r0;
    public long r1;
    public boolean s0;
    public Rect s1;
    public c t0;
    public tm0 t1;
    public zv3 u0;
    public Drawable u1;
    public zv3 v0;
    public Drawable v1;
    public CharSequence w0;
    public Drawable w1;
    public CharSequence x0;
    public PorterDuffColorFilter x1;
    public int y0;
    public int y1;
    public int z0;
    public Runnable z1;

    public EditTextBoldCursor(Context context) {
        super(context);
        this.f0 = new dn(this, (byte) 1);
        this.o0 = new Rect();
        this.A0 = true;
        this.B0 = 1.0f;
        this.D0 = true;
        this.E0 = false;
        this.F0 = 2.0f;
        this.I0 = false;
        this.N0 = false;
        this.O0 = 0.0f;
        this.Q0 = 0.0f;
        this.R0 = 0.0f;
        this.U0 = true;
        this.g1 = new ArrayList();
        this.h1 = false;
        this.j1 = new Rect();
        this.k1 = -1;
        this.p1 = Float.NaN;
        int i = Build.VERSION.SDK_INT;
        if (i >= 26) {
            setImportantForAutofill(2);
        }
        this.g0 = new Paint();
        this.h0 = new Paint();
        TextPaint textPaint = new TextPaint(1);
        this.i0 = textPaint;
        textPaint.setTextSize(am.M(11.0f));
        if (i >= 26) {
            setImportantForAutofill(2);
        }
        if (i >= 29) {
            aw3 aw3Var = new aw3(this);
            this.f1 = aw3Var;
            aw3Var.setShape(new RectShape());
            this.c0 = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{-11230757, -11230757});
            setTextCursorDrawable(this.f1);
        }
        try {
            if (!I1 && H1 == null) {
                I1 = true;
                Field declaredField = View.class.getDeclaredField("mScrollY");
                H1 = declaredField;
                declaredField.setAccessible(true);
            }
        } catch (Throwable unused) {
        }
        try {
            if (K1 == null) {
                Field declaredField2 = TextView.class.getDeclaredField("mEditor");
                F1 = declaredField2;
                declaredField2.setAccessible(true);
                Class<?> cls = Class.forName("android.widget.Editor");
                K1 = cls;
                try {
                    Field declaredField3 = cls.getDeclaredField("mShowCursor");
                    G1 = declaredField3;
                    declaredField3.setAccessible(true);
                } catch (Exception unused2) {
                }
                try {
                    Method declaredMethod = K1.getDeclaredMethod("invalidateTextDisplayList", null);
                    M1 = declaredMethod;
                    declaredMethod.setAccessible(true);
                } catch (Exception unused3) {
                }
                Method declaredMethod2 = TextView.class.getDeclaredMethod("getVerticalOffset", Boolean.TYPE);
                J1 = declaredMethod2;
                declaredMethod2.setAccessible(true);
            }
        } catch (Throwable th) {
            lf4.g(th, true);
        }
        if (this.f1 == null) {
            try {
                GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{-11230757, -11230757});
                this.c0 = gradientDrawable;
                if (Build.VERSION.SDK_INT >= 29) {
                    setTextCursorDrawable(gradientDrawable);
                }
                this.b0 = F1.get(this);
            } catch (Throwable unused4) {
            }
            try {
                if (L1 == null) {
                    Field declaredField4 = TextView.class.getDeclaredField("mCursorDrawableRes");
                    L1 = declaredField4;
                    declaredField4.setAccessible(true);
                }
                Field field = L1;
                if (field != null) {
                    field.set(this, Integer.valueOf(R.drawable.field_carret_empty));
                }
            } catch (Throwable unused5) {
            }
        }
        this.j0 = am.M(24.0f);
    }

    public final Drawable A(Drawable drawable, boolean z) {
        if (drawable != null) {
            if (z) {
                drawable = drawable.mutate();
            }
            PorterDuffColorFilter porterDuffColorFilter = this.x1;
            if (porterDuffColorFilter != null) {
                drawable.setColorFilter(porterDuffColorFilter);
            }
        }
        return drawable;
    }

    @Override // android.widget.TextView
    public final void addTextChangedListener(TextWatcher textWatcher) {
        this.g1.add(textWatcher);
        if (this.h1) {
            return;
        }
        super.addTextChangedListener(textWatcher);
    }

    public int getActionModeStyle() {
        return 1;
    }

    public int getActiveLineColor() {
        return this.K0;
    }

    @Override // android.widget.TextView, android.view.View
    public int getAutofillType() {
        return 0;
    }

    public int getCursorColor() {
        return this.i1;
    }

    public int getErrorLineColor() {
        return this.L0;
    }

    @Override // android.widget.TextView
    public int getExtendedPaddingBottom() {
        int i = this.l0;
        if (i == 0) {
            return super.getExtendedPaddingBottom();
        }
        this.l0 = i - 1;
        int i2 = this.m0;
        if (i2 != Integer.MAX_VALUE) {
            return -i2;
        }
        return 0;
    }

    @Override // android.widget.TextView
    public int getExtendedPaddingTop() {
        int i = this.k0;
        if (i == 0) {
            return super.getExtendedPaddingTop();
        }
        this.k0 = i - 1;
        return 0;
    }

    public int getHandlesColor() {
        return this.y1;
    }

    public float getHeaderAnimationProgress() {
        return this.X0;
    }

    public int getHeaderHintColor() {
        return this.z0;
    }

    public int getHintColor() {
        return this.y0;
    }

    public Layout getHintLayoutEx() {
        return this.p0;
    }

    public int getLineColor() {
        return this.J0;
    }

    @Override // android.widget.TextView
    public float getLineSpacingExtra() {
        return super.getLineSpacingExtra();
    }

    public float getLineY() {
        return this.M0;
    }

    public Runnable getOnPremiumMenuLockClickListener() {
        return this.z1;
    }

    public ewb getResourcesProvider() {
        return null;
    }

    @Override // android.widget.TextView
    public Drawable getTextCursorDrawable() {
        if (this.f1 != null) {
            return super.getTextCursorDrawable();
        }
        aw3 aw3Var = new aw3(this, new RectShape());
        aw3Var.getPaint().setColor(0);
        return aw3Var;
    }

    @Override // android.widget.TextView
    public Drawable getTextSelectHandle() {
        Drawable drawable = this.w1;
        if (drawable != null) {
            return drawable;
        }
        Drawable A = A(super.getTextSelectHandle(), true);
        this.w1 = A;
        return A;
    }

    @Override // android.widget.TextView
    public Drawable getTextSelectHandleLeft() {
        Drawable drawable = this.u1;
        if (drawable != null) {
            return drawable;
        }
        Drawable A = A(super.getTextSelectHandleLeft(), true);
        this.u1 = A;
        return A;
    }

    @Override // android.widget.TextView
    public Drawable getTextSelectHandleRight() {
        Drawable drawable = this.v1;
        if (drawable != null) {
            return drawable;
        }
        Drawable A = A(super.getTextSelectHandleRight(), true);
        this.v1 = A;
        return A;
    }

    public final void l(boolean z) {
        boolean z2 = this.T0 && (getText().length() > 0 || (this.U0 && isFocused()));
        if (this.V0 != z2) {
            AnimatorSet animatorSet = this.W0;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.W0 = null;
            }
            this.V0 = z2;
            if (z) {
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.W0 = animatorSet2;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(this, "headerAnimationProgress", z2 ? 1.0f : 0.0f));
                this.W0.setDuration(200L);
                this.W0.setInterpolator(r63.h);
                this.W0.start();
            } else {
                this.X0 = z2 ? 1.0f : 0.0f;
            }
            invalidate();
        }
    }

    public final void m() {
        tp4 tp4Var = this.Y0;
        if (tp4Var != null) {
            tp4Var.a.removeOnLayoutChangeListener(tp4Var.l);
            rp4 rp4Var = tp4Var.b;
            if (!rp4Var.F) {
                rp4Var.G = false;
                rp4Var.F = true;
                rp4Var.x.cancel();
                rp4Var.w.start();
                rp4Var.D.setEmpty();
            }
            this.Y0 = null;
        }
        if (this.a1 != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.a1);
            this.a1 = null;
        }
    }

    public void n(Canvas canvas, GradientDrawable gradientDrawable) {
        gradientDrawable.draw(canvas);
    }

    @Override // mw3, android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        try {
            super.onAttachedToWindow();
        } catch (Exception e) {
            lf4.g(e, true);
        }
        this.c1 = getRootView();
        if (Build.VERSION.SDK_INT < 29) {
            hj2.d().b(this.f0, 2);
        }
    }

    @Override // mw3, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.c1 = null;
        if (Build.VERSION.SDK_INT < 29) {
            hj2.d().f(this.f0);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(22:0|1|(6:145|(1:147)(2:268|(1:275)(1:274))|148|(5:152|(1:165)|156|(2:158|(1:160))(2:162|(1:164))|161)|166|(2:168|(2:189|(31:195|(1:197)(1:265)|198|(1:264)(1:202)|203|(3:205|(1:(1:262))(1:209)|210)(1:263)|211|(1:215)|216|(2:257|(1:259)(1:260))(4:220|(8:222|(1:224)|225|(1:227)|228|(5:230|(1:232)|233|(1:235)|236)(1:255)|237|(8:239|(1:241)|242|(1:244)|245|(1:247)|248|249))(1:256)|254|249)|250|(1:252)|253|7|(1:9)|10|11|12|(1:14)(1:143)|15|16|17|18|19|(2:23|24)|27|(5:108|109|(1:138)(2:113|(1:137)(1:117))|118|(2:121|(6:123|(4:125|126|(1:130)|131)|133|126|(2:128|130)|131)(6:134|(4:136|126|(0)|131)|133|126|(0)|131)))(2:29|(3:33|34|(6:36|(4:38|39|(1:43)|44)|46|39|(2:41|43)|44)(6:47|(4:49|39|(0)|44)|46|39|(0)|44)))|51|(21:55|(1:57)(2:98|(19:100|(1:60)|61|(2:63|(12:89|67|(1:69)(1:88)|70|(1:72)(1:87)|73|74|(1:76)|77|(1:79)|80|(3:82|(1:84)|85)(1:86))(12:65|67|(0)(0)|70|(0)(0)|73|74|(0)|77|(0)|80|(0)(0)))|91|(1:93)(1:97)|94|(1:96)|67|(0)(0)|70|(0)(0)|73|74|(0)|77|(0)|80|(0)(0))(1:101))|58|(0)|61|(0)|91|(0)(0)|94|(0)|67|(0)(0)|70|(0)(0)|73|74|(0)|77|(0)|80|(0)(0))|102|(2:104|105)(1:107)))(6:176|(2:178|(1:180)(1:187))(1:188)|181|(1:183)|184|(1:186))))(1:5)|6|7|(0)|10|11|12|(0)(0)|15|16|17|18|19|(3:21|23|24)|27|(0)(0)|51|(22:53|55|(0)(0)|58|(0)|61|(0)|91|(0)(0)|94|(0)|67|(0)(0)|70|(0)(0)|73|74|(0)|77|(0)|80|(0)(0))|102|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x03f6, code lost:
    
        r2 = o21.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x03e0, code lost:
    
        r4 = o21.a;
     */
    /* JADX WARN: Removed duplicated region for block: B:104:0x06dc  */
    /* JADX WARN: Removed duplicated region for block: B:107:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0417 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x04bc A[Catch: all -> 0x04e0, TryCatch #0 {all -> 0x04e0, blocks: (B:109:0x0417, B:111:0x041b, B:113:0x041f, B:115:0x0431, B:118:0x043f, B:121:0x0445, B:123:0x044c, B:125:0x0454, B:126:0x047a, B:128:0x04bc, B:130:0x04bf, B:131:0x04c4, B:134:0x0467, B:136:0x046f, B:138:0x043b), top: B:108:0x0417 }] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x03d9 A[Catch: Exception -> 0x03e0, TRY_LEAVE, TryCatch #1 {Exception -> 0x03e0, blocks: (B:12:0x03c5, B:14:0x03c9, B:143:0x03d9), top: B:11:0x03c5 }] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x03c9 A[Catch: Exception -> 0x03e0, TryCatch #1 {Exception -> 0x03e0, blocks: (B:12:0x03c5, B:14:0x03c9, B:143:0x03d9), top: B:11:0x03c5 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x04e4  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0563 A[Catch: all -> 0x0588, TryCatch #2 {all -> 0x0588, blocks: (B:34:0x04ec, B:36:0x04f3, B:38:0x04fb, B:39:0x0521, B:41:0x0563, B:43:0x0566, B:44:0x056b, B:47:0x050e, B:49:0x0516), top: B:33:0x04ec }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x05a2  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x05c3  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x05db  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x060c  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0629  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0653  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x066b  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x068e  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x06d6  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0634  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x060e  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x05f0  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0603  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x05f2  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x05af  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0390  */
    @Override // mw3, android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onDraw(Canvas canvas) {
        float d;
        Canvas canvas2;
        float f;
        float f2;
        Field field;
        aw3 aw3Var;
        boolean z;
        int totalPaddingTop;
        int i;
        float f3;
        Object obj;
        boolean z2;
        boolean isEmpty;
        boolean z3;
        float elapsedRealtime;
        int i2;
        float f4;
        int totalPaddingTop2;
        int i3;
        float f5;
        int i4;
        Field field2;
        if (length() == 0 || this.T0) {
            ny nyVar = this.n1;
            if (nyVar == null) {
                canvas2 = canvas;
                d = 0.0f;
            } else {
                d = ((fn) nyVar.d).d(nyVar.b);
                if (d <= 0.0f || (!this.A0 && this.B0 == 0.0f)) {
                    canvas2 = canvas;
                } else {
                    this.n1.d(canvas, getPaddingLeft(), getMeasuredWidth() - getPaddingRight(), ((getMeasuredHeight() + getPaddingTop()) - getPaddingBottom()) / 2.0f, getPaint().getTextSize(), this.y0, this.m1, (int) (Color.alpha(r7) * this.B0));
                    canvas2 = canvas;
                }
            }
            boolean z4 = this.A0;
            float f6 = this.B0;
            if (!z4 ? f6 != 0.0f : f6 != 1.0f) {
                long currentTimeMillis = System.currentTimeMillis();
                long j = currentTimeMillis - this.C0;
                if (j < 0 || j > 17) {
                    j = 17;
                }
                this.C0 = currentTimeMillis;
                boolean z5 = this.A0;
                float f7 = this.B0;
                if (z5) {
                    float f8 = (j / 150.0f) + f7;
                    this.B0 = f8;
                    if (f8 > 1.0f) {
                        this.B0 = 1.0f;
                    }
                } else {
                    float f9 = f7 - (j / 150.0f);
                    this.B0 = f9;
                    if (f9 < 0.0f) {
                        this.B0 = 0.0f;
                    }
                }
                invalidate();
            }
            float f10 = (1.0f - d) * this.B0;
            if (f10 > 0.0f) {
                zv3 zv3Var = this.u0;
                if (zv3Var != null && !TextUtils.isEmpty(zv3Var.i) && (this.A0 || this.B0 != 0.0f)) {
                    zv3 zv3Var2 = this.v0;
                    zv3 zv3Var3 = this.u0;
                    if (zv3Var2 == null) {
                        zv3Var3.O = 0.0f;
                        zv3Var3.invalidateSelf();
                    } else if (this.v0.c() + zv3Var3.c() < getMeasuredWidth()) {
                        canvas2.save();
                        canvas2.translate(this.u0.c() + (this.v0.c() - getMeasuredWidth()), 0.0f);
                        this.v0.C = (int) (Color.alpha(this.y0) * f10);
                        this.v0.draw(canvas2);
                        canvas2.restore();
                        zv3 zv3Var4 = this.u0;
                        zv3Var4.O = 0.0f;
                        zv3Var4.invalidateSelf();
                    } else {
                        canvas2.save();
                        canvas2.translate(this.e0, 0.0f);
                        this.v0.C = (int) (Color.alpha(this.y0) * f10);
                        this.v0.draw(canvas2);
                        canvas2.restore();
                        zv3 zv3Var5 = this.u0;
                        zv3Var5.O = (this.v0.c() + am.M(2.0f)) - this.e0;
                        zv3Var5.invalidateSelf();
                    }
                    this.u0.C = (int) (Color.alpha(this.y0) * f10);
                    Shader shader = this.u0.a.getShader();
                    LinearGradient linearGradient = this.m1;
                    if (linearGradient != null) {
                        this.u0.a.setShader(linearGradient);
                    }
                    this.u0.draw(canvas2);
                    if (this.m1 != null) {
                        this.u0.a.setShader(shader);
                    }
                } else if (this.p0 != null && (this.A0 || this.B0 != 0.0f)) {
                    int color = getPaint().getColor();
                    canvas2.save();
                    float lineLeft = this.p0.getLineLeft(0);
                    float lineWidth = this.p0.getLineWidth(0);
                    int i5 = lineLeft != 0.0f ? (int) (0.0f - lineLeft) : 0;
                    if (this.G0 && jh6.a0) {
                        float scrollX = getScrollX() + i5 + (getMeasuredWidth() - lineWidth);
                        this.q0 = scrollX;
                        canvas2.translate(scrollX, (this.M0 - this.p0.getHeight()) - am.M(7.0f));
                    } else {
                        float scrollX2 = getScrollX() + i5 + this.l1;
                        this.q0 = scrollX2;
                        canvas2.translate(scrollX2, (this.M0 - this.p0.getHeight()) - am.N(7.0f));
                    }
                    if (this.T0) {
                        float f11 = 1.0f - (this.X0 * 0.3f);
                        if (this.G0 && jh6.a0) {
                            float f12 = lineWidth + lineLeft;
                            canvas2.translate(f12 - (f12 * f11), 0.0f);
                        } else if (lineLeft != 0.0f) {
                            canvas2.translate((1.0f - f11) * lineLeft, 0.0f);
                        }
                        canvas2.scale(f11, f11);
                        canvas2.translate(0.0f, (-am.M(22.0f)) * this.X0);
                        getPaint().setColor(vo2.f(this.X0, this.y0, this.z0));
                    } else {
                        getPaint().setColor(this.y0);
                        getPaint().setAlpha((int) ((Color.alpha(this.y0) / 255.0f) * f10 * 255.0f));
                    }
                    Shader shader2 = getPaint().getShader();
                    if (this.m1 != null && !this.T0) {
                        getPaint().setShader(this.m1);
                    }
                    qmb qmbVar = this.d0;
                    if (qmbVar == null || !qmbVar.e) {
                        f = 150.0f;
                        f2 = 2.0f;
                        c cVar = this.t0;
                        if (cVar != null) {
                            cVar.a(canvas2, new fg3(this, canvas2, (byte) 25));
                        } else {
                            this.p0.draw(canvas2);
                        }
                    } else {
                        canvas2.save();
                        canvas2.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
                        qmb qmbVar2 = this.d0;
                        TextPaint paint = getPaint();
                        EditTextBoldCursor editTextBoldCursor = qmbVar2.a;
                        if (qmbVar2.e) {
                            float f13 = qmbVar2.h;
                            boolean z6 = qmbVar2.f;
                            float f14 = qmbVar2.i;
                            if (!z6) {
                                f14 = 1.0f - f14;
                            }
                            float f15 = f13 * f14;
                            int alpha = paint.getAlpha();
                            if (qmbVar2.d != null) {
                                canvas2.save();
                                canvas2.translate(f15, 0.0f);
                                qmbVar2.d.draw(canvas2);
                                canvas2.restore();
                            }
                            if (qmbVar2.b != null) {
                                boolean z7 = qmbVar2.f;
                                f = 150.0f;
                                float f16 = qmbVar2.i;
                                if (z7) {
                                    f16 = 1.0f - f16;
                                }
                                canvas2.save();
                                paint.setAlpha((int) (alpha * f16));
                                canvas2.translate(f15, 0.0f);
                                if (qmbVar2.g) {
                                    float f17 = (f16 * 0.1f) + 0.9f;
                                    canvas2.scale(f17, f17, f15, editTextBoldCursor.getMeasuredHeight() / 2.0f);
                                }
                                qmbVar2.b.draw(canvas2);
                                canvas2.restore();
                                paint.setAlpha(alpha);
                            } else {
                                f = 150.0f;
                            }
                            if (qmbVar2.c != null) {
                                boolean z8 = qmbVar2.f;
                                float f18 = qmbVar2.i;
                                if (!z8) {
                                    f18 = 1.0f - f18;
                                }
                                canvas2.save();
                                float f19 = alpha;
                                f2 = 2.0f;
                                boolean z9 = qmbVar2.f;
                                float f20 = qmbVar2.i;
                                if (!z9) {
                                    f20 = 1.0f - f20;
                                }
                                paint.setAlpha((int) (f19 * f20));
                                canvas2.translate(f15, 0.0f);
                                if (qmbVar2.g) {
                                    float f21 = (f18 * 0.1f) + 0.9f;
                                    canvas2.scale(f21, f21, f15, editTextBoldCursor.getMeasuredHeight() / 2.0f);
                                }
                                qmbVar2.c.draw(canvas2);
                                canvas2.restore();
                                paint.setAlpha(alpha);
                                canvas2.restore();
                            }
                        } else {
                            f = 150.0f;
                        }
                        f2 = 2.0f;
                        canvas2.restore();
                    }
                    if (this.m1 != null) {
                        getPaint().setShader(shader2);
                    }
                    getPaint().setColor(color);
                    canvas2.restore();
                    if (this.A1) {
                        canvas2.saveLayerAlpha((getPaddingLeft() + getScrollX()) - this.E1, 0.0f, ((getWidth() + getScrollX()) - getPaddingRight()) + this.E1, getHeight(), ru7.d4, 31);
                    }
                    int extendedPaddingTop = getExtendedPaddingTop();
                    this.m0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    field2 = H1;
                    if (field2 == null) {
                        this.m0 = field2.getInt(this);
                        H1.set(this, 0);
                    } else {
                        this.m0 = getScrollX();
                    }
                    this.k0 = 1;
                    this.l0 = 1;
                    canvas2.save();
                    canvas2.translate(0.0f, extendedPaddingTop);
                    this.e1 = true;
                    super.onDraw(canvas);
                    this.e1 = false;
                    field = H1;
                    if (field != null && (i4 = this.m0) != Integer.MAX_VALUE) {
                        try {
                            field.set(this, Integer.valueOf(i4));
                        } catch (Exception unused) {
                            boolean z10 = o21.a;
                        }
                    }
                    canvas2.restore();
                    aw3Var = this.f1;
                    GradientDrawable gradientDrawable = this.c0;
                    Rect rect = this.o0;
                    if (aw3Var != null) {
                        try {
                            Field field3 = G1;
                            if (field3 == null || (obj = this.b0) == null) {
                                z = this.H0;
                                this.H0 = false;
                            } else {
                                z = (SystemClock.uptimeMillis() - field3.getLong(obj)) % 1000 < 500 && isFocused();
                            }
                            if (this.D0 && z) {
                                canvas2.save();
                                if (J1 != null) {
                                    if ((getGravity() & ru7.w1) != 48) {
                                        totalPaddingTop = ((Integer) J1.invoke(this, Boolean.TRUE)).intValue();
                                        canvas2.translate(getPaddingLeft(), getExtendedPaddingTop() + totalPaddingTop);
                                        Layout layout = getLayout();
                                        int lineForOffset = layout.getLineForOffset(getSelectionStart());
                                        int lineCount = layout.getLineCount();
                                        z();
                                        Rect bounds = gradientDrawable.getBounds();
                                        rect.left = bounds.left;
                                        rect.right = bounds.left + am.M(this.F0);
                                        i = bounds.bottom;
                                        rect.bottom = i;
                                        rect.top = bounds.top;
                                        f3 = this.n0;
                                        if (f3 != 0.0f && lineForOffset < lineCount - 1) {
                                            rect.bottom = (int) (i - f3);
                                        }
                                        int centerY = rect.centerY();
                                        int i6 = this.j0;
                                        int i7 = centerY - (i6 / 2);
                                        rect.top = i7;
                                        rect.bottom = i7 + i6;
                                        gradientDrawable.setBounds(rect);
                                        y(canvas2, rect);
                                        n(canvas2, gradientDrawable);
                                        canvas2.restore();
                                    }
                                    totalPaddingTop = 0;
                                    canvas2.translate(getPaddingLeft(), getExtendedPaddingTop() + totalPaddingTop);
                                    Layout layout2 = getLayout();
                                    int lineForOffset2 = layout2.getLineForOffset(getSelectionStart());
                                    int lineCount2 = layout2.getLineCount();
                                    z();
                                    Rect bounds2 = gradientDrawable.getBounds();
                                    rect.left = bounds2.left;
                                    rect.right = bounds2.left + am.M(this.F0);
                                    i = bounds2.bottom;
                                    rect.bottom = i;
                                    rect.top = bounds2.top;
                                    f3 = this.n0;
                                    if (f3 != 0.0f) {
                                        rect.bottom = (int) (i - f3);
                                    }
                                    int centerY2 = rect.centerY();
                                    int i62 = this.j0;
                                    int i72 = centerY2 - (i62 / 2);
                                    rect.top = i72;
                                    rect.bottom = i72 + i62;
                                    gradientDrawable.setBounds(rect);
                                    y(canvas2, rect);
                                    n(canvas2, gradientDrawable);
                                    canvas2.restore();
                                } else {
                                    if ((getGravity() & ru7.w1) != 48) {
                                        totalPaddingTop = getTotalPaddingTop() - getExtendedPaddingTop();
                                        canvas2.translate(getPaddingLeft(), getExtendedPaddingTop() + totalPaddingTop);
                                        Layout layout22 = getLayout();
                                        int lineForOffset22 = layout22.getLineForOffset(getSelectionStart());
                                        int lineCount22 = layout22.getLineCount();
                                        z();
                                        Rect bounds22 = gradientDrawable.getBounds();
                                        rect.left = bounds22.left;
                                        rect.right = bounds22.left + am.M(this.F0);
                                        i = bounds22.bottom;
                                        rect.bottom = i;
                                        rect.top = bounds22.top;
                                        f3 = this.n0;
                                        if (f3 != 0.0f) {
                                        }
                                        int centerY22 = rect.centerY();
                                        int i622 = this.j0;
                                        int i722 = centerY22 - (i622 / 2);
                                        rect.top = i722;
                                        rect.bottom = i722 + i622;
                                        gradientDrawable.setBounds(rect);
                                        y(canvas2, rect);
                                        n(canvas2, gradientDrawable);
                                        canvas2.restore();
                                    }
                                    totalPaddingTop = 0;
                                    canvas2.translate(getPaddingLeft(), getExtendedPaddingTop() + totalPaddingTop);
                                    Layout layout222 = getLayout();
                                    int lineForOffset222 = layout222.getLineForOffset(getSelectionStart());
                                    int lineCount222 = layout222.getLineCount();
                                    z();
                                    Rect bounds222 = gradientDrawable.getBounds();
                                    rect.left = bounds222.left;
                                    rect.right = bounds222.left + am.M(this.F0);
                                    i = bounds222.bottom;
                                    rect.bottom = i;
                                    rect.top = bounds222.top;
                                    f3 = this.n0;
                                    if (f3 != 0.0f) {
                                    }
                                    int centerY222 = rect.centerY();
                                    int i6222 = this.j0;
                                    int i7222 = centerY222 - (i6222 / 2);
                                    rect.top = i7222;
                                    rect.bottom = i7222 + i6222;
                                    gradientDrawable.setBounds(rect);
                                    y(canvas2, rect);
                                    n(canvas2, gradientDrawable);
                                    canvas2.restore();
                                }
                            }
                        } catch (Throwable unused2) {
                            boolean z11 = o21.a;
                        }
                    } else if (this.H0 && this.D0) {
                        try {
                            canvas2.save();
                            if (J1 != null) {
                                if ((getGravity() & ru7.w1) != 48) {
                                    totalPaddingTop2 = ((Integer) J1.invoke(this, Boolean.TRUE)).intValue();
                                    canvas2.translate(getPaddingLeft(), getExtendedPaddingTop() + totalPaddingTop2);
                                    Layout layout3 = getLayout();
                                    int lineForOffset3 = layout3.getLineForOffset(getSelectionStart());
                                    int lineCount3 = layout3.getLineCount();
                                    z();
                                    Rect bounds3 = gradientDrawable.getBounds();
                                    rect.left = bounds3.left;
                                    rect.right = bounds3.left + am.M(this.F0);
                                    i3 = bounds3.bottom;
                                    rect.bottom = i3;
                                    rect.top = bounds3.top;
                                    f5 = this.n0;
                                    if (f5 != 0.0f && lineForOffset3 < lineCount3 - 1) {
                                        rect.bottom = (int) (i3 - f5);
                                    }
                                    int centerY3 = rect.centerY();
                                    int i8 = this.j0;
                                    int i9 = centerY3 - (i8 / 2);
                                    rect.top = i9;
                                    rect.bottom = i9 + i8;
                                    gradientDrawable.setBounds(rect);
                                    y(canvas2, rect);
                                    n(canvas2, gradientDrawable);
                                    canvas2.restore();
                                    this.H0 = false;
                                }
                                totalPaddingTop2 = 0;
                                canvas2.translate(getPaddingLeft(), getExtendedPaddingTop() + totalPaddingTop2);
                                Layout layout32 = getLayout();
                                int lineForOffset32 = layout32.getLineForOffset(getSelectionStart());
                                int lineCount32 = layout32.getLineCount();
                                z();
                                Rect bounds32 = gradientDrawable.getBounds();
                                rect.left = bounds32.left;
                                rect.right = bounds32.left + am.M(this.F0);
                                i3 = bounds32.bottom;
                                rect.bottom = i3;
                                rect.top = bounds32.top;
                                f5 = this.n0;
                                if (f5 != 0.0f) {
                                    rect.bottom = (int) (i3 - f5);
                                }
                                int centerY32 = rect.centerY();
                                int i82 = this.j0;
                                int i92 = centerY32 - (i82 / 2);
                                rect.top = i92;
                                rect.bottom = i92 + i82;
                                gradientDrawable.setBounds(rect);
                                y(canvas2, rect);
                                n(canvas2, gradientDrawable);
                                canvas2.restore();
                                this.H0 = false;
                            } else {
                                if ((getGravity() & ru7.w1) != 48) {
                                    totalPaddingTop2 = getTotalPaddingTop() - getExtendedPaddingTop();
                                    canvas2.translate(getPaddingLeft(), getExtendedPaddingTop() + totalPaddingTop2);
                                    Layout layout322 = getLayout();
                                    int lineForOffset322 = layout322.getLineForOffset(getSelectionStart());
                                    int lineCount322 = layout322.getLineCount();
                                    z();
                                    Rect bounds322 = gradientDrawable.getBounds();
                                    rect.left = bounds322.left;
                                    rect.right = bounds322.left + am.M(this.F0);
                                    i3 = bounds322.bottom;
                                    rect.bottom = i3;
                                    rect.top = bounds322.top;
                                    f5 = this.n0;
                                    if (f5 != 0.0f) {
                                    }
                                    int centerY322 = rect.centerY();
                                    int i822 = this.j0;
                                    int i922 = centerY322 - (i822 / 2);
                                    rect.top = i922;
                                    rect.bottom = i922 + i822;
                                    gradientDrawable.setBounds(rect);
                                    y(canvas2, rect);
                                    n(canvas2, gradientDrawable);
                                    canvas2.restore();
                                    this.H0 = false;
                                }
                                totalPaddingTop2 = 0;
                                canvas2.translate(getPaddingLeft(), getExtendedPaddingTop() + totalPaddingTop2);
                                Layout layout3222 = getLayout();
                                int lineForOffset3222 = layout3222.getLineForOffset(getSelectionStart());
                                int lineCount3222 = layout3222.getLineCount();
                                z();
                                Rect bounds3222 = gradientDrawable.getBounds();
                                rect.left = bounds3222.left;
                                rect.right = bounds3222.left + am.M(this.F0);
                                i3 = bounds3222.bottom;
                                rect.bottom = i3;
                                rect.top = bounds3222.top;
                                f5 = this.n0;
                                if (f5 != 0.0f) {
                                }
                                int centerY3222 = rect.centerY();
                                int i8222 = this.j0;
                                int i9222 = centerY3222 - (i8222 / 2);
                                rect.top = i9222;
                                rect.bottom = i9222 + i8222;
                                gradientDrawable.setBounds(rect);
                                y(canvas2, rect);
                                n(canvas2, gradientDrawable);
                                canvas2.restore();
                                this.H0 = false;
                            }
                        } catch (Throwable unused3) {
                            boolean z12 = o21.a;
                        }
                    }
                    if (this.I0 && this.J0 != 0) {
                        int M = am.M(1.0f);
                        z2 = this.N0;
                        isEmpty = TextUtils.isEmpty(this.x0);
                        Paint paint2 = this.g0;
                        if (isEmpty) {
                            paint2.setColor(this.L0);
                            M = am.M(f2);
                            this.N0 = false;
                        } else if (isFocused()) {
                            this.N0 = true;
                            z3 = true;
                            if (z3 != z2) {
                                this.P0 = SystemClock.elapsedRealtime();
                                this.Q0 = this.O0;
                            }
                            elapsedRealtime = (SystemClock.elapsedRealtime() - this.P0) / f;
                            if (elapsedRealtime >= 1.0f) {
                                boolean z13 = this.N0;
                                float f22 = this.O0;
                                if (z13) {
                                    int measuredHeight = this.s0 ? getMeasuredHeight() - am.M(f2) : Math.min(Math.max(0, (getPaddingTop() + (getPaddingBottom() + ((getLayout() == null ? 0 : getLayout().getHeight()) - getMeasuredHeight()))) - getScrollY()), am.M(f2)) + getScrollY() + ((int) this.M0);
                                    i2 = this.k1;
                                    if (i2 < 0) {
                                    }
                                    int i10 = i2;
                                    int max = Math.max(i10, getMeasuredWidth() - i10) << 1;
                                    if (this.O0 < 1.0f) {
                                    }
                                    f4 = this.O0;
                                    if (f4 > 0.0f) {
                                    }
                                } else {
                                    int measuredHeight2 = this.s0 ? getMeasuredHeight() - am.M(f2) : Math.min(Math.max(0, (getPaddingTop() + (getPaddingBottom() + ((getLayout() == null ? 0 : getLayout().getHeight()) - getMeasuredHeight()))) - getScrollY()), am.M(f2)) + getScrollY() + ((int) this.M0);
                                    i2 = this.k1;
                                    if (i2 < 0) {
                                        i2 = getMeasuredWidth() / 2;
                                    }
                                    int i102 = i2;
                                    int max2 = Math.max(i102, getMeasuredWidth() - i102) << 1;
                                    if (this.O0 < 1.0f) {
                                        canvas2.drawRect(getScrollX(), measuredHeight2 - M, getMeasuredWidth() + getScrollX(), measuredHeight2, this.g0);
                                    }
                                    f4 = this.O0;
                                    if (f4 > 0.0f) {
                                        float interpolation = r63.j.getInterpolation(f4);
                                        if (this.N0) {
                                            this.R0 = max2 * interpolation;
                                            interpolation = 1.0f;
                                        }
                                        int M2 = (int) (interpolation * am.M(f2));
                                        float f23 = i102;
                                        canvas2 = canvas;
                                        canvas2.drawRect(getScrollX() + Math.max(0.0f, f23 - (this.R0 / f2)), measuredHeight2 - M2, getScrollX() + Math.min((this.R0 / f2) + f23, getMeasuredWidth()), measuredHeight2, this.h0);
                                    } else {
                                        canvas2 = canvas;
                                    }
                                }
                            }
                            this.O0 = am.U1(this.Q0, this.N0 ? 1.0f : 0.0f, Math.max(0.0f, Math.min(1.0f, elapsedRealtime)));
                            if (elapsedRealtime < 1.0f) {
                                invalidate();
                            }
                            int measuredHeight22 = this.s0 ? getMeasuredHeight() - am.M(f2) : Math.min(Math.max(0, (getPaddingTop() + (getPaddingBottom() + ((getLayout() == null ? 0 : getLayout().getHeight()) - getMeasuredHeight()))) - getScrollY()), am.M(f2)) + getScrollY() + ((int) this.M0);
                            i2 = this.k1;
                            if (i2 < 0) {
                            }
                            int i1022 = i2;
                            int max22 = Math.max(i1022, getMeasuredWidth() - i1022) << 1;
                            if (this.O0 < 1.0f) {
                            }
                            f4 = this.O0;
                            if (f4 > 0.0f) {
                            }
                        } else {
                            paint2.setColor(this.J0);
                            this.N0 = false;
                        }
                        z3 = false;
                        if (z3 != z2) {
                        }
                        elapsedRealtime = (SystemClock.elapsedRealtime() - this.P0) / f;
                        if (elapsedRealtime >= 1.0f) {
                        }
                        this.O0 = am.U1(this.Q0, this.N0 ? 1.0f : 0.0f, Math.max(0.0f, Math.min(1.0f, elapsedRealtime)));
                        if (elapsedRealtime < 1.0f) {
                        }
                        int measuredHeight222 = this.s0 ? getMeasuredHeight() - am.M(f2) : Math.min(Math.max(0, (getPaddingTop() + (getPaddingBottom() + ((getLayout() == null ? 0 : getLayout().getHeight()) - getMeasuredHeight()))) - getScrollY()), am.M(f2)) + getScrollY() + ((int) this.M0);
                        i2 = this.k1;
                        if (i2 < 0) {
                        }
                        int i10222 = i2;
                        int max222 = Math.max(i10222, getMeasuredWidth() - i10222) << 1;
                        if (this.O0 < 1.0f) {
                        }
                        f4 = this.O0;
                        if (f4 > 0.0f) {
                        }
                    }
                    if (this.A1) {
                        return;
                    }
                    canvas2.save();
                    canvas2.translate(getScrollX(), 0.0f);
                    this.B1.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                    this.D1.reset();
                    this.C1.setLocalMatrix(this.D1);
                    canvas2.drawRect(getPaddingLeft() - this.E1, 0.0f, getPaddingLeft(), getHeight(), this.B1);
                    this.D1.reset();
                    this.D1.postScale(-1.0f, 1.0f, this.E1 / f2, 0.0f);
                    this.D1.postTranslate(getWidth() - getPaddingRight(), 0.0f);
                    this.C1.setLocalMatrix(this.D1);
                    canvas.drawRect(getWidth() - getPaddingRight(), 0.0f, (getWidth() - getPaddingRight()) + this.E1, getHeight(), this.B1);
                    canvas.restore();
                    canvas.restore();
                    return;
                }
            }
        } else {
            canvas2 = canvas;
        }
        f = 150.0f;
        f2 = 2.0f;
        if (this.A1) {
        }
        int extendedPaddingTop2 = getExtendedPaddingTop();
        this.m0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        field2 = H1;
        if (field2 == null) {
        }
        this.k0 = 1;
        this.l0 = 1;
        canvas2.save();
        canvas2.translate(0.0f, extendedPaddingTop2);
        this.e1 = true;
        super.onDraw(canvas);
        this.e1 = false;
        field = H1;
        if (field != null) {
            field.set(this, Integer.valueOf(i4));
        }
        canvas2.restore();
        aw3Var = this.f1;
        GradientDrawable gradientDrawable2 = this.c0;
        Rect rect2 = this.o0;
        if (aw3Var != null) {
        }
        if (this.I0) {
            int M3 = am.M(1.0f);
            z2 = this.N0;
            isEmpty = TextUtils.isEmpty(this.x0);
            Paint paint22 = this.g0;
            if (isEmpty) {
            }
            z3 = false;
            if (z3 != z2) {
            }
            elapsedRealtime = (SystemClock.elapsedRealtime() - this.P0) / f;
            if (elapsedRealtime >= 1.0f) {
            }
            this.O0 = am.U1(this.Q0, this.N0 ? 1.0f : 0.0f, Math.max(0.0f, Math.min(1.0f, elapsedRealtime)));
            if (elapsedRealtime < 1.0f) {
            }
            int measuredHeight2222 = this.s0 ? getMeasuredHeight() - am.M(f2) : Math.min(Math.max(0, (getPaddingTop() + (getPaddingBottom() + ((getLayout() == null ? 0 : getLayout().getHeight()) - getMeasuredHeight()))) - getScrollY()), am.M(f2)) + getScrollY() + ((int) this.M0);
            i2 = this.k1;
            if (i2 < 0) {
            }
            int i102222 = i2;
            int max2222 = Math.max(i102222, getMeasuredWidth() - i102222) << 1;
            if (this.O0 < 1.0f) {
            }
            f4 = this.O0;
            if (f4 > 0.0f) {
            }
        }
        if (this.A1) {
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onFocusChanged(boolean z, int i, Rect rect) {
        try {
            super.onFocusChanged(z, i, rect);
        } catch (Exception e) {
            lf4.g(e, true);
        }
        l(true);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.EditText");
        if (this.p0 != null) {
            if (getText().length() <= 0) {
                accessibilityNodeInfo.setText(this.p0.getText());
            } else {
                new v4(accessibilityNodeInfo).l(this.p0.getText());
            }
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int measuredHeight = getMeasuredHeight() + (getMeasuredWidth() << 16);
        zv3 zv3Var = this.u0;
        if (zv3Var != null) {
            zv3Var.setBounds(getPaddingLeft(), getPaddingTop(), getMeasuredWidth() - getPaddingRight(), getMeasuredHeight() - getPaddingBottom());
        }
        zv3 zv3Var2 = this.v0;
        if (zv3Var2 != null) {
            zv3Var2.setBounds(getPaddingLeft(), getPaddingTop(), getMeasuredWidth() - getPaddingRight(), getMeasuredHeight() - getPaddingBottom());
        }
        StaticLayout staticLayout = this.p0;
        if (staticLayout == null || this.u0 != null) {
            this.M0 = getMeasuredHeight() - am.M(2.0f);
        } else {
            if (this.d1 != measuredHeight) {
                t(this.w0, false, staticLayout.getPaint());
            }
            if (this.r0) {
                this.M0 = ((((((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom()) - this.p0.getHeight()) / 2.0f) + (getPaddingTop() + getExtendedPaddingTop())) + this.p0.getHeight()) - am.M(1.0f);
            } else {
                this.M0 = ((getMeasuredHeight() - this.p0.getHeight()) / 2.0f) + this.p0.getHeight() + am.M(6.0f);
            }
        }
        this.d1 = measuredHeight;
    }

    @Override // android.widget.TextView, android.view.View
    public void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        if (i != i3) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
    }

    @Override // mw3, android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        if (!this.T0 || this.U0) {
            return;
        }
        l(true);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.k1 = (int) motionEvent.getX();
        }
        return super.onTouchEvent(motionEvent);
    }

    public final StaticLayout p(int i) {
        if (TextUtils.isEmpty(this.x0)) {
            return null;
        }
        return new StaticLayout(this.x0, this.i0, i, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
    }

    @Override // android.view.View
    public final boolean postDelayed(Runnable runnable, long j) {
        if (Build.VERSION.SDK_INT < 29 || runnable == null || j != 500 || !"android.widget.Editor$Blink".equals(runnable.getClass().getName()) || Looper.myLooper() != Looper.getMainLooper()) {
            return super.postDelayed(runnable, j);
        }
        hj2 d = hj2.d();
        hj2.c();
        d.h(runnable);
        gj2 e = d.e(2);
        lg9 lg9Var = e.d;
        if (lg9Var == null) {
            lg9Var = new lg9(0, false);
            e.d = lg9Var;
        }
        lg9Var.add(runnable);
        return true;
    }

    public final void q() {
        invalidate();
        if (isHardwareAccelerated()) {
            try {
                if (M1 != null) {
                    Object obj = this.b0;
                    if (obj == null) {
                        obj = F1.get(this);
                        this.b0 = obj;
                    }
                    if (obj != null) {
                        M1.invoke(obj, null);
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    public final void r(CharSequence charSequence) {
        ny nyVar = this.n1;
        if (nyVar == null) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            }
            nyVar = new ny(this, getPaint().getTextSize());
            this.n1 = nyVar;
        }
        nyVar.i(charSequence, true);
    }

    @Override // android.view.View
    public final boolean removeCallbacks(Runnable runnable) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            hj2.d().h(runnable);
        }
        return super.removeCallbacks(runnable);
    }

    @Override // android.widget.TextView
    public final void removeTextChangedListener(TextWatcher textWatcher) {
        this.g1.remove(textWatcher);
        if (this.h1) {
            return;
        }
        super.removeTextChangedListener(textWatcher);
    }

    public final void s(CharSequence charSequence, boolean z) {
        t(charSequence, z, getPaint());
    }

    public void setActiveLineColor(int i) {
        this.K0 = i;
        this.h0.setColor(i);
        invalidate();
    }

    public void setAllowDrawCursor(boolean z) {
        this.D0 = z;
        invalidate();
    }

    public void setBlurredBackgroundDrawableViewFactory(tm0 tm0Var) {
        this.t1 = tm0Var;
    }

    public void setCursorColor(int i) {
        this.i1 = i;
        aw3 aw3Var = this.f1;
        if (aw3Var != null) {
            aw3Var.getPaint().setColor(i);
        }
        GradientDrawable gradientDrawable = this.c0;
        if (gradientDrawable != null) {
            gradientDrawable.setColor(i);
        }
        invalidate();
    }

    public void setCursorSize(int i) {
        this.j0 = i;
    }

    public void setCursorWidth(float f) {
        this.F0 = f;
    }

    public void setEllipsizeByGradient(boolean z) {
        this.A1 = z;
        if (z) {
            this.E1 = am.M(12.0f);
            this.B1 = new Paint(1);
            LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, this.E1, 0.0f, new int[]{-1, 16777215}, new float[]{0.4f, 1.0f}, Shader.TileMode.CLAMP);
            this.C1 = linearGradient;
            this.B1.setShader(linearGradient);
            this.D1 = new Matrix();
        }
    }

    public void setErrorLineColor(int i) {
        this.L0 = i;
        this.i0.setColor(i);
        invalidate();
    }

    public void setErrorText(CharSequence charSequence) {
        if (TextUtils.equals(charSequence, this.x0)) {
            return;
        }
        this.x0 = charSequence;
        requestLayout();
    }

    public void setForceCursorEnd(boolean z) {
        this.E0 = z;
        invalidate();
    }

    public void setHandlesColor(int i) {
        if (Build.VERSION.SDK_INT < 29 || ncf.b() || this.y1 == i) {
            return;
        }
        this.y1 = i;
        this.x1 = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
        A(this.u1, false);
        A(this.v1, false);
        A(this.w1, false);
    }

    public void setHeaderAnimationProgress(float f) {
        this.X0 = f;
        invalidate();
    }

    public void setHeaderHintColor(int i) {
        this.z0 = i;
        invalidate();
    }

    public void setHintColor(int i) {
        this.y0 = i;
        zv3 zv3Var = this.u0;
        if (zv3Var != null) {
            zv3Var.u(i);
        }
        zv3 zv3Var2 = this.v0;
        if (zv3Var2 != null) {
            zv3Var2.u(this.y0);
        }
        invalidate();
    }

    public void setHintRightOffset(int i) {
        float f = i;
        if (this.e0 == f) {
            return;
        }
        this.e0 = f;
        invalidate();
    }

    public void setHintText(CharSequence charSequence) {
        t(charSequence, false, getPaint());
    }

    public void setLineColor(int i) {
        this.J0 = i;
        invalidate();
    }

    @Override // android.widget.TextView
    public final void setLineSpacing(float f, float f2) {
        super.setLineSpacing(f, f2);
        this.n0 = f;
    }

    public void setNextSetTextAnimated(boolean z) {
        this.S0 = z;
    }

    public void setOnPremiumMenuLockClickListener(Runnable runnable) {
        this.z1 = runnable;
    }

    @Override // android.widget.EditText
    public final void setSelection(int i, int i2) {
        try {
            super.setSelection(i, i2);
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    public void setSupportRtlHint(boolean z) {
        this.G0 = z;
    }

    @Override // mw3, android.widget.EditText, android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(charSequence, bufferType);
        l(this.S0);
        this.S0 = false;
    }

    @Override // android.widget.TextView
    public void setTextSelectHandle(Drawable drawable) {
        Drawable A = A(drawable, true);
        this.w1 = A;
        super.setTextSelectHandle(A);
    }

    @Override // android.widget.TextView
    public void setTextSelectHandleLeft(Drawable drawable) {
        Drawable A = A(drawable, true);
        this.u1 = A;
        super.setTextSelectHandleLeft(A);
    }

    @Override // android.widget.TextView
    public void setTextSelectHandleRight(Drawable drawable) {
        Drawable A = A(drawable, true);
        this.v1 = A;
        super.setTextSelectHandleRight(A);
    }

    @Override // android.widget.TextView
    public void setTextSize(int i, float f) {
        zv3 zv3Var = this.u0;
        if (zv3Var != null) {
            zv3Var.w(am.M(f));
        }
        zv3 zv3Var2 = this.v0;
        if (zv3Var2 != null) {
            zv3Var2.w(am.M(f));
        }
        super.setTextSize(i, f);
    }

    public void setTransformHintToHeader(boolean z) {
        if (this.T0 != z) {
            this.T0 = z;
            AnimatorSet animatorSet = this.W0;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.W0 = null;
            }
        }
    }

    public void setTransformHintToHeaderOnFocus(boolean z) {
        if (this.U0 == z) {
            return;
        }
        this.U0 = z;
        l(false);
    }

    public void setWindowView(View view) {
        this.b1 = view;
    }

    @Override // android.view.View
    public ActionMode startActionMode(ActionMode.Callback callback) {
        if (this.b1 == null && this.c1 == null) {
            return super.startActionMode(callback);
        }
        jo4 jo4Var = this.Z0;
        if (jo4Var != null) {
            jo4Var.finish();
        }
        m();
        Context context = getContext();
        View view = this.b1;
        if (view == null) {
            view = this.c1;
        }
        tp4 tp4Var = new tp4(context, view, getActionModeStyle(), getResourcesProvider(), this.t1);
        this.Y0 = tp4Var;
        tp4Var.j = this.z1;
        tp4Var.k = new gh0(this, (byte) 2);
        jo4 jo4Var2 = new jo4(getContext(), new bw3(this, callback), this, this.Y0);
        this.Z0 = jo4Var2;
        this.a1 = new md(this, (byte) 5);
        callback.onCreateActionMode(jo4Var2, jo4Var2.c);
        jo4 jo4Var3 = this.Z0;
        o(jo4Var3, jo4Var3.c);
        this.Z0.invalidate();
        getViewTreeObserver().addOnPreDrawListener(this.a1);
        invalidate();
        return this.Z0;
    }

    public final void t(CharSequence charSequence, boolean z, TextPaint textPaint) {
        TextPaint textPaint2;
        String charSequence2;
        String charSequence3;
        boolean z2;
        CharSequence charSequence4 = charSequence;
        zv3 zv3Var = this.u0;
        byte b = 1;
        if (zv3Var != null) {
            zv3Var.t(charSequence4, !jh6.a0, true);
            return;
        }
        if (charSequence4 == null) {
            charSequence4 = "";
        }
        CharSequence charSequence5 = charSequence4;
        byte b2 = 0;
        boolean z3 = getMeasuredWidth() == 0 ? false : z;
        qmb qmbVar = this.d0;
        if (z3) {
            if (qmbVar == null) {
                qmbVar = new qmb(this);
                this.d0 = qmbVar;
            }
            qmb qmbVar2 = qmbVar;
            StaticLayout staticLayout = this.p0;
            CharSequence charSequence6 = this.w0;
            if (staticLayout != null && !charSequence6.equals(charSequence5)) {
                ValueAnimator valueAnimator = qmbVar2.j;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                if (charSequence6.length() > charSequence5.length()) {
                    charSequence2 = charSequence6.toString();
                    charSequence3 = charSequence5.toString();
                    z2 = true;
                } else {
                    charSequence2 = charSequence5.toString();
                    charSequence3 = charSequence6.toString();
                    z2 = false;
                }
                int indexOf = charSequence2.indexOf(charSequence3);
                if (indexOf >= 0) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence2);
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(charSequence2);
                    if (indexOf != 0) {
                        spannableStringBuilder2.setSpan(new j03(b), 0, indexOf, 0);
                    }
                    if (charSequence3.length() + indexOf != charSequence2.length()) {
                        spannableStringBuilder2.setSpan(new j03(b), charSequence3.length() + indexOf, charSequence2.length(), 0);
                    }
                    spannableStringBuilder.setSpan(new j03(b), indexOf, charSequence3.length() + indexOf, 0);
                    int M = am.M(400.0f);
                    Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                    qmbVar2.b = new StaticLayout(spannableStringBuilder, textPaint, M, alignment, 1.0f, 0.0f, false);
                    StaticLayout staticLayout2 = new StaticLayout(spannableStringBuilder2, textPaint, am.M(400.0f), alignment, 1.0f, 0.0f, false);
                    qmbVar2.d = staticLayout2;
                    qmbVar2.e = true;
                    qmbVar2.f = z2;
                    qmbVar2.h = indexOf == 0 ? 0.0f : -staticLayout2.getPrimaryHorizontal(indexOf);
                    qmbVar2.c = null;
                    qmbVar2.g = false;
                } else {
                    int M2 = am.M(400.0f);
                    Layout.Alignment alignment2 = Layout.Alignment.ALIGN_NORMAL;
                    qmbVar2.b = new StaticLayout(charSequence5, textPaint, M2, alignment2, 1.0f, 0.0f, false);
                    qmbVar2.c = new StaticLayout(charSequence6, textPaint, am.M(400.0f), alignment2, 1.0f, 0.0f, false);
                    qmbVar2.d = null;
                    qmbVar2.e = true;
                    qmbVar2.g = true;
                    qmbVar2.h = 0.0f;
                }
                qmbVar2.i = 0.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                qmbVar2.j = ofFloat;
                ofFloat.addUpdateListener(new pmb(qmbVar2, b2));
                qmbVar2.j.addListener(new ocb(qmbVar2, (byte) 7));
                qmbVar2.j.setDuration(150L);
                qmbVar2.j.setInterpolator(r63.f);
                qmbVar2.j.start();
            }
        } else if (qmbVar != null) {
            ValueAnimator valueAnimator2 = qmbVar.j;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            qmbVar.e = false;
        }
        this.w0 = charSequence5;
        if (getMeasuredWidth() != 0) {
            textPaint2 = textPaint;
            charSequence5 = TextUtils.ellipsize(charSequence5, textPaint2, getMeasuredWidth(), TextUtils.TruncateAt.END);
            StaticLayout staticLayout3 = this.p0;
            if (staticLayout3 != null && TextUtils.equals(staticLayout3.getText(), charSequence5)) {
                return;
            }
        } else {
            textPaint2 = textPaint;
        }
        this.p0 = new StaticLayout(charSequence5, textPaint2, am.M(1000.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        invalidate();
    }

    public final void u(boolean z, boolean z2) {
        if (this.A0 == z) {
            return;
        }
        this.C0 = System.currentTimeMillis();
        this.A0 = z;
        if (!z2) {
            this.B0 = z ? 1.0f : 0.0f;
        }
        invalidate();
    }

    public final void v(int i, int i2, int i3) {
        this.I0 = true;
        Drawable drawable = getContext().getResources().getDrawable(R.drawable.search_dark);
        Rect rect = this.j1;
        drawable.getPadding(rect);
        setPadding(rect.left, rect.top, rect.right, rect.bottom);
        this.J0 = i;
        this.K0 = i2;
        this.h0.setColor(i2);
        this.L0 = i3;
        this.i0.setColor(i3);
        invalidate();
    }

    public final void w(boolean z, boolean z2) {
        if (this.h1 != z) {
            this.h1 = z;
            int i = 0;
            ArrayList arrayList = this.g1;
            if (z) {
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    super.removeTextChangedListener((TextWatcher) obj);
                }
                return;
            }
            int size2 = arrayList.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList.get(i2);
                i2++;
                TextWatcher textWatcher = (TextWatcher) obj2;
                super.addTextChangedListener(textWatcher);
                if (z2) {
                    textWatcher.beforeTextChanged("", 0, length(), length());
                    textWatcher.onTextChanged(getText(), 0, length(), length());
                    textWatcher.afterTextChanged(getText());
                }
            }
        }
    }

    public final boolean x() {
        Editable text;
        if (!hasSelection() || getSelectionStart() < 0 || getSelectionEnd() < 0 || getSelectionStart() == getSelectionEnd() || (text = getText()) == null) {
            return false;
        }
        o99[] o99VarArr = (o99[]) text.getSpans(getSelectionStart(), getSelectionEnd(), o99.class);
        return o99VarArr == null || o99VarArr.length == 0;
    }

    public final void y(Canvas canvas, Rect rect) {
        if (!this.o1) {
            this.p1 = Float.NaN;
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        if (Float.isNaN(this.p1)) {
            this.p1 = rect.left;
            this.q1 = rect.top;
        } else {
            float exp = 1.0f - ((float) Math.exp((-Math.min(64L, uptimeMillis - this.r1)) / 60.0f));
            float f = this.p1;
            float f2 = rect.left;
            float A = ah4.A(f2, f, exp, f);
            this.p1 = A;
            float f3 = this.q1;
            this.q1 = ah4.A(rect.top, f3, exp, f3);
            if (Math.abs(f2 - A) >= 0.5f || Math.abs(rect.top - this.q1) >= 0.5f) {
                postInvalidateOnAnimation();
            } else {
                this.p1 = rect.left;
                this.q1 = rect.top;
            }
        }
        this.r1 = uptimeMillis;
        canvas.translate(this.p1 - rect.left, this.q1 - rect.top);
    }

    public final void z() {
        int i;
        Layout layout = getLayout();
        int length = this.E0 ? layout.getText().length() : getSelectionStart();
        int lineForOffset = layout.getLineForOffset(length);
        int lineTop = layout.getLineTop(lineForOffset);
        int lineTop2 = layout.getLineTop(lineForOffset + 1);
        float max = Math.max(0.5f, layout.getPrimaryHorizontal(length) - 0.5f);
        Rect rect = this.s1;
        if (rect == null) {
            rect = new Rect();
            this.s1 = rect;
        }
        GradientDrawable gradientDrawable = this.c0;
        if (gradientDrawable != null) {
            gradientDrawable.getPadding(rect);
            i = gradientDrawable.getIntrinsicWidth();
        } else {
            rect.setEmpty();
            i = 0;
        }
        int scrollX = getScrollX();
        float f = max - scrollX;
        int width = (getWidth() - getCompoundPaddingLeft()) - getCompoundPaddingRight();
        float f2 = width;
        int i2 = f >= f2 - 1.0f ? (width + scrollX) - (i - this.s1.right) : (Math.abs(f) <= 1.0f || (TextUtils.isEmpty(getText()) && ((float) (TLObject.FLAG_20 - scrollX)) <= f2 + 1.0f && max <= 1.0f)) ? scrollX - this.s1.left : ((int) max) - this.s1.left;
        int M = am.M(this.F0);
        Rect rect2 = this.s1;
        gradientDrawable.setBounds(i2, lineTop - rect2.top, M + i2, lineTop2 + rect2.bottom);
        layout.getText();
    }

    @Override // android.widget.EditText
    public void setSelection(int i) {
        try {
            super.setSelection(i);
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    public void o(ActionMode actionMode, Menu menu) {
    }

    @Override // android.view.View
    public ActionMode startActionMode(ActionMode.Callback callback, int i) {
        if (this.b1 == null && this.c1 == null) {
            return super.startActionMode(callback, i);
        }
        return startActionMode(callback);
    }
}
