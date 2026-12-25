// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import java.util.Stack;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class q4b extends View implements Drawable.Callback {
    public float A0;
    public int B0;
    public int C0;
    public final ArrayList D0;
    public final Stack E0;
    private Path F0;
    public boolean G0;
    public tkb H;
    public boolean H0;
    public String I;
    public View.OnClickListener I0;
    public int J;
    public boolean J0;
    public float K;
    public float K0;
    public float L;
    public float L0;
    public int M;
    public yn M0;
    public int N;
    public int N0;
    public int O;
    public PorterDuffColorFilter O0;
    public boolean P;
    public boolean P0;
    public float Q;
    public Layout.Alignment Q0;
    public boolean R;
    public Drawable S;
    public boolean T;
    public boolean U;
    public float V;
    public long W;
    public float a;
    public int a0;
    public float b;
    public Paint b0;
    public StaticLayout c;
    public Paint c0;
    public StaticLayout d;
    public Paint d0;
    public StaticLayout e;
    public int e0;
    public StaticLayout f;
    public int f0;
    public int g0;
    public final TextPaint h;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public int l0;
    public int m0;
    public int n;
    public int n0;
    public boolean o0;
    public boolean p0;
    public boolean q0;
    public int r;
    public boolean r0;
    public CharSequence s;
    public boolean s0;
    public boolean t0;
    public Boolean u0;
    public int v0;
    public Drawable w;
    public int w0;
    public Drawable x;
    public int x0;
    public Drawable y;
    public int y0;
    public int z0;

    public q4b(Context context) {
        super(context);
        this.n = 51;
        this.r = 1;
        this.L = 1.0f;
        this.M = cn.M(4.0f);
        this.v0 = 16;
        this.C0 = 3;
        this.D0 = new ArrayList();
        this.E0 = new Stack();
        this.F0 = new Path();
        this.N0 = 0;
        this.Q0 = Layout.Alignment.ALIGN_NORMAL;
        this.h = new TextPaint(1);
        setImportantForAccessibility(1);
    }

    private Layout.Alignment getAlignment() {
        return this.Q0;
    }

    public final void a(int i) {
        int i2;
        StaticLayout staticLayout = this.c;
        if (staticLayout == null) {
            return;
        }
        if (staticLayout.getLineCount() > 0) {
            this.j0 = (int) Math.max(Math.ceil(this.c.getLineWidth(0)), Math.ceil(this.c.getLineRight(0) - this.c.getLineLeft(0)));
            StaticLayout staticLayout2 = this.e;
            if (staticLayout2 != null) {
                this.l0 = staticLayout2.getLineBottom(staticLayout2.getLineCount() - 1);
            } else if (this.r <= 1 || this.c.getLineCount() <= 0) {
                this.l0 = this.c.getLineBottom(0);
            } else {
                StaticLayout staticLayout3 = this.c;
                this.l0 = staticLayout3.getLineBottom(staticLayout3.getLineCount() - 1);
            }
            this.h0 = 0;
            int i3 = this.n & 7;
            if (i3 == 1) {
                this.g0 = (i - this.j0) / 2;
                this.h0 = -((int) this.c.getLineLeft(0));
            } else if (i3 == 3) {
                StaticLayout staticLayout4 = this.d;
                if (staticLayout4 != null) {
                    this.g0 = -((int) staticLayout4.getLineLeft(0));
                } else {
                    this.g0 = -((int) this.c.getLineLeft(0));
                }
            } else if (this.c.getLineLeft(0) == 0.0f) {
                StaticLayout staticLayout5 = this.d;
                if (staticLayout5 != null) {
                    this.g0 = (int) (i - staticLayout5.getLineWidth(0));
                } else {
                    this.g0 = i - this.j0;
                }
            } else {
                this.g0 = -cn.M(8.0f);
            }
            this.g0 = getPaddingLeft() + this.g0;
            if (this.r0) {
                i2 = (this.x == null || this.q0) ? 0 : (int) (r0.getIntrinsicWidth() * this.L);
                if (this.y != null && !this.q0) {
                    i2 += (int) (r4.getIntrinsicWidth() * this.L);
                }
            } else {
                i2 = 0;
            }
            this.U = this.j0 + i2 > i - this.w0;
            b();
            StaticLayout staticLayout6 = this.e;
            if (staticLayout6 != null && this.y0 > 0) {
                this.A0 = staticLayout6.getPrimaryHorizontal(0) - this.d.getPrimaryHorizontal(0);
            }
        }
        int i4 = this.J;
        if (i4 >= 0) {
            this.K = this.c.getPrimaryHorizontal(i4);
        } else {
            this.K = 0.0f;
        }
    }

    public final void b() {
        int i = ((!this.T || (!this.U && this.V == 0.0f)) && !this.s0) ? 0 : 2;
        if (getLayerType() != i) {
            setLayerType(i, null);
            invalidate();
        }
    }

    public final void c(Canvas canvas) {
        ArrayList arrayList = this.D0;
        if (arrayList.isEmpty()) {
            return;
        }
        this.F0.rewind();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Rect bounds = ((z7b) obj).getBounds();
            this.F0.addRect(bounds.left, bounds.top, bounds.right, bounds.bottom, Path.Direction.CW);
        }
        canvas.clipPath(this.F0, Region.Op.DIFFERENCE);
    }

    public void d(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        Stack stack = this.E0;
        ArrayList arrayList = this.D0;
        CharSequence charSequence = this.s;
        this.J = -1;
        this.H0 = false;
        byte b = 1;
        if (charSequence != null) {
            try {
                Drawable drawable = this.w;
                if (drawable == null || this.p0) {
                    i2 = i;
                } else {
                    drawable.getIntrinsicWidth();
                    i2 = (i - this.w.getIntrinsicWidth()) - this.M;
                }
                if (this.r0) {
                    i3 = 0;
                } else {
                    if (this.x == null || this.q0) {
                        i3 = 0;
                    } else {
                        i3 = (int) (r9.getIntrinsicWidth() * this.L);
                        i2 = (i2 - i3) - this.M;
                    }
                    if (this.y != null && !this.q0) {
                        i3 += (int) (r10.getIntrinsicWidth() * this.L);
                        i2 = (i2 - i3) - this.M;
                    }
                }
                CharSequence charSequence2 = charSequence;
                if (this.I != null) {
                    charSequence2 = charSequence;
                    if (this.H != null) {
                        int indexOf = charSequence.toString().indexOf(this.I);
                        this.J = indexOf;
                        if (indexOf >= 0) {
                            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(charSequence);
                            yl3 yl3Var = new yl3(this.H.getIntrinsicWidth());
                            int i6 = this.J;
                            valueOf.setSpan(yl3Var, i6, this.I.length() + i6, 0);
                            charSequence2 = valueOf;
                        } else {
                            i2 = (i2 - this.H.getIntrinsicWidth()) - this.M;
                            charSequence2 = charSequence;
                        }
                    }
                }
                CharSequence charSequence3 = charSequence2;
                boolean z = this.G0;
                TextPaint textPaint = this.h;
                if (z && i3 != 0 && !this.q0 && !charSequence3.equals(TextUtils.ellipsize(charSequence3, textPaint, i2, TextUtils.TruncateAt.END))) {
                    this.H0 = true;
                    i2 = i2 + i3 + this.M;
                }
                int i7 = i2;
                if (this.P) {
                    CharSequence ellipsize = !this.s0 ? TextUtils.ellipsize(charSequence3, textPaint, i7, TextUtils.TruncateAt.END) : charSequence3;
                    if (this.s0 || ellipsize.equals(charSequence3)) {
                        i5 = i7;
                        CharSequence charSequence4 = ellipsize;
                        this.c = new StaticLayout(charSequence4, 0, charSequence4.length(), textPaint, (this.T || this.s0) ? cn.M(2000.0f) : i5 + cn.M(8.0f), getAlignment(), 1.0f, 0.0f, false);
                        this.e = null;
                        this.f = null;
                        this.d = null;
                    } else {
                        Layout.Alignment alignment = getAlignment();
                        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                        StaticLayout c = fjb.c(charSequence3, textPaint, i7, alignment, 0.0f, truncateAt, i7, this.C0, false);
                        i5 = i7;
                        this.e = c;
                        if (c != null) {
                            int lineEnd = c.getLineEnd(0);
                            int lineStart = this.e.getLineStart(1);
                            CharSequence subSequence = charSequence3.subSequence(0, lineEnd);
                            SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(charSequence3);
                            valueOf2.setSpan(new b33(b), 0, lineStart, 0);
                            String subSequence2 = lineEnd < ellipsize.length() ? ellipsize.subSequence(lineEnd, ellipsize.length()) : "…";
                            this.d = new StaticLayout(ellipsize, 0, ellipsize.length(), textPaint, this.T ? cn.M(2000.0f) : i5 + cn.M(8.0f), getAlignment(), 1.0f, 0.0f, false);
                            StaticLayout staticLayout = new StaticLayout(subSequence, 0, subSequence.length(), textPaint, this.T ? cn.M(2000.0f) : i5 + cn.M(8.0f), getAlignment(), 1.0f, 0.0f, false);
                            this.c = staticLayout;
                            if (staticLayout.getLineLeft(0) != 0.0f) {
                                subSequence2 = "\u200f" + ((Object) subSequence2);
                            }
                            CharSequence charSequence5 = subSequence2;
                            this.f = new StaticLayout(charSequence5, 0, charSequence5.length(), textPaint, this.T ? cn.M(2000.0f) : i5 + cn.M(8.0f), getAlignment(), 1.0f, 0.0f, false);
                            this.e = fjb.c(valueOf2, textPaint, i5 + cn.M(8.0f) + this.y0, getAlignment(), 0.0f, truncateAt, i5 + this.y0, this.C0, false);
                        }
                    }
                    i4 = i5;
                } else if (this.r > 1) {
                    StaticLayout c2 = fjb.c(charSequence3, textPaint, i7, getAlignment(), 0.0f, TextUtils.TruncateAt.END, i7, this.r, false);
                    i4 = i7;
                    this.c = c2;
                } else {
                    i4 = i7;
                    CharSequence ellipsize2 = (this.T || this.s0) ? charSequence3 : TextUtils.ellipsize(charSequence3, textPaint, i4, TextUtils.TruncateAt.END);
                    this.c = new StaticLayout(ellipsize2, 0, ellipsize2.length(), textPaint, (this.T || this.s0) ? cn.M(2000.0f) : cn.M(8.0f) + i4, getAlignment(), 1.0f, 0.0f, false);
                }
                stack.addAll(arrayList);
                arrayList.clear();
                StaticLayout staticLayout2 = this.c;
                if (staticLayout2 != null && (staticLayout2.getText() instanceof Spannable)) {
                    z7b.b(this, this.c, -2, -2, stack, arrayList);
                }
                a(i4);
            } catch (Exception unused) {
            }
        } else {
            this.c = null;
            this.j0 = 0;
            this.l0 = 0;
        }
        co.release(this, this.M0);
        if (this.P0) {
            this.M0 = co.update(this.N0, this, this.M0, this.c);
        }
        invalidate();
    }

    public final void e(Canvas canvas) {
        float f = this.Q;
        int i = 0;
        ArrayList arrayList = this.D0;
        if (f <= 0.0f || this.z0 == 0) {
            canvas.save();
            c(canvas);
            yn ynVar = this.M0;
            if (ynVar != null) {
                ynVar.a();
            }
            this.c.draw(canvas);
            canvas.restore();
            co.drawAnimatedEmojis(canvas, this.c, this.M0, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f, this.O0);
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((z7b) obj).draw(canvas);
            }
            return;
        }
        canvas.save();
        float f2 = -this.z0;
        float f3 = this.Q;
        canvas.translate((this.A0 * f3) + (f2 * f3), 0.0f);
        float f4 = this.a;
        float f5 = -this.z0;
        float f6 = this.Q;
        this.a = yw2.i(this.A0, f6, f5 * f6, f4);
        canvas.save();
        c(canvas);
        yn ynVar2 = this.M0;
        if (ynVar2 != null) {
            ynVar2.a();
        }
        this.c.draw(canvas);
        canvas.restore();
        co.drawAnimatedEmojis(canvas, this.c, this.M0, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f, this.O0);
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            ((z7b) obj2).draw(canvas);
        }
        canvas.restore();
    }

    public final boolean f() {
        if (!this.o0 || getMeasuredHeight() == 0 || this.P) {
            requestLayout();
            return true;
        }
        d(((getMaxTextWidth() - getPaddingLeft()) - getPaddingRight()) - this.B0);
        if ((this.n & v28.w1) == 16) {
            this.i0 = (getMeasuredHeight() - this.l0) / 2;
            return true;
        }
        this.i0 = getPaddingTop();
        return true;
    }

    public final void g(tkb tkbVar, String str) {
        tkb tkbVar2 = this.H;
        if (tkbVar2 == tkbVar) {
            return;
        }
        if (tkbVar2 != null) {
            tkbVar2.setCallback(null);
        }
        this.H = tkbVar;
        if (tkbVar != null) {
            tkbVar.setCallback(this);
        }
        f();
        this.I = str;
    }

    @Override // android.view.View
    public Drawable getBackground() {
        Drawable drawable = this.S;
        return drawable != null ? drawable : super.getBackground();
    }

    public float getExactWidth() {
        return (getPaint().measureText(getText().toString()) + getSideDrawablesSize()) - ((this.w == null && this.x == null && this.y == null) ? 0 : this.M);
    }

    public float getExactWidthIncludeDrawables() {
        return getExactWidth() + (this.w != null ? r1.getIntrinsicWidth() : 0) + (this.x != null ? r1.getIntrinsicWidth() : 0) + (this.y != null ? r3.getIntrinsicWidth() : 0);
    }

    public float getFullAlpha() {
        return this.Q;
    }

    public Layout getLayout() {
        return this.c;
    }

    public float getLayoutX() {
        return this.a;
    }

    public float getLayoutY() {
        return this.b;
    }

    public Drawable getLeftDrawable() {
        return this.w;
    }

    public int getLineCount() {
        StaticLayout staticLayout = this.c;
        int lineCount = staticLayout != null ? staticLayout.getLineCount() : 0;
        StaticLayout staticLayout2 = this.e;
        return staticLayout2 != null ? staticLayout2.getLineCount() + lineCount : lineCount;
    }

    public int getMaxTextWidth() {
        Drawable drawable;
        Drawable drawable2;
        int i = 0;
        int measuredWidth = getMeasuredWidth() - ((!this.q0 || (drawable2 = this.x) == null) ? 0 : drawable2.getIntrinsicWidth() + this.M);
        if (this.q0 && (drawable = this.y) != null) {
            i = drawable.getIntrinsicWidth() + this.M;
        }
        return measuredWidth - i;
    }

    public TextPaint getPaint() {
        return this.h;
    }

    public Drawable getRightDrawable() {
        return this.x;
    }

    public Drawable getRightDrawable2() {
        return this.y;
    }

    public boolean getRightDrawableOutside() {
        return this.q0;
    }

    public int getRightDrawableWidth() {
        if (this.x == null) {
            return 0;
        }
        return (int) ((r0.getIntrinsicWidth() * this.L) + this.M);
    }

    public int getRightDrawableX() {
        return this.m0;
    }

    public int getRightDrawableY() {
        return this.n0;
    }

    public int getSideDrawablesSize() {
        Drawable drawable = this.w;
        int intrinsicWidth = drawable != null ? drawable.getIntrinsicWidth() + this.M : 0;
        if (this.x != null) {
            intrinsicWidth += ((int) (r1.getIntrinsicWidth() * this.L)) + this.M;
        }
        return this.y != null ? ((int) (r1.getIntrinsicWidth() * this.L)) + this.M + intrinsicWidth : intrinsicWidth;
    }

    public CharSequence getText() {
        CharSequence charSequence = this.s;
        return charSequence == null ? "" : charSequence;
    }

    public int getTextColor() {
        return this.h.getColor();
    }

    public int getTextHeight() {
        return this.l0;
    }

    public int getTextOffsetY() {
        return this.i0;
    }

    public TextPaint getTextPaint() {
        return this.h;
    }

    public int getTextStartX() {
        int i = 0;
        if (this.c == null) {
            return 0;
        }
        Drawable drawable = this.w;
        if (drawable != null && (this.n & 7) == 3) {
            i = this.M + drawable.getIntrinsicWidth();
        }
        tkb tkbVar = this.H;
        if (tkbVar != null && this.J < 0 && (this.n & 7) == 3) {
            i += tkbVar.getIntrinsicWidth() + this.M;
        }
        return ((int) getX()) + this.g0 + i;
    }

    public int getTextStartY() {
        if (this.c == null) {
            return 0;
        }
        return (int) getY();
    }

    public int getTextWidth() {
        int i = this.j0;
        if (this.r0) {
            r2 = (this.y != null ? (int) (r3.getIntrinsicWidth() * this.L) : 0) + (this.x != null ? (int) (r1.getIntrinsicWidth() * this.L) : 0);
        }
        return i + r2;
    }

    public final void h(int i, int i2) {
        if (this.y0 == i && this.z0 == i2) {
            return;
        }
        this.y0 = i;
        this.z0 = i2;
        d(((getMaxTextWidth() - getPaddingLeft()) - getPaddingRight()) - this.B0);
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    public final void i(Drawable drawable) {
        Drawable drawable2 = this.x;
        if (drawable2 == drawable) {
            return;
        }
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.x = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        f();
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        Drawable drawable2 = this.w;
        if (drawable == drawable2) {
            invalidate(drawable2.getBounds());
            return;
        }
        Drawable drawable3 = this.x;
        if (drawable == drawable3) {
            invalidate(drawable3.getBounds());
            return;
        }
        Drawable drawable4 = this.y;
        if (drawable == drawable4) {
            invalidate(drawable4.getBounds());
            return;
        }
        tkb tkbVar = this.H;
        if (drawable == tkbVar) {
            invalidate(tkbVar.getBounds());
        }
    }

    public final void j(Drawable drawable) {
        Drawable drawable2 = this.y;
        if (drawable2 == drawable) {
            return;
        }
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.y = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        f();
    }

    public boolean k(CharSequence charSequence) {
        return l(charSequence, false);
    }

    public boolean l(CharSequence charSequence, boolean z) {
        CharSequence charSequence2 = this.s;
        if (charSequence2 == null && charSequence == null) {
            return false;
        }
        if (!z && charSequence2 != null && charSequence2.equals(charSequence)) {
            return false;
        }
        this.s = charSequence;
        this.a0 = 500;
        f();
        return true;
    }

    public final void m() {
        if ((this.b0 == null || this.c0 == null) && this.T) {
            Paint paint = new Paint();
            this.b0 = paint;
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            paint.setShader(new LinearGradient(0.0f, 0.0f, cn.M(6.0f), 0.0f, new int[]{-1, 0}, new float[]{0.0f, 1.0f}, tileMode));
            Paint paint2 = this.b0;
            PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
            paint2.setXfermode(new PorterDuffXfermode(mode));
            Paint paint3 = new Paint();
            this.c0 = paint3;
            paint3.setShader(new LinearGradient(0.0f, 0.0f, cn.M(6.0f), 0.0f, new int[]{0, -1}, new float[]{0.0f, 1.0f}, tileMode));
            this.c0.setXfermode(new PorterDuffXfermode(mode));
        }
        Boolean bool = this.u0;
        boolean booleanValue = bool != null ? bool.booleanValue() : false;
        if (!(this.d0 != null && this.e0 == cn.M(this.v0) && this.t0 == booleanValue) && this.s0) {
            Paint paint4 = this.d0;
            if (paint4 == null) {
                paint4 = new Paint();
                this.d0 = paint4;
            }
            this.t0 = booleanValue;
            if (booleanValue) {
                int M = cn.M(this.v0);
                this.e0 = M;
                paint4.setShader(new LinearGradient(0.0f, 0.0f, M, 0.0f, new int[]{-1, 0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
            } else {
                int M2 = cn.M(this.v0);
                this.e0 = M2;
                paint4.setShader(new LinearGradient(0.0f, 0.0f, M2, 0.0f, new int[]{0, -1}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
            }
            this.d0.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        }
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.P0 = true;
        this.M0 = co.update(this.N0, this, this.M0, this.c);
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.P0 = false;
        co.release(this, this.M0);
        this.o0 = false;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int intrinsicWidth;
        float f;
        float f2;
        int h;
        int i;
        int h2;
        int i2;
        int h3;
        int i3;
        float f3;
        boolean z;
        float f4;
        int h4;
        int i4;
        int h5;
        int i5;
        float f5;
        int h6;
        int i6;
        int h7;
        int i7;
        int h8;
        int i8;
        int h9;
        int i9;
        super.onDraw(canvas);
        this.a = 0.0f;
        this.b = 0.0f;
        boolean z2 = this.T && (this.U || this.V != 0.0f);
        this.k0 = this.j0;
        Drawable drawable = this.w;
        if (drawable == null || this.p0) {
            intrinsicWidth = (!this.p0 || drawable == null) ? 0 : this.M + drawable.getIntrinsicWidth();
        } else {
            int i10 = (int) (-this.V);
            int i11 = this.n;
            if ((i11 & 7) == 1) {
                i10 += this.g0;
            }
            int measuredHeight = (i11 & v28.w1) == 16 ? ((getMeasuredHeight() - this.w.getIntrinsicHeight()) / 2) + this.N : this.N + ((this.l0 - this.w.getIntrinsicHeight()) / 2) + getPaddingTop();
            Drawable drawable2 = this.w;
            drawable2.setBounds(i10, measuredHeight, drawable2.getIntrinsicWidth() + i10, this.w.getIntrinsicHeight() + measuredHeight);
            this.w.draw(canvas);
            int i12 = this.n & 7;
            intrinsicWidth = (i12 == 3 || i12 == 1) ? this.w.getIntrinsicWidth() + this.M : 0;
            this.k0 = this.w.getIntrinsicWidth() + this.M + this.k0;
        }
        tkb tkbVar = this.H;
        if (tkbVar != null && this.I != null) {
            int i13 = (int) ((-this.V) + this.K);
            int i14 = this.n;
            if ((i14 & 7) == 1) {
                i13 += this.g0 + this.h0;
            }
            int measuredHeight2 = (i14 & v28.w1) == 16 ? ((getMeasuredHeight() - this.H.getIntrinsicHeight()) / 2) + this.N : this.N + ((this.l0 - tkbVar.getIntrinsicHeight()) / 2);
            tkb tkbVar2 = this.H;
            tkbVar2.setBounds(i13, measuredHeight2, tkbVar2.getIntrinsicWidth() + i13, this.H.getIntrinsicHeight() + measuredHeight2);
            this.H.draw(canvas);
            if (this.J < 0) {
                int i15 = this.n & 7;
                if (i15 == 3 || i15 == 1) {
                    intrinsicWidth += this.H.getIntrinsicWidth() + this.M;
                }
                this.k0 = this.H.getIntrinsicWidth() + this.M + this.k0;
            }
        }
        int i16 = intrinsicWidth;
        if (this.x == null || this.H0 || this.L <= 0.0f || this.q0 || this.r0) {
            f = 0.0f;
        } else {
            int i17 = this.j0 + i16 + this.M + ((int) (-this.V));
            int i18 = this.n & 7;
            if (i18 == 1 || i18 == 5) {
                i17 += this.g0;
            }
            int intrinsicWidth2 = (int) (r3.getIntrinsicWidth() * this.L);
            int intrinsicHeight = (int) (this.x.getIntrinsicHeight() * this.L);
            if ((this.n & v28.w1) == 16) {
                h9 = (getMeasuredHeight() - intrinsicHeight) / 2;
                i9 = this.O;
            } else {
                h9 = k09.h(this.l0, intrinsicHeight, 2, getPaddingTop());
                i9 = this.O;
            }
            int i19 = h9 + i9;
            f = 0.0f;
            this.x.setBounds(i17, i19, i17 + intrinsicWidth2, i19 + intrinsicHeight);
            this.m0 = i17 + (intrinsicWidth2 >> 1);
            this.n0 = i19 + (intrinsicHeight >> 1);
            this.x.draw(canvas);
            this.k0 = this.M + intrinsicWidth2 + this.k0;
        }
        if (this.y != null && !this.H0 && this.L > f && !this.q0 && !this.r0) {
            int i20 = this.j0 + i16 + this.M + ((int) (-this.V));
            if (this.x != null) {
                i20 += ((int) (r5.getIntrinsicWidth() * this.L)) + this.M;
            }
            int i21 = this.n & 7;
            if (i21 == 1 || i21 == 5) {
                i20 += this.g0;
            }
            int intrinsicWidth3 = (int) (this.y.getIntrinsicWidth() * this.L);
            int intrinsicHeight2 = (int) (this.y.getIntrinsicHeight() * this.L);
            if ((this.n & v28.w1) == 16) {
                h8 = (getMeasuredHeight() - intrinsicHeight2) / 2;
                i8 = this.O;
            } else {
                h8 = k09.h(this.l0, intrinsicHeight2, 2, getPaddingTop());
                i8 = this.O;
            }
            int i22 = h8 + i8;
            this.y.setBounds(i20, i22, i20 + intrinsicWidth3, intrinsicHeight2 + i22);
            this.y.draw(canvas);
            this.k0 = this.M + intrinsicWidth3 + this.k0;
        }
        int M = cn.M(16.0f) + this.k0;
        float f6 = this.V;
        if (f6 != f) {
            if (this.w != null && !this.p0) {
                int i23 = ((int) (-f6)) + M;
                int measuredHeight3 = (this.n & v28.w1) == 16 ? ((getMeasuredHeight() - this.w.getIntrinsicHeight()) / 2) + this.N : this.N + ((this.l0 - this.w.getIntrinsicHeight()) / 2) + getPaddingTop();
                Drawable drawable3 = this.w;
                drawable3.setBounds(i23, measuredHeight3, drawable3.getIntrinsicWidth() + i23, this.w.getIntrinsicHeight() + measuredHeight3);
                this.w.draw(canvas);
            }
            if (this.x == null || this.q0) {
                f2 = 16.0f;
            } else {
                int intrinsicWidth4 = (int) (r3.getIntrinsicWidth() * this.L);
                int intrinsicHeight3 = (int) (this.x.getIntrinsicHeight() * this.L);
                int i24 = this.j0 + i16 + this.M + ((int) (-this.V)) + M;
                if ((this.n & v28.w1) == 16) {
                    h7 = (getMeasuredHeight() - intrinsicHeight3) / 2;
                    i7 = this.O;
                } else {
                    h7 = k09.h(this.l0, intrinsicHeight3, 2, getPaddingTop());
                    i7 = this.O;
                }
                int i25 = h7 + i7;
                f2 = 16.0f;
                this.x.setBounds(i24, i25, i24 + intrinsicWidth4, i25 + intrinsicHeight3);
                this.m0 = i24 + (intrinsicWidth4 >> 1);
                this.n0 = i25 + (intrinsicHeight3 >> 1);
                this.x.draw(canvas);
            }
            if (this.y != null && !this.q0) {
                int intrinsicWidth5 = (int) (r3.getIntrinsicWidth() * this.L);
                int intrinsicHeight4 = (int) (this.y.getIntrinsicHeight() * this.L);
                int i26 = this.j0 + i16 + this.M + ((int) (-this.V)) + M;
                if (this.x != null) {
                    i26 += ((int) (r6.getIntrinsicWidth() * this.L)) + this.M;
                }
                if ((this.n & v28.w1) == 16) {
                    h6 = (getMeasuredHeight() - intrinsicHeight4) / 2;
                    i6 = this.O;
                } else {
                    h6 = k09.h(this.l0, intrinsicHeight4, 2, getPaddingTop());
                    i6 = this.O;
                }
                int i27 = h6 + i6;
                this.y.setBounds(i26, i27, intrinsicWidth5 + i26, intrinsicHeight4 + i27);
                this.y.draw(canvas);
            }
        } else {
            f2 = 16.0f;
        }
        if (this.c != null) {
            if (this.p0 || this.q0 || this.s0 || this.w0 > 0) {
                canvas.save();
                int maxTextWidth = getMaxTextWidth() - this.w0;
                Drawable drawable4 = this.x;
                canvas.clipRect(i16, 0, maxTextWidth - cn.M((drawable4 == null || (drawable4 instanceof pn) || !this.q0) ? f : 2.0f), getMeasuredHeight());
            }
            s24.n = false;
            if (this.S != null) {
                int i28 = (int) ((this.g0 + i16) - this.V);
                int i29 = this.j0;
                int i30 = (i29 / 2) + i28;
                int max = Math.max(getPaddingRight() + getPaddingLeft() + i29, this.x0);
                int i31 = i30 - (max / 2);
                this.S.setBounds(i31, 0, max + i31, getMeasuredHeight());
                this.S.draw(canvas);
            }
            if (this.g0 + this.h0 + i16 != 0 || this.i0 != 0 || this.V != f) {
                canvas.save();
                canvas.translate(((this.g0 + this.h0) + i16) - this.V, this.i0);
                this.a = (((this.g0 + this.h0) + i16) - this.V) + this.a;
                this.b += this.i0;
            }
            e(canvas);
            StaticLayout staticLayout = this.f;
            TextPaint textPaint = this.h;
            if (staticLayout == null || this.Q >= 1.0f) {
                f3 = f;
            } else {
                int alpha = textPaint.getAlpha();
                textPaint.setAlpha((int) ((1.0f - this.Q) * 255.0f));
                canvas.save();
                if (this.f.getText().length() == 1) {
                    f5 = cn.M(this.C0 == 1 ? 0.5f : 4.0f);
                } else {
                    f5 = f;
                }
                float lineLeft = this.c.getLineLeft(0);
                StaticLayout staticLayout2 = this.c;
                if (lineLeft != f) {
                    f3 = f;
                    canvas.translate((-staticLayout2.getLineWidth(0)) + f5, f3);
                } else {
                    f3 = f;
                    canvas.translate(staticLayout2.getLineWidth(0) - f5, f3);
                }
                float f7 = -this.z0;
                float f8 = this.Q;
                canvas.translate((this.A0 * f8) + (f7 * f8), f3);
                this.f.draw(canvas);
                canvas.restore();
                textPaint.setAlpha(alpha);
            }
            if (this.e != null) {
                if (this.Q > f3) {
                    int alpha2 = textPaint.getAlpha();
                    textPaint.setAlpha((int) (this.Q * 255.0f));
                    float f9 = -this.z0;
                    float f10 = this.Q;
                    float f11 = this.A0;
                    f3 = 0.0f;
                    canvas.translate(((f10 * f11) + (f9 * f10)) - f11, 0.0f);
                    this.e.draw(canvas);
                    textPaint.setAlpha(alpha2);
                } else {
                    f3 = 0.0f;
                }
            }
            if (this.V != f3) {
                canvas.translate(M, f3);
                e(canvas);
            }
            if (this.g0 + this.h0 + i16 != 0 || this.i0 != 0 || this.V != 0.0f) {
                canvas.restore();
            }
            if (this.x != null && !this.H0 && this.L > 0.0f && !this.q0 && this.r0) {
                int i32 = this.j0 + i16 + this.M + ((int) (-this.V));
                int i33 = this.n & 7;
                if (i33 == 1 || i33 == 5) {
                    i32 += this.g0;
                }
                int intrinsicWidth6 = (int) (r3.getIntrinsicWidth() * this.L);
                int intrinsicHeight5 = (int) (this.x.getIntrinsicHeight() * this.L);
                if ((this.n & v28.w1) == 16) {
                    h5 = (getMeasuredHeight() - intrinsicHeight5) / 2;
                    i5 = this.O;
                } else {
                    h5 = k09.h(this.l0, intrinsicHeight5, 2, getPaddingTop());
                    i5 = this.O;
                }
                int i34 = h5 + i5;
                this.x.setBounds(i32, i34, i32 + intrinsicWidth6, i34 + intrinsicHeight5);
                this.m0 = i32 + (intrinsicWidth6 >> 1);
                this.n0 = i34 + (intrinsicHeight5 >> 1);
                this.x.draw(canvas);
                this.k0 = this.M + intrinsicWidth6 + this.k0;
            }
            if (this.y != null && !this.H0 && this.L > 0.0f && !this.q0 && this.r0) {
                int i35 = this.j0 + i16 + this.M + ((int) (-this.V));
                if (this.x != null) {
                    i35 += ((int) (r4.getIntrinsicWidth() * this.L)) + this.M;
                }
                int i36 = this.n & 7;
                if (i36 == 1 || i36 == 5) {
                    i35 += this.g0;
                }
                int intrinsicWidth7 = (int) (this.y.getIntrinsicWidth() * this.L);
                int intrinsicHeight6 = (int) (this.y.getIntrinsicHeight() * this.L);
                if ((this.n & v28.w1) == 16) {
                    h4 = (getMeasuredHeight() - intrinsicHeight6) / 2;
                    i4 = this.O;
                } else {
                    h4 = k09.h(this.l0, intrinsicHeight6, 2, getPaddingTop());
                    i4 = this.O;
                }
                int i37 = h4 + i4;
                this.y.setBounds(i35, i37, i35 + intrinsicWidth7, intrinsicHeight6 + i37);
                this.y.draw(canvas);
                this.k0 = this.M + intrinsicWidth7 + this.k0;
            }
            if (z2) {
                if (this.V < cn.M(10.0f)) {
                    this.b0.setAlpha((int) ((this.V / cn.M(10.0f)) * 255.0f));
                } else {
                    if (this.V > (cn.M(f2) + this.k0) - cn.M(10.0f)) {
                        this.b0.setAlpha((int) hd9.u(this.V - ((cn.M(f2) + this.k0) - cn.M(10.0f)), cn.M(10.0f), 1.0f, 255.0f));
                    } else {
                        this.b0.setAlpha(v28.d4);
                    }
                }
                canvas.drawRect(i16, 0.0f, cn.M(6.0f) + i16, getMeasuredHeight(), this.b0);
                canvas.save();
                canvas.translate((getMaxTextWidth() - this.w0) - cn.M(6.0f), 0.0f);
                canvas.drawRect(0.0f, 0.0f, cn.M(6.0f), getMeasuredHeight(), this.c0);
                canvas.restore();
            } else if (this.s0 && this.U && this.d0 != null) {
                canvas.save();
                m();
                if (!this.t0) {
                    int maxTextWidth2 = (getMaxTextWidth() - this.w0) - this.e0;
                    Drawable drawable5 = this.x;
                    canvas.translate(maxTextWidth2 - cn.M((drawable5 == null || (drawable5 instanceof pn) || !this.q0) ? 0.0f : 2.0f), 0.0f);
                }
                canvas.drawRect(i16, 0.0f, this.e0, getMeasuredHeight(), this.d0);
                canvas.restore();
            }
            if (!this.T || (!this.U && this.V == 0.0f)) {
                z = true;
            } else {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                long j = elapsedRealtime - this.W;
                if (j > 17) {
                    j = 17;
                }
                int i38 = this.a0;
                if (i38 > 0) {
                    this.a0 = (int) (i38 - j);
                    z = true;
                } else {
                    int M2 = cn.M(f2) + this.k0;
                    float f12 = this.V;
                    float M3 = cn.M(100.0f);
                    float f13 = this.V;
                    if (f12 < M3) {
                        f4 = y50.B(f13, cn.M(100.0f), 20.0f, 30.0f);
                        z = true;
                    } else if (f13 >= M2 - cn.M(100.0f)) {
                        z = true;
                        f4 = bxb.x(this.V - (M2 - cn.M(100.0f)), cn.M(100.0f), 20.0f, 50.0f);
                    } else {
                        z = true;
                        f4 = 50.0f;
                    }
                    float M4 = ((j / 1000.0f) * cn.M(f4)) + this.V;
                    this.V = M4;
                    this.W = elapsedRealtime;
                    if (M4 > M2) {
                        this.V = 0.0f;
                        this.a0 = 500;
                    }
                    b();
                }
                invalidate();
            }
            s24.n = z;
            if (this.p0 || this.q0 || this.s0 || this.w0 > 0) {
                canvas.restore();
            }
        }
        Drawable drawable6 = this.w;
        if (drawable6 != null && this.p0) {
            int intrinsicWidth8 = drawable6.getIntrinsicWidth();
            int intrinsicHeight7 = this.w.getIntrinsicHeight();
            if ((this.n & v28.w1) == 16) {
                h3 = (getMeasuredHeight() - intrinsicHeight7) / 2;
                i3 = this.N;
            } else {
                h3 = k09.h(this.l0, intrinsicHeight7, 2, getPaddingTop());
                i3 = this.N;
            }
            int i39 = h3 + i3;
            this.w.setBounds(0, i39, intrinsicWidth8, intrinsicHeight7 + i39);
            this.w.draw(canvas);
        }
        if (this.x != null && this.q0) {
            int i40 = this.j0 + i16 + this.M;
            float f14 = this.V;
            int min = Math.min(i40 + (f14 == 0.0f ? -M : (int) (-f14)) + M, (getMaxTextWidth() - this.w0) + this.M);
            int intrinsicWidth9 = (int) (this.x.getIntrinsicWidth() * this.L);
            int intrinsicHeight8 = (int) (this.x.getIntrinsicHeight() * this.L);
            if ((this.n & v28.w1) == 16) {
                h2 = (getMeasuredHeight() - intrinsicHeight8) / 2;
                i2 = this.O;
            } else {
                h2 = k09.h(this.l0, intrinsicHeight8, 2, getPaddingTop());
                i2 = this.O;
            }
            int i41 = h2 + i2;
            this.x.setBounds(min, i41, min + intrinsicWidth9, i41 + intrinsicHeight8);
            this.m0 = min + (intrinsicWidth9 >> 1);
            this.n0 = i41 + (intrinsicHeight8 >> 1);
            this.x.draw(canvas);
        }
        if (this.y == null || !this.q0) {
            return;
        }
        int i42 = i16 + this.j0 + this.M;
        float f15 = this.V;
        int min2 = Math.min(i42 + (f15 == 0.0f ? -M : (int) (-f15)) + M, (getMaxTextWidth() - this.w0) + this.M);
        if (this.x != null) {
            min2 += ((int) (r3.getIntrinsicWidth() * this.L)) + this.M;
        }
        int intrinsicWidth10 = (int) (this.y.getIntrinsicWidth() * this.L);
        int intrinsicHeight9 = (int) (this.y.getIntrinsicHeight() * this.L);
        if ((this.n & v28.w1) == 16) {
            h = (getMeasuredHeight() - intrinsicHeight9) / 2;
            i = this.O;
        } else {
            h = k09.h(this.l0, intrinsicHeight9, 2, getPaddingTop());
            i = this.O;
        }
        int i43 = h + i;
        this.y.setBounds(min2, i43, intrinsicWidth10 + min2, intrinsicHeight9 + i43);
        this.y.draw(canvas);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setVisibleToUser(true);
        accessibilityNodeInfo.setClassName("android.widget.TextView");
        accessibilityNodeInfo.setText(this.s);
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.o0 = true;
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        Drawable drawable;
        Drawable drawable2;
        Drawable drawable3;
        Drawable drawable4;
        Drawable drawable5;
        Drawable drawable6;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int i3 = this.f0;
        int i4 = cn.q.x;
        if (i3 != i4) {
            this.f0 = i4;
            this.V = 0.0f;
            this.a0 = 500;
            b();
        }
        d((((((size - getPaddingLeft()) - getPaddingRight()) - this.B0) - ((!this.p0 || (drawable6 = this.w) == null) ? 0 : drawable6.getIntrinsicWidth() + this.M)) - ((!this.q0 || (drawable5 = this.x) == null) ? 0 : drawable5.getIntrinsicWidth() + this.M)) - ((!this.q0 || (drawable4 = this.y) == null) ? 0 : drawable4.getIntrinsicWidth() + this.M));
        if (View.MeasureSpec.getMode(i2) != 1073741824) {
            size2 = getPaddingBottom() + getPaddingTop() + this.l0;
        }
        if (this.R) {
            size = Math.max(Math.min(size, getPaddingRight() + getPaddingLeft() + this.j0 + this.B0 + ((!this.p0 || (drawable3 = this.w) == null) ? 0 : drawable3.getIntrinsicWidth() + this.M) + ((!this.q0 || (drawable2 = this.x) == null) ? 0 : drawable2.getIntrinsicWidth() + this.M) + ((!this.q0 || (drawable = this.y) == null) ? 0 : drawable.getIntrinsicWidth() + this.M)), 0);
        }
        setMeasuredDimension(size, size2);
        if ((this.n & v28.w1) == 16) {
            this.i0 = k09.h((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), this.l0, 2, getPaddingTop());
        } else {
            this.i0 = getPaddingTop();
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.I0 != null && this.x != null) {
            RectF rectF = cn.P;
            rectF.set(this.m0 - cn.M(16.0f), this.n0 - cn.M(16.0f), cn.M(16.0f) + this.m0, cn.M(16.0f) + this.n0);
            if (motionEvent.getAction() == 0 && rectF.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                this.J0 = true;
                this.K0 = motionEvent.getX();
                this.L0 = motionEvent.getY();
                getParent().requestDisallowInterceptTouchEvent(true);
                Drawable drawable = this.x;
                if (drawable instanceof s89) {
                    ((s89) drawable).f.c(true);
                }
            } else if (motionEvent.getAction() == 2 && this.J0) {
                if (Math.abs(motionEvent.getX() - this.K0) >= cn.e || Math.abs(motionEvent.getY() - this.L0) >= cn.e) {
                    this.J0 = false;
                    getParent().requestDisallowInterceptTouchEvent(false);
                    Drawable drawable2 = this.x;
                    if (drawable2 instanceof s89) {
                        ((s89) drawable2).f.c(false);
                    }
                }
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                if (this.J0 && motionEvent.getAction() == 1) {
                    this.I0.onClick(this);
                    Drawable drawable3 = this.x;
                    if (drawable3 instanceof s89) {
                        ((s89) drawable3).f.c(false);
                    }
                }
                this.J0 = false;
                getParent().requestDisallowInterceptTouchEvent(false);
            }
        }
        return super.onTouchEvent(motionEvent) || this.J0;
    }

    public void setAlignment(Layout.Alignment alignment) {
        this.Q0 = alignment;
        requestLayout();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (this.r > 1) {
            super.setBackgroundDrawable(drawable);
        } else {
            this.S = drawable;
        }
    }

    public void setBuildFullLayout(boolean z) {
        this.P = z;
    }

    public void setCanHideRightDrawable(boolean z) {
        this.G0 = z;
    }

    public void setDrawablePadding(int i) {
        if (this.M == i) {
            return;
        }
        this.M = i;
        f();
    }

    public void setEllipsizeByGradient(int i) {
        if (!this.T) {
            this.s0 = true;
            this.u0 = null;
            m();
            b();
        }
        this.v0 = i;
        m();
    }

    public void setEmojiCacheType(int i) {
        if (i != this.N0) {
            co.release(this, this.M0);
            this.N0 = i;
            if (this.P0) {
                this.M0 = co.update(i, this, this.M0, this.c);
            }
        }
    }

    public void setEmojiColor(int i) {
        this.O0 = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
    }

    public void setFullAlpha(float f) {
        this.Q = f;
        invalidate();
    }

    public void setFullTextMaxLines(int i) {
        this.C0 = i;
    }

    public void setGravity(int i) {
        this.n = i;
    }

    public void setLeftDrawable(Drawable drawable) {
        Drawable drawable2 = this.w;
        if (drawable2 == drawable) {
            return;
        }
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.w = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        f();
    }

    public void setLeftDrawableOutside(boolean z) {
        this.p0 = z;
    }

    public void setLeftDrawableTopPadding(int i) {
        this.N = i;
    }

    public void setLinkTextColor(int i) {
        this.h.linkColor = i;
        invalidate();
    }

    public void setMaxLines(int i) {
        this.r = i;
    }

    public void setMinWidth(int i) {
        this.x0 = i;
    }

    public void setMinusWidth(int i) {
        if (i == this.B0) {
            return;
        }
        this.B0 = i;
        f();
    }

    public void setRightDrawable(int i) {
        i(i == 0 ? null : getContext().getResources().getDrawable(i));
    }

    public void setRightDrawableInside(boolean z) {
        this.r0 = z;
    }

    public void setRightDrawableOnClick(View.OnClickListener onClickListener) {
        this.I0 = onClickListener;
    }

    public void setRightDrawableOutside(boolean z) {
        this.q0 = z;
    }

    public void setRightDrawableScale(float f) {
        this.L = f;
    }

    public void setRightDrawableTopPadding(int i) {
        this.O = i;
    }

    public void setRightPadding(int i) {
        if (this.w0 != i) {
            this.w0 = i;
            int maxTextWidth = ((getMaxTextWidth() - getPaddingLeft()) - getPaddingRight()) - this.B0;
            Drawable drawable = this.w;
            if (drawable != null && !this.p0) {
                maxTextWidth = (maxTextWidth - drawable.getIntrinsicWidth()) - this.M;
            }
            int i2 = 0;
            if (!this.r0) {
                if (this.x != null && !this.q0) {
                    i2 = (int) (r0.getIntrinsicWidth() * this.L);
                    maxTextWidth = (maxTextWidth - i2) - this.M;
                }
                if (this.y != null && !this.q0) {
                    i2 = (int) (r0.getIntrinsicWidth() * this.L);
                    maxTextWidth = (maxTextWidth - i2) - this.M;
                }
            }
            if (this.I != null && this.H != null) {
                int indexOf = this.s.toString().indexOf(this.I);
                this.J = indexOf;
                if (indexOf < 0) {
                    maxTextWidth = (maxTextWidth - this.H.getIntrinsicWidth()) - this.M;
                }
            }
            if (this.G0 && i2 != 0 && !this.q0) {
                if (!this.s.equals(TextUtils.ellipsize(this.s, this.h, maxTextWidth, TextUtils.TruncateAt.END))) {
                    this.H0 = true;
                    maxTextWidth = maxTextWidth + i2 + this.M;
                }
            }
            a(maxTextWidth);
            invalidate();
        }
    }

    public void setScrollNonFitText(boolean z) {
        if (this.T == z) {
            return;
        }
        this.T = z;
        m();
        requestLayout();
        b();
    }

    public void setSideDrawablesColor(int i) {
        d7c.B1(i, this.x);
        d7c.B1(i, this.w);
    }

    public void setTextColor(int i) {
        this.h.setColor(i);
        invalidate();
    }

    public void setTextSize(int i) {
        setTextSizePx(cn.M(i));
    }

    public void setTextSizePx(int i) {
        float f = i;
        TextPaint textPaint = this.h;
        if (f == textPaint.getTextSize()) {
            return;
        }
        textPaint.setTextSize(f);
        f();
    }

    public void setTypeface(Typeface typeface) {
        this.h.setTypeface(typeface);
    }

    public void setWidthWrapContent(boolean z) {
        this.R = z;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.x || drawable == this.y || drawable == this.w || super.verifyDrawable(drawable);
    }

    public final void w(int i, float f, float f2, gg4 gg4Var) {
        invalidate();
    }

    public void setEllipsizeByGradient(boolean z) {
        if (this.T == z) {
            return;
        }
        this.s0 = z;
        this.u0 = null;
        m();
        b();
    }

    public void setLeftDrawable(int i) {
        setLeftDrawable(i == 0 ? null : getContext().getResources().getDrawable(i));
    }
}
