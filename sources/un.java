// default package

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.LinearInterpolator;
import java.util.ArrayList;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public class un extends Drawable {
    public static final LinearInterpolator d0 = new LinearInterpolator();
    public boolean A;
    public float B;
    public int C;
    public final Rect D;
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public boolean I;
    public c1 J;
    public boolean K;
    public boolean L;
    public boolean M;
    public int N;
    public float O;
    public boolean P;
    public LinearGradient Q;
    public Matrix R;
    public Paint S;
    public boolean T;
    public boolean U;
    public boolean V;
    public float W;
    public float X;
    public int Y;
    public ValueAnimator Z;
    public final TextPaint a;
    public int a0;
    public int b;
    public ColorFilter b0;
    public boolean c;
    public Runnable c0;
    public float d;
    public float e;
    public float f;
    public float g;
    public rn[] h;
    public CharSequence i;
    public float j;
    public float k;
    public float l;
    public float m;
    public rn[] n;
    public CharSequence o;
    public int p;
    public float q;
    public float r;
    public boolean s;
    public ValueAnimator t;
    public CharSequence u;
    public boolean v;
    public short w;
    public k63 x;
    public float y;
    public float z;

    public un(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.a = new TextPaint(1);
        this.b = 0;
        this.c = false;
        this.p = 0;
        this.q = 0.0f;
        this.r = 0.0f;
        this.s = true;
        this.w = (short) 320;
        this.x = k63.h;
        this.y = -1.0f;
        this.z = 0.3f;
        this.B = 0.0f;
        this.C = es7.d4;
        this.D = new Rect();
        this.T = true;
        this.U = true;
        this.V = false;
        this.E = z;
        this.F = z2;
        this.G = z3;
        this.H = z4;
        this.I = z5;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean l(int i, int i2, CharSequence charSequence, CharSequence charSequence2) {
        CharSequence charSequence3;
        if (!(charSequence instanceof tn) || !(charSequence2 instanceof tn)) {
            return charSequence.charAt(i) == charSequence2.charAt(i2);
        }
        tn tnVar = (tn) charSequence;
        CharSequence charSequence4 = null;
        if (i >= 0) {
            CharSequence[] charSequenceArr = tnVar.a;
            if (i < charSequenceArr.length) {
                charSequence3 = charSequenceArr[i];
                tn tnVar2 = (tn) charSequence2;
                if (i2 >= 0) {
                    CharSequence[] charSequenceArr2 = tnVar2.a;
                    if (i2 < charSequenceArr2.length) {
                        charSequence4 = charSequenceArr2[i2];
                    }
                }
                return charSequence3 != null ? charSequence4 == null : charSequence3.equals(charSequence4);
            }
        }
        charSequence3 = null;
        tn tnVar22 = (tn) charSequence2;
        if (i2 >= 0) {
        }
        if (charSequence3 != null) {
        }
    }

    public final void a() {
        ValueAnimator valueAnimator = this.t;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    public final void b() {
        if (this.n != null) {
            int i = 0;
            while (true) {
                rn[] rnVarArr = this.n;
                if (i >= rnVarArr.length) {
                    break;
                }
                rn rnVar = rnVarArr[i];
                un unVar = rnVar.i;
                if (unVar.getCallback() instanceof View) {
                    pm.release((View) unVar.getCallback(), rnVar.a);
                }
                i++;
            }
        }
        this.n = null;
    }

    public final float c() {
        return (this.h == null || this.n == null) ? this.d : pl.T1(this.j, this.d, this.r);
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x00ab, code lost:
    
        if (r4 != 0) goto L51;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final float d(rn rnVar, float f) {
        float f2;
        float f3 = 0.0f;
        if (this.y <= 0.0f) {
            return this.r;
        }
        float max = Math.max(this.j, this.d);
        float textSize = this.a.getTextSize() * this.y;
        if (max <= 0.0f || textSize <= 0.0f) {
            return this.r;
        }
        int i = 0;
        if (!this.I) {
            if (this.c && !this.L) {
                i = 1;
            }
            float f4 = max - f;
            int i2 = this.b;
            if ((i2 | (-4)) != -1) {
                if ((i2 | (-6)) != -1) {
                    if ((i2 | (-2)) == -1) {
                        f3 = f4 / 2.0f;
                    }
                }
                f3 = f4;
            }
            float f5 = rnVar.c;
            if (i != 0) {
                f3 = f4 - f3;
            }
            float s = pl.s(this.q, f5 + f3, max, textSize);
            k63 k63Var = this.x;
            return k63Var == null ? s : k63Var.getInterpolation(s);
        }
        rn[] rnVarArr = this.h;
        float f6 = Float.MAX_VALUE;
        if (rnVarArr != null) {
            f2 = 0.0f;
            for (rn rnVar2 : rnVarArr) {
                if (rnVar2.d < 0) {
                    f6 = Math.min(f6, rnVar2.c);
                    f2 = Math.max(f2, rnVar2.c + rnVar2.f);
                }
            }
        } else {
            f2 = 0.0f;
        }
        rn[] rnVarArr2 = this.n;
        if (rnVarArr2 != null) {
            int length = rnVarArr2.length;
            while (i < length) {
                rn rnVar3 = rnVarArr2[i];
                if (rnVar3.d < 0) {
                    f6 = Math.min(f6, rnVar3.c);
                    f2 = Math.max(f2, rnVar3.c + rnVar3.f);
                }
                i++;
            }
        }
        if (f2 <= f6) {
            return this.r;
        }
        float s2 = pl.s(this.q, Math.max(0.0f, rnVar.c - f6), f2 - f6, textSize);
        k63 k63Var2 = this.x;
        return k63Var2 == null ? s2 : k63Var2.getInterpolation(s2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x0100, code lost:
    
        if (r22.L == false) goto L51;
     */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:121:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x013e  */
    @Override // android.graphics.drawable.Drawable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void draw(Canvas canvas) {
        float f;
        float f2;
        TextPaint textPaint;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        boolean z = this.P;
        Rect rect = this.D;
        if (z) {
            RectF rectF = pl.P;
            rectF.set(rect);
            rectF.right -= this.O;
            canvas.saveLayerAlpha(rectF, es7.d4, 31);
        }
        canvas.save();
        canvas.translate(rect.left, rect.top);
        int width = rect.width();
        int height = rect.height();
        float f9 = 0.0f;
        float f10 = 1.0f;
        if (this.h != null && this.n != null) {
            float f11 = this.r;
            if (f11 != 1.0f) {
                float T1 = pl.T1(this.j, this.d, f11);
                float T12 = pl.T1(this.k, this.e, this.r);
                float T13 = pl.T1(this.l, this.f, this.r);
                if (this.U) {
                    canvas.translate(0.0f, (height - T12) / 2.0f);
                }
                int i = 0;
                while (true) {
                    rn[] rnVarArr = this.h;
                    int length = rnVarArr.length;
                    textPaint = this.a;
                    if (i >= length) {
                        break;
                    }
                    rn rnVar = rnVarArr[i];
                    int i2 = rnVar.d;
                    float f12 = rnVar.c;
                    float f13 = T13 - rnVar.g;
                    float f14 = f9;
                    if (!this.c || this.L) {
                        f6 = f10;
                    } else {
                        f6 = f10;
                        f12 = this.d - (f12 + rnVar.f);
                    }
                    float d = d(rnVar, this.d);
                    if (i2 >= 0) {
                        rn rnVar2 = this.n[i2];
                        float f15 = rnVar2.c;
                        if (this.c && !this.L) {
                            f15 = this.j - (f15 + rnVar2.f);
                        }
                        f7 = pl.T1(f15 - rnVar2.e, f12 - rnVar.e, this.r);
                    } else {
                        float f16 = f12 - rnVar.e;
                        f13 -= ((f6 - d) * (textPaint.getTextSize() * this.z)) * (this.s ? f6 : -1.0f);
                        f7 = f16;
                    }
                    canvas.save();
                    float f17 = i2 >= 0 ? T1 : this.d;
                    int i3 = this.b;
                    if ((i3 | (-4)) != -1) {
                        if ((i3 | (-6)) != -1) {
                            if ((i3 | (-2)) == -1) {
                                f7 = dq1.z(width, f17, 2.0f, f7);
                            } else if (this.c) {
                            }
                        }
                        f7 += width - f17;
                    }
                    canvas.translate(f7, f13);
                    if (i2 < 0) {
                        float f18 = this.B;
                        if (f18 > f14) {
                            float f19 = f6 - f18;
                            float f20 = f6;
                            float T14 = pl.T1(f19, f20, d);
                            if (Math.abs(f20 - T14) < 0.001f) {
                                T14 = 1.0f;
                            }
                            f8 = 2.0f;
                            canvas.scale(T14, T14, rnVar.f / 2.0f, rnVar.b.getHeight() / 2.0f);
                            if (i2 < 0) {
                                d = 1.0f;
                            } else if (this.A) {
                                d = Math.max(f14, (d * f8) - 1.0f);
                            }
                            rnVar.a(canvas, d);
                            canvas.restore();
                            i++;
                            f9 = 0.0f;
                            f10 = 1.0f;
                        }
                    }
                    f8 = 2.0f;
                    if (i2 < 0) {
                    }
                    rnVar.a(canvas, d);
                    canvas.restore();
                    i++;
                    f9 = 0.0f;
                    f10 = 1.0f;
                }
                int i4 = 0;
                while (true) {
                    rn[] rnVarArr2 = this.n;
                    if (i4 >= rnVarArr2.length) {
                        break;
                    }
                    rn rnVar3 = rnVarArr2[i4];
                    if (rnVar3.d < 0) {
                        float d2 = d(rnVar3, this.j);
                        float f21 = rnVar3.c;
                        float textSize = (textPaint.getTextSize() * this.z * d2 * (this.s ? 1.0f : -1.0f)) + (T13 - rnVar3.g);
                        canvas.save();
                        boolean z2 = this.c;
                        if (z2 && !this.L) {
                            f21 = this.j - (f21 + rnVar3.f);
                        }
                        float f22 = f21 - rnVar3.e;
                        int i5 = this.b;
                        if ((i5 | (-4)) != -1) {
                            if ((i5 | (-6)) == -1) {
                                f4 = width;
                                f5 = this.j;
                            } else if ((i5 | (-2)) == -1) {
                                f22 = dq1.z(width, this.j, 2.0f, f22);
                            } else if (z2 && !this.L) {
                                f4 = width;
                                f5 = this.j;
                            }
                            f22 += f4 - f5;
                        }
                        canvas.translate(f22, textSize);
                        float f23 = this.B;
                        if (f23 > 0.0f) {
                            float T15 = pl.T1(1.0f, 1.0f - f23, d2);
                            if (Math.abs(1.0f - T15) < 0.001f) {
                                T15 = 1.0f;
                            }
                            f3 = 2.0f;
                            canvas.scale(T15, T15, rnVar3.f / 2.0f, rnVar3.b.getHeight() / 2.0f);
                        } else {
                            f3 = 2.0f;
                        }
                        rnVar3.a(canvas, this.A ? Math.max(0.0f, 1.0f - (d2 * f3)) : 1.0f - d2);
                        canvas.restore();
                    }
                    i4++;
                }
                canvas.restore();
                if (this.P) {
                    return;
                }
                float M = pl.M(16.0f);
                if (this.Q == null) {
                    this.Q = new LinearGradient(0.0f, 0.0f, M, 0.0f, new int[]{16711680, -65536}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                    this.R = new Matrix();
                    Paint paint = new Paint(1);
                    this.S = paint;
                    paint.setShader(this.Q);
                    this.S.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                }
                this.R.reset();
                this.R.postTranslate((rect.right - this.O) - M, 0.0f);
                this.Q.setLocalMatrix(this.R);
                float f24 = rect.right - this.O;
                canvas.drawRect(f24 - M, rect.top, f24 + pl.M(1.0f), rect.bottom, this.S);
                canvas.restore();
                return;
            }
        }
        if (this.U) {
            canvas.translate(0.0f, (height - this.e) / 2.0f);
        }
        if (this.h != null) {
            for (int i6 = 0; i6 < this.h.length; i6++) {
                canvas.save();
                rn rnVar4 = this.h[i6];
                float f25 = rnVar4.c;
                boolean z3 = this.c;
                if (z3 && !this.L) {
                    f25 = this.d - (f25 + rnVar4.f);
                }
                float f26 = f25 - rnVar4.e;
                int i7 = this.b;
                if ((i7 | (-4)) != -1) {
                    if ((i7 | (-6)) == -1) {
                        f = width;
                        f2 = this.d;
                    } else if ((i7 | (-2)) == -1) {
                        f26 = dq1.z(width, this.d, 2.0f, f26);
                    } else if (z3 && !this.L) {
                        f = width;
                        f2 = this.d;
                    }
                    f26 += f - f2;
                }
                canvas.translate(f26, this.f - rnVar4.g);
                rnVar4.a(canvas, 1.0f);
                canvas.restore();
            }
        }
        canvas.restore();
        if (this.P) {
        }
    }

    public final float e() {
        return Math.max(this.d, this.j);
    }

    public final void f(rn rnVar) {
        this.f = Math.max(this.f, rnVar.g);
        float max = Math.max(this.g, rnVar.h);
        this.g = max;
        this.e = this.f + max;
    }

    public final void g(rn rnVar) {
        this.l = Math.max(this.l, rnVar.g);
        float max = Math.max(this.m, rnVar.h);
        this.m = max;
        this.k = this.l + max;
    }

    @Override // android.graphics.drawable.Drawable
    public final Rect getDirtyBounds() {
        return this.D;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    public final boolean h() {
        ValueAnimator valueAnimator = this.t;
        return valueAnimator != null && valueAnimator.isRunning();
    }

    public final float i() {
        CharSequence charSequence = this.o;
        float f = 0.0f;
        float f2 = (charSequence == null || charSequence.length() <= 0) ? 0.0f : 1.0f;
        CharSequence charSequence2 = this.i;
        if (charSequence2 != null && charSequence2.length() > 0) {
            f = 1.0f;
        }
        return pl.T1(f2, f, this.o != null ? this.r : 1.0f);
    }

    public final StaticLayout j(int i, CharSequence charSequence) {
        if (i <= 0) {
            Point point = pl.q;
            i = Math.min(point.x, point.y);
        }
        return StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), this.a, i).setMaxLines(1).setLineSpacing(0.0f, 1.0f).setAlignment(Layout.Alignment.ALIGN_NORMAL).setEllipsize(TextUtils.TruncateAt.END).setEllipsizedWidth(i).setIncludePad(this.T).build();
    }

    public final void k(sn snVar, CharSequence charSequence, int i, int i2) {
        if (!this.H || charSequence.length() <= 1) {
            snVar.b(charSequence);
            return;
        }
        int i3 = 0;
        while (i3 < charSequence.length()) {
            int i4 = i3 + 1;
            snVar.b(charSequence.subSequence(i3, i4));
            i3 = i4;
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [int, short] */
    public final void m(float f, long j, float f2, k63 k63Var) {
        this.z = f;
        this.w = (int) j;
        this.y = f2;
        this.x = k63Var;
    }

    public final void n(float f, long j, k63 k63Var) {
        m(f, j, 1.0f, k63Var);
    }

    public final void o(float f, float f2, float f3, float f4) {
        int i = (int) f;
        int i2 = (int) f2;
        int i3 = (int) f3;
        int i4 = (int) f4;
        super.setBounds(i, i2, i3, i4);
        this.D.set(i, i2, i3, i4);
    }

    public final void p(RectF rectF) {
        setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
    }

    public final void q(boolean z) {
        this.P = z;
        invalidateSelf();
    }

    public final void r(boolean z, boolean z2) {
        this.E = z;
        this.F = true;
        this.G = z2;
        this.H = false;
        this.I = false;
    }

    public final void s(float f, float f2, int i) {
        this.V = true;
        this.W = f;
        this.X = f2;
        this.Y = i;
        this.a.setShadowLayer(f, 0.0f, f2, i);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.C = i;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setBounds(Rect rect) {
        super.setBounds(rect);
        this.D.set(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.a.setColorFilter(colorFilter);
    }

    /* JADX WARN: Code restructure failed: missing block: B:75:0x00ea, code lost:
    
        r0.b(r13.subSequence(0, r8));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(CharSequence charSequence, boolean z, boolean z2) {
        float f;
        int i;
        int i2;
        final byte b = 0;
        boolean z3 = (this.i == null || charSequence == null) ? false : z;
        CharSequence charSequence2 = charSequence == null ? "" : charSequence;
        int i3 = this.N;
        if (i3 <= 0) {
            i3 = this.D.width();
        }
        final byte b2 = 1;
        if (!z3) {
            ValueAnimator valueAnimator = this.t;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.t = null;
            this.u = null;
            this.v = false;
            this.r = 0.0f;
            this.q = 0.0f;
            if (charSequence2.equals(this.i)) {
                f = 0.0f;
            } else {
                if (this.n != null) {
                    int i4 = 0;
                    while (true) {
                        rn[] rnVarArr = this.n;
                        if (i4 >= rnVarArr.length) {
                            break;
                        }
                        rn rnVar = rnVarArr[i4];
                        un unVar = rnVar.i;
                        if (unVar.getCallback() instanceof View) {
                            pm.release((View) unVar.getCallback(), rnVar.a);
                        }
                        i4++;
                    }
                }
                this.n = null;
                this.h = new rn[]{new rn(this, j(i3, charSequence2), 0.0f, -1)};
                this.i = charSequence2;
                f = 0.0f;
                rn rnVar2 = this.h[0];
                this.d = rnVar2.f;
                this.g = 0.0f;
                this.f = 0.0f;
                this.e = 0.0f;
                f(rnVar2);
                this.c = pl.L1(this.i);
            }
            b();
            this.o = null;
            this.j = f;
            this.m = f;
            this.l = f;
            this.k = f;
            invalidateSelf();
            Runnable runnable = this.c0;
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        if (TextUtils.equals(charSequence2, this.i)) {
            return;
        }
        if (this.K) {
            ValueAnimator valueAnimator2 = this.t;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
                this.t = null;
            }
        } else if (h()) {
            this.u = charSequence2;
            this.v = z2;
            return;
        }
        this.o = this.i;
        this.i = charSequence2;
        final ArrayList arrayList = new ArrayList();
        final int i5 = i3;
        final ArrayList arrayList2 = new ArrayList();
        this.d = 0.0f;
        this.j = 0.0f;
        this.g = 0.0f;
        this.f = 0.0f;
        this.e = 0.0f;
        this.m = 0.0f;
        this.l = 0.0f;
        this.k = 0.0f;
        this.c = pl.L1(this.i);
        nn nnVar = new nn((Object) this, i5, (Object) arrayList2, (Object) arrayList, (byte) 0);
        sn snVar = new sn(this) { // from class: on
            public final /* synthetic */ un b;

            {
                this.b = this;
            }

            @Override // sn
            public final void b(CharSequence charSequence3) {
                byte b3 = b;
                ArrayList arrayList3 = arrayList;
                int i6 = i5;
                un unVar2 = this.b;
                switch (b3) {
                    case 0:
                        rn rnVar3 = new rn(unVar2, unVar2.j(i6 - ((int) Math.ceil(unVar2.d)), charSequence3), unVar2.d, -1);
                        arrayList3.add(rnVar3);
                        unVar2.d += rnVar3.f;
                        unVar2.f(rnVar3);
                        break;
                    default:
                        rn rnVar4 = new rn(unVar2, unVar2.j(i6 - ((int) Math.ceil(unVar2.j)), charSequence3), unVar2.j, -1);
                        arrayList3.add(rnVar4);
                        unVar2.j += rnVar4.f;
                        unVar2.g(rnVar4);
                        break;
                }
            }
        };
        sn snVar2 = new sn(this) { // from class: on
            public final /* synthetic */ un b;

            {
                this.b = this;
            }

            @Override // sn
            public final void b(CharSequence charSequence3) {
                byte b3 = b2;
                ArrayList arrayList3 = arrayList2;
                int i6 = i5;
                un unVar2 = this.b;
                switch (b3) {
                    case 0:
                        rn rnVar3 = new rn(unVar2, unVar2.j(i6 - ((int) Math.ceil(unVar2.d)), charSequence3), unVar2.d, -1);
                        arrayList3.add(rnVar3);
                        unVar2.d += rnVar3.f;
                        unVar2.f(rnVar3);
                        break;
                    default:
                        rn rnVar4 = new rn(unVar2, unVar2.j(i6 - ((int) Math.ceil(unVar2.j)), charSequence3), unVar2.j, -1);
                        arrayList3.add(rnVar4);
                        unVar2.j += rnVar4.f;
                        unVar2.g(rnVar4);
                        break;
                }
            }
        };
        boolean z4 = this.E;
        CharSequence charSequence3 = this.o;
        if (z4) {
            charSequence3 = new tn(charSequence3);
        }
        boolean z5 = this.E;
        CharSequence charSequence4 = this.i;
        if (z5) {
            charSequence4 = new tn(charSequence4);
        }
        if (this.M) {
            k(snVar2, charSequence3, 0, charSequence3.length());
            k(snVar, charSequence4, 0, charSequence4.length());
        } else if (this.I) {
            int min = Math.min(charSequence4.length(), charSequence3.length());
            int i6 = 0;
            while (i6 < min && l(i6, i6, charSequence4, charSequence3)) {
                i6++;
            }
            int length = charSequence4.length();
            int length2 = charSequence3.length();
            while (length > i6 && length2 > i6 && l(length - 1, length2 - 1, charSequence4, charSequence3)) {
                length--;
                length2--;
            }
            if (length > i6) {
                k(snVar, charSequence4.subSequence(i6, length), i6, length);
            }
            if (length2 > i6) {
                k(snVar2, charSequence3.subSequence(i6, length2), i6, length2);
            }
            if (length < charSequence4.length()) {
                CharSequence subSequence = charSequence4.subSequence(length, charSequence4.length());
                charSequence4.length();
                nnVar.b(subSequence);
            }
        } else if (this.F) {
            int min2 = Math.min(charSequence4.length(), charSequence3.length());
            if (this.G) {
                ArrayList arrayList3 = new ArrayList();
                int i7 = 0;
                byte b3 = 1;
                for (int i8 = 0; i8 <= min2; i8++) {
                    int length3 = (charSequence4.length() - i8) - 1;
                    int length4 = (charSequence3.length() - i8) - 1;
                    byte b4 = (length3 < 0 || length4 < 0 || !l(length3, length4, charSequence4, charSequence3)) ? (byte) 0 : (byte) 1;
                    if (b3 != b4 || i8 == min2) {
                        int i9 = i8 - i7;
                        if (i9 > 0) {
                            if (arrayList3.size() != 0) {
                                b3 = b2;
                            }
                            arrayList3.add(Integer.valueOf(i9));
                            b2 = b3;
                        }
                        b3 = b4;
                        i7 = i8;
                    }
                }
                int length5 = charSequence4.length() - min2;
                int length6 = charSequence3.length() - min2;
                if (length5 > 0) {
                    k(snVar, charSequence4.subSequence(0, length5), 0, length5);
                }
                if (length6 > 0) {
                    k(snVar2, charSequence3.subSequence(0, length6), 0, length6);
                }
                int size = arrayList3.size() - 1;
                while (size >= 0) {
                    int intValue = ((Integer) arrayList3.get(size)).intValue();
                    if ((size % 2 == 0 ? (byte) 1 : (byte) 0) == b2) {
                        i2 = size;
                        if (charSequence4.length() > charSequence3.length()) {
                            nnVar.b(charSequence4.subSequence(length5, length5 + intValue));
                        } else {
                            nnVar.b(charSequence3.subSequence(length6, length6 + intValue));
                        }
                    } else {
                        i2 = size;
                        int i10 = length5 + intValue;
                        k(snVar, charSequence4.subSequence(length5, i10), length5, i10);
                        int i11 = length6 + intValue;
                        k(snVar2, charSequence3.subSequence(length6, i11), length6, i11);
                    }
                    length5 += intValue;
                    length6 += intValue;
                    size = i2 - 1;
                }
            } else {
                boolean z6 = true;
                int i12 = 0;
                int i13 = 0;
                while (i12 <= min2) {
                    boolean z7 = i12 < min2 && l(i12, i12, charSequence4, charSequence3);
                    if (z6 != z7 || i12 == min2) {
                        if (i12 - i13 > 0) {
                            if (z6) {
                                k(nnVar, charSequence4.subSequence(i13, i12), i13, i12);
                            } else {
                                k(snVar, charSequence4.subSequence(i13, i12), i13, i12);
                                k(snVar2, charSequence3.subSequence(i13, i12), i13, i12);
                            }
                        }
                        i13 = i12;
                        z6 = z7;
                    }
                    i12++;
                }
                if (charSequence4.length() - min2 > 0) {
                    k(snVar, charSequence4.subSequence(min2, charSequence4.length()), min2, charSequence4.length());
                }
                if (charSequence3.length() - min2 > 0) {
                    k(snVar2, charSequence3.subSequence(min2, charSequence3.length()), min2, charSequence3.length());
                }
            }
        } else {
            int min3 = Math.min(charSequence4.length(), charSequence3.length());
            boolean z8 = true;
            int i14 = 0;
            int i15 = 0;
            int i16 = 0;
            int i17 = 0;
            while (i14 <= min3) {
                boolean z9 = i14 < min3 && l(i14, i15, charSequence4, charSequence3);
                if (z8 != z9 || i14 == min3) {
                    if (i14 == min3) {
                        i14 = charSequence4.length();
                        i15 = charSequence3.length();
                    }
                    i = min3;
                    int i18 = i14 - i16;
                    boolean z10 = z8;
                    int i19 = i15 - i17;
                    if (i18 > 0 || i19 > 0) {
                        if (i18 == i19 && z10) {
                            nnVar.b(charSequence4.subSequence(i16, i14));
                        } else {
                            if (i18 > 0) {
                                k(snVar, charSequence4.subSequence(i16, i14), i16, i14);
                            }
                            if (i19 > 0) {
                                k(snVar2, charSequence3.subSequence(i17, i15), i17, i15);
                            }
                        }
                    }
                    i16 = i14;
                    i17 = i15;
                    z8 = z9;
                } else {
                    i = min3;
                }
                if (z9) {
                    i15++;
                }
                i14++;
                min3 = i;
            }
        }
        if (this.n != null) {
            int i20 = 0;
            while (true) {
                rn[] rnVarArr2 = this.n;
                if (i20 >= rnVarArr2.length) {
                    break;
                }
                rn rnVar3 = rnVarArr2[i20];
                un unVar2 = rnVar3.i;
                if (unVar2.getCallback() instanceof View) {
                    pm.release((View) unVar2.getCallback(), rnVar3.a);
                }
                i20++;
            }
        }
        this.n = null;
        rn[] rnVarArr3 = this.h;
        if (rnVarArr3 == null || rnVarArr3.length != arrayList.size()) {
            this.h = new rn[arrayList.size()];
        }
        arrayList.toArray(this.h);
        b();
        rn[] rnVarArr4 = this.n;
        if (rnVarArr4 == null || rnVarArr4.length != arrayList2.size()) {
            this.n = new rn[arrayList2.size()];
        }
        arrayList2.toArray(this.n);
        ValueAnimator valueAnimator3 = this.t;
        if (valueAnimator3 != null) {
            valueAnimator3.cancel();
        }
        this.s = z2;
        this.r = 0.0f;
        this.q = 0.0f;
        this.t = ValueAnimator.ofFloat(0.0f, 1.0f);
        Runnable runnable2 = this.c0;
        if (runnable2 != null) {
            runnable2.run();
        }
        this.t.addUpdateListener(new g0(this, (byte) 5));
        this.t.addListener(new h0(this, (byte) 9));
        this.t.setStartDelay(0L);
        this.t.setDuration(this.w);
        this.t.setInterpolator(d0);
        this.t.start();
    }

    public final void u(int i) {
        this.a.setColor(i);
        this.C = Color.alpha(i);
    }

    public final void v(int i, boolean z) {
        ValueAnimator valueAnimator = this.Z;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.Z = null;
        }
        if (!z) {
            u(i);
            return;
        }
        int color = this.a.getColor();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.Z = ofFloat;
        byte b = 0;
        ofFloat.addUpdateListener(new pn(this, color, i, b));
        this.Z.addListener(new qn(this, i, b));
        this.Z.setDuration(240L);
        this.Z.setInterpolator(k63.h);
        this.Z.start();
    }

    public final void w(float f) {
        TextPaint textPaint = this.a;
        float textSize = textPaint.getTextSize();
        textPaint.setTextSize(f);
        if (Math.abs(textSize - f) > 0.5f) {
            int i = this.N;
            if (i <= 0) {
                i = this.D.width();
            }
            int i2 = 0;
            if (this.h != null) {
                this.d = 0.0f;
                this.g = 0.0f;
                this.f = 0.0f;
                this.e = 0.0f;
                int i3 = 0;
                while (true) {
                    rn[] rnVarArr = this.h;
                    if (i3 >= rnVarArr.length) {
                        break;
                    }
                    StaticLayout j = j(i - ((int) Math.ceil(Math.min(this.d, this.j))), rnVarArr[i3].b.getText());
                    rn[] rnVarArr2 = this.h;
                    rn rnVar = rnVarArr2[i3];
                    rnVarArr2[i3] = new rn(this, j, rnVar.c, rnVar.d);
                    float f2 = this.d;
                    rn rnVar2 = this.h[i3];
                    this.d = f2 + rnVar2.f;
                    f(rnVar2);
                    i3++;
                }
            }
            if (this.n != null) {
                this.j = 0.0f;
                this.m = 0.0f;
                this.l = 0.0f;
                this.k = 0.0f;
                while (true) {
                    rn[] rnVarArr3 = this.n;
                    if (i2 >= rnVarArr3.length) {
                        break;
                    }
                    StaticLayout j2 = j(i - ((int) Math.ceil(Math.min(this.d, this.j))), rnVarArr3[i2].b.getText());
                    rn[] rnVarArr4 = this.n;
                    rn rnVar3 = rnVarArr4[i2];
                    rnVarArr4[i2] = new rn(this, j2, rnVar3.c, rnVar3.d);
                    float f3 = this.j;
                    rn rnVar4 = this.n[i2];
                    this.j = f3 + rnVar4.f;
                    g(rnVar4);
                    i2++;
                }
            }
            invalidateSelf();
        }
    }

    public final void x(Typeface typeface) {
        this.a.setTypeface(typeface);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setBounds(int i, int i2, int i3, int i4) {
        super.setBounds(i, i2, i3, i4);
        this.D.set(i, i2, i3, i4);
    }

    public un(boolean z, boolean z2, boolean z3) {
        this(z, z2, z3, false, false);
    }
}
