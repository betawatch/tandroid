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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class EditTextBoldCursor extends sx3 {
    public static Field I1;
    public static Field J1;
    public static Field K1;
    public static boolean L1;
    public static Method M1;
    public static Class N1;
    public static Field O1;
    public static Method P1;
    public CharSequence A0;
    public PorterDuffColorFilter A1;
    public int B0;
    public int B1;
    public int C0;
    public Runnable C1;
    public boolean D0;
    public boolean D1;
    public float E0;
    public Paint E1;
    public long F0;
    public LinearGradient F1;
    public boolean G0;
    public Matrix G1;
    public boolean H0;
    public int H1;
    public float I0;
    public boolean J0;
    public boolean K0;
    public boolean L0;
    public int M0;
    public int N0;
    public int O0;
    public float P0;
    public boolean Q0;
    public float R0;
    public long S0;
    public float T0;
    public float U0;
    public boolean V0;
    public boolean W0;
    public boolean X0;
    public boolean Y0;
    public AnimatorSet Z0;
    public float a1;
    public er4 b1;
    public up4 c1;
    public ec d1;
    public Object e0;
    public View e1;
    public final GradientDrawable f0;
    public View f1;
    public uob g0;
    public int g1;
    public float h0;
    public boolean h1;
    public final qn i0;
    public final gx3 i1;
    public final Paint j0;
    public final ArrayList j1;
    public final Paint k0;
    public boolean k1;
    public final TextPaint l0;
    public int l1;
    public int m0;
    public final Rect m1;
    public int n0;
    public int n1;
    public int o0;
    public int o1;
    public int p0;
    public LinearGradient p1;
    public float q0;
    public cz q1;
    public final Rect r0;
    public boolean r1;
    public StaticLayout s0;
    public float s1;
    public float t0;
    public float t1;
    public boolean u0;
    public long u1;
    public boolean v0;
    public Rect v1;
    public d w0;
    public kn0 w1;
    public fx3 x0;
    public Drawable x1;
    public fx3 y0;
    public Drawable y1;
    public CharSequence z0;
    public Drawable z1;

    public EditTextBoldCursor(Context context) {
        super(context);
        this.i0 = new qn(this, (byte) 1);
        this.r0 = new Rect();
        this.D0 = true;
        this.E0 = 1.0f;
        this.G0 = true;
        this.H0 = false;
        this.I0 = 2.0f;
        this.L0 = false;
        this.Q0 = false;
        this.R0 = 0.0f;
        this.T0 = 0.0f;
        this.U0 = 0.0f;
        this.X0 = true;
        this.j1 = new ArrayList();
        this.k1 = false;
        this.m1 = new Rect();
        this.n1 = -1;
        this.s1 = Float.NaN;
        int i = Build.VERSION.SDK_INT;
        if (i >= 26) {
            setImportantForAutofill(2);
        }
        this.j0 = new Paint();
        this.k0 = new Paint();
        TextPaint textPaint = new TextPaint(1);
        this.l0 = textPaint;
        textPaint.setTextSize(nm.M(11.0f));
        if (i >= 26) {
            setImportantForAutofill(2);
        }
        if (i >= 29) {
            gx3 gx3Var = new gx3(this);
            this.i1 = gx3Var;
            gx3Var.setShape(new RectShape());
            this.f0 = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{-11230757, -11230757});
            setTextCursorDrawable(this.i1);
        }
        try {
            if (!L1 && K1 == null) {
                L1 = true;
                Field declaredField = View.class.getDeclaredField("mScrollY");
                K1 = declaredField;
                declaredField.setAccessible(true);
            }
        } catch (Throwable unused) {
        }
        try {
            if (N1 == null) {
                Field declaredField2 = TextView.class.getDeclaredField("mEditor");
                I1 = declaredField2;
                declaredField2.setAccessible(true);
                Class<?> cls = Class.forName("android.widget.Editor");
                N1 = cls;
                try {
                    Field declaredField3 = cls.getDeclaredField("mShowCursor");
                    J1 = declaredField3;
                    declaredField3.setAccessible(true);
                } catch (Exception unused2) {
                }
                try {
                    Method declaredMethod = N1.getDeclaredMethod("invalidateTextDisplayList", null);
                    P1 = declaredMethod;
                    declaredMethod.setAccessible(true);
                } catch (Exception unused3) {
                }
                Method declaredMethod2 = TextView.class.getDeclaredMethod("getVerticalOffset", Boolean.TYPE);
                M1 = declaredMethod2;
                declaredMethod2.setAccessible(true);
            }
        } catch (Throwable th) {
            ug4.g(th, true);
        }
        if (this.i1 == null) {
            try {
                GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{-11230757, -11230757});
                this.f0 = gradientDrawable;
                if (Build.VERSION.SDK_INT >= 29) {
                    setTextCursorDrawable(gradientDrawable);
                }
                this.e0 = I1.get(this);
            } catch (Throwable unused4) {
            }
            try {
                if (O1 == null) {
                    Field declaredField4 = TextView.class.getDeclaredField("mCursorDrawableRes");
                    O1 = declaredField4;
                    declaredField4.setAccessible(true);
                }
                Field field = O1;
                if (field != null) {
                    field.set(this, Integer.valueOf(R.drawable.field_carret_empty));
                }
            } catch (Throwable unused5) {
            }
        }
        this.m0 = nm.M(24.0f);
    }

    public final Drawable A(Drawable drawable, boolean z) {
        if (drawable != null) {
            if (z) {
                drawable = drawable.mutate();
            }
            PorterDuffColorFilter porterDuffColorFilter = this.A1;
            if (porterDuffColorFilter != null) {
                drawable.setColorFilter(porterDuffColorFilter);
            }
        }
        return drawable;
    }

    @Override // android.widget.TextView
    public final void addTextChangedListener(TextWatcher textWatcher) {
        this.j1.add(textWatcher);
        if (this.k1) {
            return;
        }
        super.addTextChangedListener(textWatcher);
    }

    public int getActionModeStyle() {
        return 1;
    }

    public int getActiveLineColor() {
        return this.N0;
    }

    @Override // android.widget.TextView, android.view.View
    public int getAutofillType() {
        return 0;
    }

    public int getCursorColor() {
        return this.l1;
    }

    public int getErrorLineColor() {
        return this.O0;
    }

    @Override // android.widget.TextView
    public int getExtendedPaddingBottom() {
        int i = this.o0;
        if (i == 0) {
            return super.getExtendedPaddingBottom();
        }
        this.o0 = i - 1;
        int i2 = this.p0;
        if (i2 != Integer.MAX_VALUE) {
            return -i2;
        }
        return 0;
    }

    @Override // android.widget.TextView
    public int getExtendedPaddingTop() {
        int i = this.n0;
        if (i == 0) {
            return super.getExtendedPaddingTop();
        }
        this.n0 = i - 1;
        return 0;
    }

    public int getHandlesColor() {
        return this.B1;
    }

    public float getHeaderAnimationProgress() {
        return this.a1;
    }

    public int getHeaderHintColor() {
        return this.C0;
    }

    public int getHintColor() {
        return this.B0;
    }

    public Layout getHintLayoutEx() {
        return this.s0;
    }

    public int getLineColor() {
        return this.M0;
    }

    @Override // android.widget.TextView
    public float getLineSpacingExtra() {
        return super.getLineSpacingExtra();
    }

    public float getLineY() {
        return this.P0;
    }

    public Runnable getOnPremiumMenuLockClickListener() {
        return this.C1;
    }

    public ule getResourcesProvider() {
        return null;
    }

    @Override // android.widget.TextView
    public Drawable getTextCursorDrawable() {
        if (this.i1 != null) {
            return super.getTextCursorDrawable();
        }
        gx3 gx3Var = new gx3(this, new RectShape());
        gx3Var.getPaint().setColor(0);
        return gx3Var;
    }

    @Override // android.widget.TextView
    public Drawable getTextSelectHandle() {
        Drawable drawable = this.z1;
        if (drawable != null) {
            return drawable;
        }
        Drawable A = A(super.getTextSelectHandle(), true);
        this.z1 = A;
        return A;
    }

    @Override // android.widget.TextView
    public Drawable getTextSelectHandleLeft() {
        Drawable drawable = this.x1;
        if (drawable != null) {
            return drawable;
        }
        Drawable A = A(super.getTextSelectHandleLeft(), true);
        this.x1 = A;
        return A;
    }

    @Override // android.widget.TextView
    public Drawable getTextSelectHandleRight() {
        Drawable drawable = this.y1;
        if (drawable != null) {
            return drawable;
        }
        Drawable A = A(super.getTextSelectHandleRight(), true);
        this.y1 = A;
        return A;
    }

    public final void l(boolean z) {
        boolean z2 = this.W0 && (getText().length() > 0 || (this.X0 && isFocused()));
        if (this.Y0 != z2) {
            AnimatorSet animatorSet = this.Z0;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.Z0 = null;
            }
            this.Y0 = z2;
            if (z) {
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.Z0 = animatorSet2;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(this, "headerAnimationProgress", z2 ? 1.0f : 0.0f));
                this.Z0.setDuration(200L);
                this.Z0.setInterpolator(i63.h);
                this.Z0.start();
            } else {
                this.a1 = z2 ? 1.0f : 0.0f;
            }
            invalidate();
        }
    }

    public final void m() {
        er4 er4Var = this.b1;
        if (er4Var != null) {
            er4Var.a.removeOnLayoutChangeListener(er4Var.l);
            cr4 cr4Var = er4Var.b;
            if (!cr4Var.F) {
                cr4Var.G = false;
                cr4Var.F = true;
                cr4Var.x.cancel();
                cr4Var.w.start();
                cr4Var.D.setEmpty();
            }
            this.b1 = null;
        }
        if (this.d1 != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.d1);
            this.d1 = null;
        }
    }

    public void n(Canvas canvas, GradientDrawable gradientDrawable) {
        gradientDrawable.draw(canvas);
    }

    @Override // sx3, android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        try {
            super.onAttachedToWindow();
        } catch (Exception e) {
            ug4.g(e, true);
        }
        this.f1 = getRootView();
        if (Build.VERSION.SDK_INT < 29) {
            ej2.e().b(this.i0, 2);
        }
    }

    @Override // sx3, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f1 = null;
        if (Build.VERSION.SDK_INT < 29) {
            ej2.e().g(this.i0);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(22:0|1|(6:145|(1:147)(2:268|(1:275)(1:274))|148|(5:152|(1:165)|156|(2:158|(1:160))(2:162|(1:164))|161)|166|(2:168|(2:189|(31:195|(1:197)(1:265)|198|(1:264)(1:202)|203|(3:205|(1:(1:262))(1:209)|210)(1:263)|211|(1:215)|216|(2:257|(1:259)(1:260))(4:220|(8:222|(1:224)|225|(1:227)|228|(5:230|(1:232)|233|(1:235)|236)(1:255)|237|(8:239|(1:241)|242|(1:244)|245|(1:247)|248|249))(1:256)|254|249)|250|(1:252)|253|7|(1:9)|10|11|12|(1:14)(1:143)|15|16|17|18|19|(2:23|24)|27|(5:108|109|(1:138)(2:113|(1:137)(1:117))|118|(2:121|(6:123|(4:125|126|(1:130)|131)|133|126|(2:128|130)|131)(6:134|(4:136|126|(0)|131)|133|126|(0)|131)))(2:29|(3:33|34|(6:36|(4:38|39|(1:43)|44)|46|39|(2:41|43)|44)(6:47|(4:49|39|(0)|44)|46|39|(0)|44)))|51|(21:55|(1:57)(2:98|(19:100|(1:60)|61|(2:63|(12:89|67|(1:69)(1:88)|70|(1:72)(1:87)|73|74|(1:76)|77|(1:79)|80|(3:82|(1:84)|85)(1:86))(12:65|67|(0)(0)|70|(0)(0)|73|74|(0)|77|(0)|80|(0)(0)))|91|(1:93)(1:97)|94|(1:96)|67|(0)(0)|70|(0)(0)|73|74|(0)|77|(0)|80|(0)(0))(1:101))|58|(0)|61|(0)|91|(0)(0)|94|(0)|67|(0)(0)|70|(0)(0)|73|74|(0)|77|(0)|80|(0)(0))|102|(2:104|105)(1:107)))(6:176|(2:178|(1:180)(1:187))(1:188)|181|(1:183)|184|(1:186))))(1:5)|6|7|(0)|10|11|12|(0)(0)|15|16|17|18|19|(3:21|23|24)|27|(0)(0)|51|(22:53|55|(0)(0)|58|(0)|61|(0)|91|(0)(0)|94|(0)|67|(0)(0)|70|(0)(0)|73|74|(0)|77|(0)|80|(0)(0))|102|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x03f6, code lost:
    
        r2 = z21.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x03e0, code lost:
    
        r4 = z21.a;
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
    @Override // sx3, android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onDraw(Canvas canvas) {
        float e;
        Canvas canvas2;
        float f;
        float f2;
        Field field;
        gx3 gx3Var;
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
        if (length() == 0 || this.W0) {
            cz czVar = this.q1;
            if (czVar == null) {
                canvas2 = canvas;
                e = 0.0f;
            } else {
                e = ((sn) czVar.d).e(czVar.b);
                if (e <= 0.0f || (!this.D0 && this.E0 == 0.0f)) {
                    canvas2 = canvas;
                } else {
                    this.q1.d(canvas, getPaddingLeft(), getMeasuredWidth() - getPaddingRight(), ((getMeasuredHeight() + getPaddingTop()) - getPaddingBottom()) / 2.0f, getPaint().getTextSize(), this.B0, this.p1, (int) (Color.alpha(r7) * this.E0));
                    canvas2 = canvas;
                }
            }
            boolean z4 = this.D0;
            float f6 = this.E0;
            if (!z4 ? f6 != 0.0f : f6 != 1.0f) {
                long currentTimeMillis = System.currentTimeMillis();
                long j = currentTimeMillis - this.F0;
                if (j < 0 || j > 17) {
                    j = 17;
                }
                this.F0 = currentTimeMillis;
                boolean z5 = this.D0;
                float f7 = this.E0;
                if (z5) {
                    float f8 = (j / 150.0f) + f7;
                    this.E0 = f8;
                    if (f8 > 1.0f) {
                        this.E0 = 1.0f;
                    }
                } else {
                    float f9 = f7 - (j / 150.0f);
                    this.E0 = f9;
                    if (f9 < 0.0f) {
                        this.E0 = 0.0f;
                    }
                }
                invalidate();
            }
            float f10 = (1.0f - e) * this.E0;
            if (f10 > 0.0f) {
                fx3 fx3Var = this.x0;
                if (fx3Var != null && !TextUtils.isEmpty(fx3Var.i) && (this.D0 || this.E0 != 0.0f)) {
                    fx3 fx3Var2 = this.y0;
                    fx3 fx3Var3 = this.x0;
                    if (fx3Var2 == null) {
                        fx3Var3.O = 0.0f;
                        fx3Var3.invalidateSelf();
                    } else if (this.y0.c() + fx3Var3.c() < getMeasuredWidth()) {
                        canvas2.save();
                        canvas2.translate(this.x0.c() + (this.y0.c() - getMeasuredWidth()), 0.0f);
                        this.y0.C = (int) (Color.alpha(this.B0) * f10);
                        this.y0.draw(canvas2);
                        canvas2.restore();
                        fx3 fx3Var4 = this.x0;
                        fx3Var4.O = 0.0f;
                        fx3Var4.invalidateSelf();
                    } else {
                        canvas2.save();
                        canvas2.translate(this.h0, 0.0f);
                        this.y0.C = (int) (Color.alpha(this.B0) * f10);
                        this.y0.draw(canvas2);
                        canvas2.restore();
                        fx3 fx3Var5 = this.x0;
                        fx3Var5.O = (this.y0.c() + nm.M(2.0f)) - this.h0;
                        fx3Var5.invalidateSelf();
                    }
                    this.x0.C = (int) (Color.alpha(this.B0) * f10);
                    Shader shader = this.x0.a.getShader();
                    LinearGradient linearGradient = this.p1;
                    if (linearGradient != null) {
                        this.x0.a.setShader(linearGradient);
                    }
                    this.x0.draw(canvas2);
                    if (this.p1 != null) {
                        this.x0.a.setShader(shader);
                    }
                } else if (this.s0 != null && (this.D0 || this.E0 != 0.0f)) {
                    int color = getPaint().getColor();
                    canvas2.save();
                    float lineLeft = this.s0.getLineLeft(0);
                    float lineWidth = this.s0.getLineWidth(0);
                    int i5 = lineLeft != 0.0f ? (int) (0.0f - lineLeft) : 0;
                    if (this.J0 && fj6.a0) {
                        float scrollX = getScrollX() + i5 + (getMeasuredWidth() - lineWidth);
                        this.t0 = scrollX;
                        canvas2.translate(scrollX, (this.P0 - this.s0.getHeight()) - nm.M(7.0f));
                    } else {
                        float scrollX2 = getScrollX() + i5 + this.o1;
                        this.t0 = scrollX2;
                        canvas2.translate(scrollX2, (this.P0 - this.s0.getHeight()) - nm.N(7.0f));
                    }
                    if (this.W0) {
                        float f11 = 1.0f - (this.a1 * 0.3f);
                        if (this.J0 && fj6.a0) {
                            float f12 = lineWidth + lineLeft;
                            canvas2.translate(f12 - (f12 * f11), 0.0f);
                        } else if (lineLeft != 0.0f) {
                            canvas2.translate((1.0f - f11) * lineLeft, 0.0f);
                        }
                        canvas2.scale(f11, f11);
                        canvas2.translate(0.0f, (-nm.M(22.0f)) * this.a1);
                        getPaint().setColor(so2.f(this.a1, this.B0, this.C0));
                    } else {
                        getPaint().setColor(this.B0);
                        getPaint().setAlpha((int) ((Color.alpha(this.B0) / 255.0f) * f10 * 255.0f));
                    }
                    Shader shader2 = getPaint().getShader();
                    if (this.p1 != null && !this.W0) {
                        getPaint().setShader(this.p1);
                    }
                    uob uobVar = this.g0;
                    if (uobVar == null || !uobVar.e) {
                        f = 150.0f;
                        f2 = 2.0f;
                        d dVar = this.w0;
                        if (dVar != null) {
                            dVar.a(canvas2, new ah3(this, canvas2, (byte) 26));
                        } else {
                            this.s0.draw(canvas2);
                        }
                    } else {
                        canvas2.save();
                        canvas2.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
                        uob uobVar2 = this.g0;
                        TextPaint paint = getPaint();
                        EditTextBoldCursor editTextBoldCursor = uobVar2.a;
                        if (uobVar2.e) {
                            float f13 = uobVar2.h;
                            boolean z6 = uobVar2.f;
                            float f14 = uobVar2.i;
                            if (!z6) {
                                f14 = 1.0f - f14;
                            }
                            float f15 = f13 * f14;
                            int alpha = paint.getAlpha();
                            if (uobVar2.d != null) {
                                canvas2.save();
                                canvas2.translate(f15, 0.0f);
                                uobVar2.d.draw(canvas2);
                                canvas2.restore();
                            }
                            if (uobVar2.b != null) {
                                boolean z7 = uobVar2.f;
                                f = 150.0f;
                                float f16 = uobVar2.i;
                                if (z7) {
                                    f16 = 1.0f - f16;
                                }
                                canvas2.save();
                                paint.setAlpha((int) (alpha * f16));
                                canvas2.translate(f15, 0.0f);
                                if (uobVar2.g) {
                                    float f17 = (f16 * 0.1f) + 0.9f;
                                    canvas2.scale(f17, f17, f15, editTextBoldCursor.getMeasuredHeight() / 2.0f);
                                }
                                uobVar2.b.draw(canvas2);
                                canvas2.restore();
                                paint.setAlpha(alpha);
                            } else {
                                f = 150.0f;
                            }
                            if (uobVar2.c != null) {
                                boolean z8 = uobVar2.f;
                                float f18 = uobVar2.i;
                                if (!z8) {
                                    f18 = 1.0f - f18;
                                }
                                canvas2.save();
                                float f19 = alpha;
                                f2 = 2.0f;
                                boolean z9 = uobVar2.f;
                                float f20 = uobVar2.i;
                                if (!z9) {
                                    f20 = 1.0f - f20;
                                }
                                paint.setAlpha((int) (f19 * f20));
                                canvas2.translate(f15, 0.0f);
                                if (uobVar2.g) {
                                    float f21 = (f18 * 0.1f) + 0.9f;
                                    canvas2.scale(f21, f21, f15, editTextBoldCursor.getMeasuredHeight() / 2.0f);
                                }
                                uobVar2.c.draw(canvas2);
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
                    if (this.p1 != null) {
                        getPaint().setShader(shader2);
                    }
                    getPaint().setColor(color);
                    canvas2.restore();
                    if (this.D1) {
                        canvas2.saveLayerAlpha((getPaddingLeft() + getScrollX()) - this.H1, 0.0f, ((getWidth() + getScrollX()) - getPaddingRight()) + this.H1, getHeight(), ex7.d4, 31);
                    }
                    int extendedPaddingTop = getExtendedPaddingTop();
                    this.p0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    field2 = K1;
                    if (field2 == null) {
                        this.p0 = field2.getInt(this);
                        K1.set(this, 0);
                    } else {
                        this.p0 = getScrollX();
                    }
                    this.n0 = 1;
                    this.o0 = 1;
                    canvas2.save();
                    canvas2.translate(0.0f, extendedPaddingTop);
                    this.h1 = true;
                    super.onDraw(canvas);
                    this.h1 = false;
                    field = K1;
                    if (field != null && (i4 = this.p0) != Integer.MAX_VALUE) {
                        try {
                            field.set(this, Integer.valueOf(i4));
                        } catch (Exception unused) {
                            boolean z10 = z21.a;
                        }
                    }
                    canvas2.restore();
                    gx3Var = this.i1;
                    GradientDrawable gradientDrawable = this.f0;
                    Rect rect = this.r0;
                    if (gx3Var != null) {
                        try {
                            Field field3 = J1;
                            if (field3 == null || (obj = this.e0) == null) {
                                z = this.K0;
                                this.K0 = false;
                            } else {
                                z = (SystemClock.uptimeMillis() - field3.getLong(obj)) % 1000 < 500 && isFocused();
                            }
                            if (this.G0 && z) {
                                canvas2.save();
                                if (M1 != null) {
                                    if ((getGravity() & ex7.w1) != 48) {
                                        totalPaddingTop = ((Integer) M1.invoke(this, Boolean.TRUE)).intValue();
                                        canvas2.translate(getPaddingLeft(), getExtendedPaddingTop() + totalPaddingTop);
                                        Layout layout = getLayout();
                                        int lineForOffset = layout.getLineForOffset(getSelectionStart());
                                        int lineCount = layout.getLineCount();
                                        z();
                                        Rect bounds = gradientDrawable.getBounds();
                                        rect.left = bounds.left;
                                        rect.right = bounds.left + nm.M(this.I0);
                                        i = bounds.bottom;
                                        rect.bottom = i;
                                        rect.top = bounds.top;
                                        f3 = this.q0;
                                        if (f3 != 0.0f && lineForOffset < lineCount - 1) {
                                            rect.bottom = (int) (i - f3);
                                        }
                                        int centerY = rect.centerY();
                                        int i6 = this.m0;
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
                                    rect.right = bounds2.left + nm.M(this.I0);
                                    i = bounds2.bottom;
                                    rect.bottom = i;
                                    rect.top = bounds2.top;
                                    f3 = this.q0;
                                    if (f3 != 0.0f) {
                                        rect.bottom = (int) (i - f3);
                                    }
                                    int centerY2 = rect.centerY();
                                    int i62 = this.m0;
                                    int i72 = centerY2 - (i62 / 2);
                                    rect.top = i72;
                                    rect.bottom = i72 + i62;
                                    gradientDrawable.setBounds(rect);
                                    y(canvas2, rect);
                                    n(canvas2, gradientDrawable);
                                    canvas2.restore();
                                } else {
                                    if ((getGravity() & ex7.w1) != 48) {
                                        totalPaddingTop = getTotalPaddingTop() - getExtendedPaddingTop();
                                        canvas2.translate(getPaddingLeft(), getExtendedPaddingTop() + totalPaddingTop);
                                        Layout layout22 = getLayout();
                                        int lineForOffset22 = layout22.getLineForOffset(getSelectionStart());
                                        int lineCount22 = layout22.getLineCount();
                                        z();
                                        Rect bounds22 = gradientDrawable.getBounds();
                                        rect.left = bounds22.left;
                                        rect.right = bounds22.left + nm.M(this.I0);
                                        i = bounds22.bottom;
                                        rect.bottom = i;
                                        rect.top = bounds22.top;
                                        f3 = this.q0;
                                        if (f3 != 0.0f) {
                                        }
                                        int centerY22 = rect.centerY();
                                        int i622 = this.m0;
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
                                    rect.right = bounds222.left + nm.M(this.I0);
                                    i = bounds222.bottom;
                                    rect.bottom = i;
                                    rect.top = bounds222.top;
                                    f3 = this.q0;
                                    if (f3 != 0.0f) {
                                    }
                                    int centerY222 = rect.centerY();
                                    int i6222 = this.m0;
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
                            boolean z11 = z21.a;
                        }
                    } else if (this.K0 && this.G0) {
                        try {
                            canvas2.save();
                            if (M1 != null) {
                                if ((getGravity() & ex7.w1) != 48) {
                                    totalPaddingTop2 = ((Integer) M1.invoke(this, Boolean.TRUE)).intValue();
                                    canvas2.translate(getPaddingLeft(), getExtendedPaddingTop() + totalPaddingTop2);
                                    Layout layout3 = getLayout();
                                    int lineForOffset3 = layout3.getLineForOffset(getSelectionStart());
                                    int lineCount3 = layout3.getLineCount();
                                    z();
                                    Rect bounds3 = gradientDrawable.getBounds();
                                    rect.left = bounds3.left;
                                    rect.right = bounds3.left + nm.M(this.I0);
                                    i3 = bounds3.bottom;
                                    rect.bottom = i3;
                                    rect.top = bounds3.top;
                                    f5 = this.q0;
                                    if (f5 != 0.0f && lineForOffset3 < lineCount3 - 1) {
                                        rect.bottom = (int) (i3 - f5);
                                    }
                                    int centerY3 = rect.centerY();
                                    int i8 = this.m0;
                                    int i9 = centerY3 - (i8 / 2);
                                    rect.top = i9;
                                    rect.bottom = i9 + i8;
                                    gradientDrawable.setBounds(rect);
                                    y(canvas2, rect);
                                    n(canvas2, gradientDrawable);
                                    canvas2.restore();
                                    this.K0 = false;
                                }
                                totalPaddingTop2 = 0;
                                canvas2.translate(getPaddingLeft(), getExtendedPaddingTop() + totalPaddingTop2);
                                Layout layout32 = getLayout();
                                int lineForOffset32 = layout32.getLineForOffset(getSelectionStart());
                                int lineCount32 = layout32.getLineCount();
                                z();
                                Rect bounds32 = gradientDrawable.getBounds();
                                rect.left = bounds32.left;
                                rect.right = bounds32.left + nm.M(this.I0);
                                i3 = bounds32.bottom;
                                rect.bottom = i3;
                                rect.top = bounds32.top;
                                f5 = this.q0;
                                if (f5 != 0.0f) {
                                    rect.bottom = (int) (i3 - f5);
                                }
                                int centerY32 = rect.centerY();
                                int i82 = this.m0;
                                int i92 = centerY32 - (i82 / 2);
                                rect.top = i92;
                                rect.bottom = i92 + i82;
                                gradientDrawable.setBounds(rect);
                                y(canvas2, rect);
                                n(canvas2, gradientDrawable);
                                canvas2.restore();
                                this.K0 = false;
                            } else {
                                if ((getGravity() & ex7.w1) != 48) {
                                    totalPaddingTop2 = getTotalPaddingTop() - getExtendedPaddingTop();
                                    canvas2.translate(getPaddingLeft(), getExtendedPaddingTop() + totalPaddingTop2);
                                    Layout layout322 = getLayout();
                                    int lineForOffset322 = layout322.getLineForOffset(getSelectionStart());
                                    int lineCount322 = layout322.getLineCount();
                                    z();
                                    Rect bounds322 = gradientDrawable.getBounds();
                                    rect.left = bounds322.left;
                                    rect.right = bounds322.left + nm.M(this.I0);
                                    i3 = bounds322.bottom;
                                    rect.bottom = i3;
                                    rect.top = bounds322.top;
                                    f5 = this.q0;
                                    if (f5 != 0.0f) {
                                    }
                                    int centerY322 = rect.centerY();
                                    int i822 = this.m0;
                                    int i922 = centerY322 - (i822 / 2);
                                    rect.top = i922;
                                    rect.bottom = i922 + i822;
                                    gradientDrawable.setBounds(rect);
                                    y(canvas2, rect);
                                    n(canvas2, gradientDrawable);
                                    canvas2.restore();
                                    this.K0 = false;
                                }
                                totalPaddingTop2 = 0;
                                canvas2.translate(getPaddingLeft(), getExtendedPaddingTop() + totalPaddingTop2);
                                Layout layout3222 = getLayout();
                                int lineForOffset3222 = layout3222.getLineForOffset(getSelectionStart());
                                int lineCount3222 = layout3222.getLineCount();
                                z();
                                Rect bounds3222 = gradientDrawable.getBounds();
                                rect.left = bounds3222.left;
                                rect.right = bounds3222.left + nm.M(this.I0);
                                i3 = bounds3222.bottom;
                                rect.bottom = i3;
                                rect.top = bounds3222.top;
                                f5 = this.q0;
                                if (f5 != 0.0f) {
                                }
                                int centerY3222 = rect.centerY();
                                int i8222 = this.m0;
                                int i9222 = centerY3222 - (i8222 / 2);
                                rect.top = i9222;
                                rect.bottom = i9222 + i8222;
                                gradientDrawable.setBounds(rect);
                                y(canvas2, rect);
                                n(canvas2, gradientDrawable);
                                canvas2.restore();
                                this.K0 = false;
                            }
                        } catch (Throwable unused3) {
                            boolean z12 = z21.a;
                        }
                    }
                    if (this.L0 && this.M0 != 0) {
                        int M = nm.M(1.0f);
                        z2 = this.Q0;
                        isEmpty = TextUtils.isEmpty(this.A0);
                        Paint paint2 = this.j0;
                        if (isEmpty) {
                            paint2.setColor(this.O0);
                            M = nm.M(f2);
                            this.Q0 = false;
                        } else if (isFocused()) {
                            this.Q0 = true;
                            z3 = true;
                            if (z3 != z2) {
                                this.S0 = SystemClock.elapsedRealtime();
                                this.T0 = this.R0;
                            }
                            elapsedRealtime = (SystemClock.elapsedRealtime() - this.S0) / f;
                            if (elapsedRealtime >= 1.0f) {
                                boolean z13 = this.Q0;
                                float f22 = this.R0;
                                if (z13) {
                                    int measuredHeight = this.v0 ? getMeasuredHeight() - nm.M(f2) : Math.min(Math.max(0, (getPaddingTop() + (getPaddingBottom() + ((getLayout() == null ? 0 : getLayout().getHeight()) - getMeasuredHeight()))) - getScrollY()), nm.M(f2)) + getScrollY() + ((int) this.P0);
                                    i2 = this.n1;
                                    if (i2 < 0) {
                                    }
                                    int i10 = i2;
                                    int max = Math.max(i10, getMeasuredWidth() - i10) << 1;
                                    if (this.R0 < 1.0f) {
                                    }
                                    f4 = this.R0;
                                    if (f4 > 0.0f) {
                                    }
                                } else {
                                    int measuredHeight2 = this.v0 ? getMeasuredHeight() - nm.M(f2) : Math.min(Math.max(0, (getPaddingTop() + (getPaddingBottom() + ((getLayout() == null ? 0 : getLayout().getHeight()) - getMeasuredHeight()))) - getScrollY()), nm.M(f2)) + getScrollY() + ((int) this.P0);
                                    i2 = this.n1;
                                    if (i2 < 0) {
                                        i2 = getMeasuredWidth() / 2;
                                    }
                                    int i102 = i2;
                                    int max2 = Math.max(i102, getMeasuredWidth() - i102) << 1;
                                    if (this.R0 < 1.0f) {
                                        canvas2.drawRect(getScrollX(), measuredHeight2 - M, getMeasuredWidth() + getScrollX(), measuredHeight2, this.j0);
                                    }
                                    f4 = this.R0;
                                    if (f4 > 0.0f) {
                                        float interpolation = i63.j.getInterpolation(f4);
                                        if (this.Q0) {
                                            this.U0 = max2 * interpolation;
                                            interpolation = 1.0f;
                                        }
                                        int M2 = (int) (interpolation * nm.M(f2));
                                        float f23 = i102;
                                        canvas2 = canvas;
                                        canvas2.drawRect(getScrollX() + Math.max(0.0f, f23 - (this.U0 / f2)), measuredHeight2 - M2, getScrollX() + Math.min((this.U0 / f2) + f23, getMeasuredWidth()), measuredHeight2, this.k0);
                                    } else {
                                        canvas2 = canvas;
                                    }
                                }
                            }
                            this.R0 = nm.V1(this.T0, this.Q0 ? 1.0f : 0.0f, Math.max(0.0f, Math.min(1.0f, elapsedRealtime)));
                            if (elapsedRealtime < 1.0f) {
                                invalidate();
                            }
                            int measuredHeight22 = this.v0 ? getMeasuredHeight() - nm.M(f2) : Math.min(Math.max(0, (getPaddingTop() + (getPaddingBottom() + ((getLayout() == null ? 0 : getLayout().getHeight()) - getMeasuredHeight()))) - getScrollY()), nm.M(f2)) + getScrollY() + ((int) this.P0);
                            i2 = this.n1;
                            if (i2 < 0) {
                            }
                            int i1022 = i2;
                            int max22 = Math.max(i1022, getMeasuredWidth() - i1022) << 1;
                            if (this.R0 < 1.0f) {
                            }
                            f4 = this.R0;
                            if (f4 > 0.0f) {
                            }
                        } else {
                            paint2.setColor(this.M0);
                            this.Q0 = false;
                        }
                        z3 = false;
                        if (z3 != z2) {
                        }
                        elapsedRealtime = (SystemClock.elapsedRealtime() - this.S0) / f;
                        if (elapsedRealtime >= 1.0f) {
                        }
                        this.R0 = nm.V1(this.T0, this.Q0 ? 1.0f : 0.0f, Math.max(0.0f, Math.min(1.0f, elapsedRealtime)));
                        if (elapsedRealtime < 1.0f) {
                        }
                        int measuredHeight222 = this.v0 ? getMeasuredHeight() - nm.M(f2) : Math.min(Math.max(0, (getPaddingTop() + (getPaddingBottom() + ((getLayout() == null ? 0 : getLayout().getHeight()) - getMeasuredHeight()))) - getScrollY()), nm.M(f2)) + getScrollY() + ((int) this.P0);
                        i2 = this.n1;
                        if (i2 < 0) {
                        }
                        int i10222 = i2;
                        int max222 = Math.max(i10222, getMeasuredWidth() - i10222) << 1;
                        if (this.R0 < 1.0f) {
                        }
                        f4 = this.R0;
                        if (f4 > 0.0f) {
                        }
                    }
                    if (this.D1) {
                        return;
                    }
                    canvas2.save();
                    canvas2.translate(getScrollX(), 0.0f);
                    this.E1.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                    this.G1.reset();
                    this.F1.setLocalMatrix(this.G1);
                    canvas2.drawRect(getPaddingLeft() - this.H1, 0.0f, getPaddingLeft(), getHeight(), this.E1);
                    this.G1.reset();
                    this.G1.postScale(-1.0f, 1.0f, this.H1 / f2, 0.0f);
                    this.G1.postTranslate(getWidth() - getPaddingRight(), 0.0f);
                    this.F1.setLocalMatrix(this.G1);
                    canvas.drawRect(getWidth() - getPaddingRight(), 0.0f, (getWidth() - getPaddingRight()) + this.H1, getHeight(), this.E1);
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
        if (this.D1) {
        }
        int extendedPaddingTop2 = getExtendedPaddingTop();
        this.p0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        field2 = K1;
        if (field2 == null) {
        }
        this.n0 = 1;
        this.o0 = 1;
        canvas2.save();
        canvas2.translate(0.0f, extendedPaddingTop2);
        this.h1 = true;
        super.onDraw(canvas);
        this.h1 = false;
        field = K1;
        if (field != null) {
            field.set(this, Integer.valueOf(i4));
        }
        canvas2.restore();
        gx3Var = this.i1;
        GradientDrawable gradientDrawable2 = this.f0;
        Rect rect2 = this.r0;
        if (gx3Var != null) {
        }
        if (this.L0) {
            int M3 = nm.M(1.0f);
            z2 = this.Q0;
            isEmpty = TextUtils.isEmpty(this.A0);
            Paint paint22 = this.j0;
            if (isEmpty) {
            }
            z3 = false;
            if (z3 != z2) {
            }
            elapsedRealtime = (SystemClock.elapsedRealtime() - this.S0) / f;
            if (elapsedRealtime >= 1.0f) {
            }
            this.R0 = nm.V1(this.T0, this.Q0 ? 1.0f : 0.0f, Math.max(0.0f, Math.min(1.0f, elapsedRealtime)));
            if (elapsedRealtime < 1.0f) {
            }
            int measuredHeight2222 = this.v0 ? getMeasuredHeight() - nm.M(f2) : Math.min(Math.max(0, (getPaddingTop() + (getPaddingBottom() + ((getLayout() == null ? 0 : getLayout().getHeight()) - getMeasuredHeight()))) - getScrollY()), nm.M(f2)) + getScrollY() + ((int) this.P0);
            i2 = this.n1;
            if (i2 < 0) {
            }
            int i102222 = i2;
            int max2222 = Math.max(i102222, getMeasuredWidth() - i102222) << 1;
            if (this.R0 < 1.0f) {
            }
            f4 = this.R0;
            if (f4 > 0.0f) {
            }
        }
        if (this.D1) {
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onFocusChanged(boolean z, int i, Rect rect) {
        try {
            super.onFocusChanged(z, i, rect);
        } catch (Exception e) {
            ug4.g(e, true);
        }
        l(true);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.EditText");
        if (this.s0 != null) {
            if (getText().length() <= 0) {
                accessibilityNodeInfo.setText(this.s0.getText());
            } else {
                new v4(accessibilityNodeInfo).l(this.s0.getText());
            }
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int measuredHeight = getMeasuredHeight() + (getMeasuredWidth() << 16);
        fx3 fx3Var = this.x0;
        if (fx3Var != null) {
            fx3Var.setBounds(getPaddingLeft(), getPaddingTop(), getMeasuredWidth() - getPaddingRight(), getMeasuredHeight() - getPaddingBottom());
        }
        fx3 fx3Var2 = this.y0;
        if (fx3Var2 != null) {
            fx3Var2.setBounds(getPaddingLeft(), getPaddingTop(), getMeasuredWidth() - getPaddingRight(), getMeasuredHeight() - getPaddingBottom());
        }
        StaticLayout staticLayout = this.s0;
        if (staticLayout == null || this.x0 != null) {
            this.P0 = getMeasuredHeight() - nm.M(2.0f);
        } else {
            if (this.g1 != measuredHeight) {
                t(this.z0, false, staticLayout.getPaint());
            }
            if (this.u0) {
                this.P0 = ((((((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom()) - this.s0.getHeight()) / 2.0f) + (getPaddingTop() + getExtendedPaddingTop())) + this.s0.getHeight()) - nm.M(1.0f);
            } else {
                this.P0 = ((getMeasuredHeight() - this.s0.getHeight()) / 2.0f) + this.s0.getHeight() + nm.M(6.0f);
            }
        }
        this.g1 = measuredHeight;
    }

    @Override // android.widget.TextView, android.view.View
    public void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        if (i != i3) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
    }

    @Override // sx3, android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        if (!this.W0 || this.X0) {
            return;
        }
        l(true);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.n1 = (int) motionEvent.getX();
        }
        return super.onTouchEvent(motionEvent);
    }

    public final StaticLayout p(int i) {
        if (TextUtils.isEmpty(this.A0)) {
            return null;
        }
        return new StaticLayout(this.A0, this.l0, i, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
    }

    @Override // android.view.View
    public final boolean postDelayed(Runnable runnable, long j) {
        if (Build.VERSION.SDK_INT < 29 || runnable == null || j != 500 || !"android.widget.Editor$Blink".equals(runnable.getClass().getName()) || Looper.myLooper() != Looper.getMainLooper()) {
            return super.postDelayed(runnable, j);
        }
        ej2.e().c(2, runnable);
        return true;
    }

    public final void q() {
        invalidate();
        if (isHardwareAccelerated()) {
            try {
                if (P1 != null) {
                    Object obj = this.e0;
                    if (obj == null) {
                        obj = I1.get(this);
                        this.e0 = obj;
                    }
                    if (obj != null) {
                        P1.invoke(obj, null);
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    public final void r(CharSequence charSequence) {
        cz czVar = this.q1;
        if (czVar == null) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            }
            czVar = new cz(this, getPaint().getTextSize());
            this.q1 = czVar;
        }
        czVar.i(charSequence, true);
    }

    @Override // android.view.View
    public final boolean removeCallbacks(Runnable runnable) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            ej2.e().i(runnable);
        }
        return super.removeCallbacks(runnable);
    }

    @Override // android.widget.TextView
    public final void removeTextChangedListener(TextWatcher textWatcher) {
        this.j1.remove(textWatcher);
        if (this.k1) {
            return;
        }
        super.removeTextChangedListener(textWatcher);
    }

    public final void s(CharSequence charSequence, boolean z) {
        t(charSequence, z, getPaint());
    }

    public void setActiveLineColor(int i) {
        this.N0 = i;
        this.k0.setColor(i);
        invalidate();
    }

    public void setAllowDrawCursor(boolean z) {
        this.G0 = z;
        invalidate();
    }

    public void setBlurredBackgroundDrawableViewFactory(kn0 kn0Var) {
        this.w1 = kn0Var;
    }

    public void setCursorColor(int i) {
        this.l1 = i;
        gx3 gx3Var = this.i1;
        if (gx3Var != null) {
            gx3Var.getPaint().setColor(i);
        }
        GradientDrawable gradientDrawable = this.f0;
        if (gradientDrawable != null) {
            gradientDrawable.setColor(i);
        }
        invalidate();
    }

    public void setCursorSize(int i) {
        this.m0 = i;
    }

    public void setCursorWidth(float f) {
        this.I0 = f;
    }

    public void setEllipsizeByGradient(boolean z) {
        this.D1 = z;
        if (z) {
            this.H1 = nm.M(12.0f);
            this.E1 = new Paint(1);
            LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, this.H1, 0.0f, new int[]{-1, 16777215}, new float[]{0.4f, 1.0f}, Shader.TileMode.CLAMP);
            this.F1 = linearGradient;
            this.E1.setShader(linearGradient);
            this.G1 = new Matrix();
        }
    }

    public void setErrorLineColor(int i) {
        this.O0 = i;
        this.l0.setColor(i);
        invalidate();
    }

    public void setErrorText(CharSequence charSequence) {
        if (TextUtils.equals(charSequence, this.A0)) {
            return;
        }
        this.A0 = charSequence;
        requestLayout();
    }

    public void setForceCursorEnd(boolean z) {
        this.H0 = z;
        invalidate();
    }

    public void setHandlesColor(int i) {
        if (Build.VERSION.SDK_INT < 29 || n6i.b() || this.B1 == i) {
            return;
        }
        this.B1 = i;
        this.A1 = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
        A(this.x1, false);
        A(this.y1, false);
        A(this.z1, false);
    }

    public void setHeaderAnimationProgress(float f) {
        this.a1 = f;
        invalidate();
    }

    public void setHeaderHintColor(int i) {
        this.C0 = i;
        invalidate();
    }

    public void setHintColor(int i) {
        this.B0 = i;
        fx3 fx3Var = this.x0;
        if (fx3Var != null) {
            fx3Var.u(i);
        }
        fx3 fx3Var2 = this.y0;
        if (fx3Var2 != null) {
            fx3Var2.u(this.B0);
        }
        invalidate();
    }

    public void setHintRightOffset(int i) {
        float f = i;
        if (this.h0 == f) {
            return;
        }
        this.h0 = f;
        invalidate();
    }

    public void setHintText(CharSequence charSequence) {
        t(charSequence, false, getPaint());
    }

    public void setLineColor(int i) {
        this.M0 = i;
        invalidate();
    }

    @Override // android.widget.TextView
    public final void setLineSpacing(float f, float f2) {
        super.setLineSpacing(f, f2);
        this.q0 = f;
    }

    public void setNextSetTextAnimated(boolean z) {
        this.V0 = z;
    }

    public void setOnPremiumMenuLockClickListener(Runnable runnable) {
        this.C1 = runnable;
    }

    @Override // android.widget.EditText
    public final void setSelection(int i, int i2) {
        try {
            super.setSelection(i, i2);
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    public void setSupportRtlHint(boolean z) {
        this.J0 = z;
    }

    @Override // sx3, android.widget.EditText, android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(charSequence, bufferType);
        l(this.V0);
        this.V0 = false;
    }

    @Override // android.widget.TextView
    public void setTextSelectHandle(Drawable drawable) {
        Drawable A = A(drawable, true);
        this.z1 = A;
        super.setTextSelectHandle(A);
    }

    @Override // android.widget.TextView
    public void setTextSelectHandleLeft(Drawable drawable) {
        Drawable A = A(drawable, true);
        this.x1 = A;
        super.setTextSelectHandleLeft(A);
    }

    @Override // android.widget.TextView
    public void setTextSelectHandleRight(Drawable drawable) {
        Drawable A = A(drawable, true);
        this.y1 = A;
        super.setTextSelectHandleRight(A);
    }

    @Override // android.widget.TextView
    public void setTextSize(int i, float f) {
        fx3 fx3Var = this.x0;
        if (fx3Var != null) {
            fx3Var.w(nm.M(f));
        }
        fx3 fx3Var2 = this.y0;
        if (fx3Var2 != null) {
            fx3Var2.w(nm.M(f));
        }
        super.setTextSize(i, f);
    }

    public void setTransformHintToHeader(boolean z) {
        if (this.W0 != z) {
            this.W0 = z;
            AnimatorSet animatorSet = this.Z0;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.Z0 = null;
            }
        }
    }

    public void setTransformHintToHeaderOnFocus(boolean z) {
        if (this.X0 == z) {
            return;
        }
        this.X0 = z;
        l(false);
    }

    public void setWindowView(View view) {
        this.e1 = view;
    }

    @Override // android.view.View
    public ActionMode startActionMode(ActionMode.Callback callback) {
        if (this.e1 == null && this.f1 == null) {
            return super.startActionMode(callback);
        }
        up4 up4Var = this.c1;
        if (up4Var != null) {
            up4Var.finish();
        }
        m();
        Context context = getContext();
        View view = this.e1;
        if (view == null) {
            view = this.f1;
        }
        er4 er4Var = new er4(context, view, getActionModeStyle(), getResourcesProvider(), this.w1);
        this.b1 = er4Var;
        er4Var.j = this.C1;
        er4Var.k = new wh0(this, (byte) 2);
        up4 up4Var2 = new up4(getContext(), new hx3(this, callback), this, this.b1);
        this.c1 = up4Var2;
        this.d1 = new ec(this, (byte) 7);
        callback.onCreateActionMode(up4Var2, up4Var2.c);
        up4 up4Var3 = this.c1;
        o(up4Var3, up4Var3.c);
        this.c1.invalidate();
        getViewTreeObserver().addOnPreDrawListener(this.d1);
        invalidate();
        return this.c1;
    }

    public final void t(CharSequence charSequence, boolean z, TextPaint textPaint) {
        TextPaint textPaint2;
        String charSequence2;
        String charSequence3;
        boolean z2;
        CharSequence charSequence4 = charSequence;
        fx3 fx3Var = this.x0;
        byte b = 1;
        if (fx3Var != null) {
            fx3Var.t(charSequence4, !fj6.a0, true);
            return;
        }
        if (charSequence4 == null) {
            charSequence4 = "";
        }
        CharSequence charSequence5 = charSequence4;
        boolean z3 = getMeasuredWidth() == 0 ? false : z;
        uob uobVar = this.g0;
        if (z3) {
            if (uobVar == null) {
                uobVar = new uob(this);
                this.g0 = uobVar;
            }
            uob uobVar2 = uobVar;
            StaticLayout staticLayout = this.s0;
            CharSequence charSequence6 = this.z0;
            if (staticLayout != null && !charSequence6.equals(charSequence5)) {
                ValueAnimator valueAnimator = uobVar2.j;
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
                        spannableStringBuilder2.setSpan(new c03(b), 0, indexOf, 0);
                    }
                    if (charSequence3.length() + indexOf != charSequence2.length()) {
                        spannableStringBuilder2.setSpan(new c03(b), charSequence3.length() + indexOf, charSequence2.length(), 0);
                    }
                    spannableStringBuilder.setSpan(new c03(b), indexOf, charSequence3.length() + indexOf, 0);
                    int M = nm.M(400.0f);
                    Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                    uobVar2.b = new StaticLayout(spannableStringBuilder, textPaint, M, alignment, 1.0f, 0.0f, false);
                    StaticLayout staticLayout2 = new StaticLayout(spannableStringBuilder2, textPaint, nm.M(400.0f), alignment, 1.0f, 0.0f, false);
                    uobVar2.d = staticLayout2;
                    uobVar2.e = true;
                    uobVar2.f = z2;
                    uobVar2.h = indexOf == 0 ? 0.0f : -staticLayout2.getPrimaryHorizontal(indexOf);
                    uobVar2.c = null;
                    uobVar2.g = false;
                } else {
                    int M2 = nm.M(400.0f);
                    Layout.Alignment alignment2 = Layout.Alignment.ALIGN_NORMAL;
                    uobVar2.b = new StaticLayout(charSequence5, textPaint, M2, alignment2, 1.0f, 0.0f, false);
                    uobVar2.c = new StaticLayout(charSequence6, textPaint, nm.M(400.0f), alignment2, 1.0f, 0.0f, false);
                    uobVar2.d = null;
                    uobVar2.e = true;
                    uobVar2.g = true;
                    uobVar2.h = 0.0f;
                }
                uobVar2.i = 0.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                uobVar2.j = ofFloat;
                ofFloat.addUpdateListener(new jib(uobVar2, (byte) 4));
                uobVar2.j.addListener(new eza(uobVar2, (byte) 12));
                uobVar2.j.setDuration(150L);
                uobVar2.j.setInterpolator(i63.f);
                uobVar2.j.start();
            }
        } else if (uobVar != null) {
            ValueAnimator valueAnimator2 = uobVar.j;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            uobVar.e = false;
        }
        this.z0 = charSequence5;
        if (getMeasuredWidth() != 0) {
            textPaint2 = textPaint;
            charSequence5 = TextUtils.ellipsize(charSequence5, textPaint2, getMeasuredWidth(), TextUtils.TruncateAt.END);
            StaticLayout staticLayout3 = this.s0;
            if (staticLayout3 != null && TextUtils.equals(staticLayout3.getText(), charSequence5)) {
                return;
            }
        } else {
            textPaint2 = textPaint;
        }
        this.s0 = new StaticLayout(charSequence5, textPaint2, nm.M(1000.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        invalidate();
    }

    public final void u(boolean z, boolean z2) {
        if (this.D0 == z) {
            return;
        }
        this.F0 = System.currentTimeMillis();
        this.D0 = z;
        if (!z2) {
            this.E0 = z ? 1.0f : 0.0f;
        }
        invalidate();
    }

    public final void v(int i, int i2, int i3) {
        this.L0 = true;
        Drawable drawable = getContext().getResources().getDrawable(R.drawable.search_dark);
        Rect rect = this.m1;
        drawable.getPadding(rect);
        setPadding(rect.left, rect.top, rect.right, rect.bottom);
        this.M0 = i;
        this.N0 = i2;
        this.k0.setColor(i2);
        this.O0 = i3;
        this.l0.setColor(i3);
        invalidate();
    }

    public final void w(boolean z, boolean z2) {
        if (this.k1 != z) {
            this.k1 = z;
            int i = 0;
            ArrayList arrayList = this.j1;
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
        xb9[] xb9VarArr = (xb9[]) text.getSpans(getSelectionStart(), getSelectionEnd(), xb9.class);
        return xb9VarArr == null || xb9VarArr.length == 0;
    }

    public final void y(Canvas canvas, Rect rect) {
        if (!this.r1) {
            this.s1 = Float.NaN;
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        if (Float.isNaN(this.s1)) {
            this.s1 = rect.left;
            this.t1 = rect.top;
        } else {
            float exp = 1.0f - ((float) Math.exp((-Math.min(64L, uptimeMillis - this.u1)) / 60.0f));
            float f = this.s1;
            float f2 = rect.left;
            float z = sh4.z(f2, f, exp, f);
            this.s1 = z;
            float f3 = this.t1;
            this.t1 = sh4.z(rect.top, f3, exp, f3);
            if (Math.abs(f2 - z) >= 0.5f || Math.abs(rect.top - this.t1) >= 0.5f) {
                postInvalidateOnAnimation();
            } else {
                this.s1 = rect.left;
                this.t1 = rect.top;
            }
        }
        this.u1 = uptimeMillis;
        canvas.translate(this.s1 - rect.left, this.t1 - rect.top);
    }

    public final void z() {
        int i;
        Layout layout = getLayout();
        int length = this.H0 ? layout.getText().length() : getSelectionStart();
        int lineForOffset = layout.getLineForOffset(length);
        int lineTop = layout.getLineTop(lineForOffset);
        int lineTop2 = layout.getLineTop(lineForOffset + 1);
        float max = Math.max(0.5f, layout.getPrimaryHorizontal(length) - 0.5f);
        Rect rect = this.v1;
        if (rect == null) {
            rect = new Rect();
            this.v1 = rect;
        }
        GradientDrawable gradientDrawable = this.f0;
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
        int i2 = f >= f2 - 1.0f ? (width + scrollX) - (i - this.v1.right) : (Math.abs(f) <= 1.0f || (TextUtils.isEmpty(getText()) && ((float) (TLObject.FLAG_20 - scrollX)) <= f2 + 1.0f && max <= 1.0f)) ? scrollX - this.v1.left : ((int) max) - this.v1.left;
        int M = nm.M(this.I0);
        Rect rect2 = this.v1;
        gradientDrawable.setBounds(i2, lineTop - rect2.top, M + i2, lineTop2 + rect2.bottom);
        layout.getText();
    }

    @Override // android.widget.EditText
    public void setSelection(int i) {
        try {
            super.setSelection(i);
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    public void o(ActionMode actionMode, Menu menu) {
    }

    @Override // android.view.View
    public ActionMode startActionMode(ActionMode.Callback callback, int i) {
        if (this.e1 == null && this.f1 == null) {
            return super.startActionMode(callback, i);
        }
        return startActionMode(callback);
    }
}
