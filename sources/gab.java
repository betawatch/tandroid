// default package

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.CornerPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.os.Build;
import android.os.SystemClock;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class gab {
    public float A;
    public final dab B;
    public ln C;
    public ln D;
    private final Path E;
    public float F;
    public float G;
    public float H;
    public int I;
    public StaticLayout J;
    public final Paint K;
    public LinearGradient L;
    public float M;
    public float N;
    public final dab O;
    public final dab P;
    public boolean Q;
    public final eab R;
    public final View a;
    public final TextPaint b;
    public final co c;
    public final n76 d;
    public final ec6 e;
    private final Path f;
    public final Paint g;
    public final TextPaint h;
    public final Paint i;
    public final un j;
    public float k;
    public int l;
    public float m;
    public float n;
    public boolean o;
    public boolean p;
    public CharSequence q;
    public StaticLayout r;
    public final ArrayList s;
    public CharSequence t;
    public StaticLayout u;
    public int v;
    public final dab w;
    public final dab x;
    public long y;
    public boolean z;

    public gab(View view, TextPaint textPaint) {
        co coVar = new co();
        this.c = coVar;
        n76 n76Var = new n76(true);
        this.d = n76Var;
        ec6 ec6Var = new ec6();
        this.e = ec6Var;
        Path path = new Path();
        this.f = path;
        Paint paint = new Paint();
        this.g = paint;
        this.h = new TextPaint(1);
        Paint paint2 = new Paint(1);
        this.i = paint2;
        this.k = 0.4f;
        this.m = 0.0f;
        this.n = 1.0f;
        this.p = false;
        this.q = "";
        this.s = new ArrayList();
        this.v = -1;
        this.w = new dab();
        this.x = new dab(80L);
        this.B = new dab();
        this.E = new Path();
        this.F = Float.NaN;
        this.G = Float.NaN;
        this.H = Float.NaN;
        this.I = -2;
        this.K = new Paint(1);
        this.M = Float.NaN;
        this.N = Float.NaN;
        this.O = new dab();
        this.P = new dab();
        this.R = new eab();
        this.a = view;
        this.b = textPaint;
        q33 q33Var = q33.h;
        this.j = new un(view, 0L, 320L, q33Var);
        coVar.b = textPaint;
        coVar.l = 0.3f;
        coVar.i = (short) 420;
        coVar.n = q33Var;
        coVar.m = 0.15f;
        coVar.j = (byte) 7;
        coVar.k = (short) 160;
        yo yoVar = new yo(view, (byte) 12);
        coVar.setCallback(yoVar);
        n76Var.c = true;
        ec6Var.l(path);
        ec6Var.u = 0.65f;
        ec6Var.h(0.0f);
        paint.setStyle(Paint.Style.FILL);
        paint.setPathEffect(new CornerPathEffect(pm.M(4.0f)));
        ec6Var.setCallback(yoVar);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    public static float a(StaticLayout staticLayout, int i) {
        return staticLayout.getLineBottom(i) - (i == staticLayout.getLineCount() + (-1) ? staticLayout.getBottomPadding() : 0);
    }

    public static StaticLayout h(CharSequence charSequence, TextPaint textPaint, int i, float f, float f2, boolean z, int i2) {
        StaticLayout.Builder hyphenationFrequency = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, Math.max(1, i)).setAlignment(Layout.Alignment.ALIGN_NORMAL).setIncludePad(true).setLineSpacing(f, f2).setBreakStrategy(i2).setHyphenationFrequency(0);
        if (Build.VERSION.SDK_INT >= 28) {
            hyphenationFrequency.setUseLineSpacingFromFallbacks(z);
        }
        return hyphenationFrequency.build();
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x02ec  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(float f, float f2, float f3, int i, Canvas canvas) {
        float f4;
        StaticLayout staticLayout;
        float f5;
        float f6;
        dab dabVar;
        gab gabVar;
        Canvas canvas2;
        co coVar;
        ln lnVar;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        float f12;
        float f13;
        dab dabVar2;
        long uptimeMillis = SystemClock.uptimeMillis();
        l(true);
        int i2 = i();
        float M = f - pm.M(8.0f);
        float max = Math.max(i, this.l) + f + pm.M(8.0f);
        if (this.y != 0 && !this.z) {
            float f14 = (uptimeMillis - r11) / 360.0f;
            if (f14 < 1.0f) {
                f4 = 1.0f - q33.g.getInterpolation(f14);
                float e = this.j.e(this.u == null && !this.z);
                staticLayout = this.u;
                View view = this.a;
                dab dabVar3 = this.w;
                if (staticLayout != null) {
                    f5 = f;
                    f6 = f2;
                    dabVar = dabVar3;
                    gabVar = this;
                } else {
                    if (!this.z && f4 > 0.0f && staticLayout != null) {
                        float a = this.v >= 0 ? dabVar3.a() : 0.0f;
                        float height = this.u.getHeight() + f2 + a + pm.M(4.0f);
                        if (e > 0.0f) {
                            StaticLayout staticLayout2 = this.J;
                            f9 = 0.0f;
                            StaticLayout staticLayout3 = this.u;
                            ec6 ec6Var = this.e;
                            if (staticLayout2 != staticLayout3 || this.I != this.v || Math.abs(this.F - f2) >= 0.5f || Math.abs(this.G - a) >= 0.5f || Math.abs(this.H - f) >= 0.5f) {
                                this.J = this.u;
                                this.H = f;
                                this.F = f2;
                                this.G = a;
                                this.I = this.v;
                                n76 n76Var = this.d;
                                n76Var.rewind();
                                StaticLayout staticLayout4 = this.u;
                                if (staticLayout4 != null) {
                                    int length = staticLayout4.getText().length();
                                    f7 = f4;
                                    int i3 = this.v;
                                    f8 = e;
                                    int min = i3 >= 0 ? Math.min(length, this.u.getLineStart(i3)) : length;
                                    dabVar = dabVar3;
                                    n76Var.e(this.u, 0, f, f2);
                                    this.u.getSelectionPath(0, min, n76Var);
                                    if (min < length) {
                                        n76Var.e(this.u, min, f, f2 + a);
                                        this.u.getSelectionPath(min, length, n76Var);
                                    }
                                    n76Var.a();
                                } else {
                                    f7 = f4;
                                    f8 = e;
                                    dabVar = dabVar3;
                                }
                                this.f.rewind();
                                this.g.getFillPath(n76Var, this.f);
                                ec6Var.k();
                            } else {
                                f7 = f4;
                                f8 = e;
                                dabVar = dabVar3;
                            }
                            ec6Var.setBounds((int) M, (int) (f2 - pm.M(4.0f)), (int) max, (int) Math.ceil(height));
                        } else {
                            f7 = f4;
                            f8 = e;
                            dabVar = dabVar3;
                            f9 = 0.0f;
                        }
                        float f15 = f8 * f7;
                        float f16 = this.k * f7;
                        dab dabVar4 = this.P;
                        if (f3 > f9) {
                            dabVar4.c(this.Q, f3);
                            int lineCount = this.u.getLineCount() - 1;
                            float a2 = a(this.u, lineCount);
                            int i4 = this.v;
                            float f17 = a2 + ((i4 < 0 || lineCount < i4) ? f9 : a);
                            if (f17 > f3 + pm.M(2.0f)) {
                                float f18 = f9;
                                if (e(f18, f18, a).a < f17) {
                                    f13 = 1.0f;
                                    boolean z = !this.Q || this.q.length() == 0;
                                    dabVar2 = this.O;
                                    dabVar2.c(z, f13);
                                    this.Q = true;
                                    float a3 = dabVar2.a();
                                    if (!dabVar2.b() || dabVar4.b()) {
                                        view.invalidate();
                                    }
                                    f10 = a3;
                                }
                            }
                            f13 = 0.0f;
                            if (this.Q) {
                            }
                            dabVar2 = this.O;
                            dabVar2.c(z, f13);
                            this.Q = true;
                            float a32 = dabVar2.a();
                            if (!dabVar2.b()) {
                            }
                            view.invalidate();
                            f10 = a32;
                        } else {
                            f10 = 0.0f;
                        }
                        if (f10 <= 0.0f) {
                            d(canvas, f, f2, a, M, max, f15, f16);
                            gabVar = this;
                            f5 = f;
                            f6 = f2;
                            canvas2 = canvas;
                        } else {
                            float f19 = a;
                            float a4 = dabVar4.a();
                            float f20 = f2 + a4;
                            float min2 = f20 - Math.min(pm.M(24.0f), a4);
                            int save = canvas.save();
                            canvas.clipRect(M, f2 - pm.M(8.0f), max, min2);
                            d(canvas, f, f2, f19, M, max, f15, f16);
                            canvas.restoreToCount(save);
                            int saveLayerAlpha = canvas.saveLayerAlpha(M, min2, max, f20, jq7.d4);
                            canvas.clipRect(M, min2, max, f20);
                            d(canvas, f, f2, f19, M, max, f15, f16);
                            gabVar = this;
                            f6 = f2;
                            f5 = f;
                            LinearGradient linearGradient = gabVar.L;
                            Paint paint = gabVar.K;
                            if (linearGradient != null && gabVar.M == min2 && gabVar.N == f20) {
                                f12 = f20;
                                f11 = min2;
                            } else {
                                gabVar.M = min2;
                                gabVar.N = f20;
                                LinearGradient linearGradient2 = new LinearGradient(0.0f, min2, 0.0f, f20, 0, -16777216, Shader.TileMode.CLAMP);
                                f11 = min2;
                                f12 = f20;
                                gabVar.L = linearGradient2;
                                paint.setShader(linearGradient2);
                                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                            }
                            paint.setAlpha(Math.round(f10 * 255.0f));
                            canvas2 = canvas;
                            canvas2.drawRect(M, f11, max, f12, paint);
                            canvas2.restoreToCount(saveLayerAlpha);
                        }
                        canvas2.save();
                        canvas2.translate(f5, f6);
                        coVar = gabVar.c;
                        coVar.draw(canvas2);
                        lnVar = gabVar.C;
                        if (lnVar != null && !lnVar.a.isEmpty() && i2 > 0 && gabVar.r != null) {
                            gabVar.E.rewind();
                            gabVar.r.getSelectionPath(0, i2, gabVar.E);
                            canvas2.clipPath(gabVar.E);
                            pn.drawAnimatedEmojis(canvas2, gabVar.r, gabVar.C, 0.0f, null, 0.0f, r1.getHeight(), 0.0f, 1.0f);
                        }
                        canvas.restore();
                        if (!coVar.g() || dabVar.b() || gabVar.x.b() || gabVar.B.b() || !(gabVar.y == 0 || gabVar.z)) {
                            view.invalidate();
                        }
                        return;
                    }
                    gabVar = this;
                    f5 = f;
                    f6 = f2;
                    dabVar = dabVar3;
                }
                canvas2 = canvas;
                canvas2.save();
                canvas2.translate(f5, f6);
                coVar = gabVar.c;
                coVar.draw(canvas2);
                lnVar = gabVar.C;
                if (lnVar != null) {
                    gabVar.E.rewind();
                    gabVar.r.getSelectionPath(0, i2, gabVar.E);
                    canvas2.clipPath(gabVar.E);
                    pn.drawAnimatedEmojis(canvas2, gabVar.r, gabVar.C, 0.0f, null, 0.0f, r1.getHeight(), 0.0f, 1.0f);
                }
                canvas.restore();
                if (coVar.g()) {
                }
                view.invalidate();
            }
            this.z = true;
        }
        f4 = 1.0f;
        float e2 = this.j.e(this.u == null && !this.z);
        staticLayout = this.u;
        View view2 = this.a;
        dab dabVar32 = this.w;
        if (staticLayout != null) {
        }
        canvas2 = canvas;
        canvas2.save();
        canvas2.translate(f5, f6);
        coVar = gabVar.c;
        coVar.draw(canvas2);
        lnVar = gabVar.C;
        if (lnVar != null) {
        }
        canvas.restore();
        if (coVar.g()) {
        }
        view2.invalidate();
    }

    public final void c(Canvas canvas, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9) {
        if (f7 <= f6) {
            return;
        }
        int save = canvas.save();
        canvas.clipRect(f4, f6, f5, f7);
        if (f8 > 0.0f) {
            int i = (int) (255.0f * f8);
            ec6 ec6Var = this.e;
            if (ec6Var.w.getAlpha() != i) {
                ec6Var.setAlpha(i);
            }
            ec6Var.draw(canvas);
        }
        if (f9 > 0.0f) {
            int i2 = this.v;
            StaticLayout staticLayout = this.u;
            float lineTop = i2 >= 0 ? staticLayout.getLineTop(i2) : staticLayout.getHeight();
            float min = Math.min(1.0f, Math.max(0.0f, f9));
            TextPaint textPaint = this.h;
            TextPaint textPaint2 = this.b;
            textPaint.set(textPaint2);
            textPaint.setColor((textPaint2.getColor() & 16777215) | (Math.round(Color.alpha(r3) * min) << 24));
            textPaint.linkColor = (16777215 & textPaint2.linkColor) | (Math.round(Color.alpha(r2) * min) << 24);
            try {
                canvas.save();
                canvas.translate(f, f2);
                canvas.clipRect(-pm.M(4.0f), -pm.M(4.0f), this.l + pm.M(4.0f), lineTop);
                this.u.draw(canvas);
                pn.drawAnimatedEmojis(canvas, this.u, this.D, 0.0f, null, 0.0f, lineTop, 0.0f, f9);
                canvas.restore();
                if (this.v >= 0) {
                    canvas.save();
                    canvas.translate(f, f2 + f3);
                    canvas.clipRect(-pm.M(4.0f), lineTop, this.l + pm.M(4.0f), this.u.getHeight() + pm.M(4.0f));
                    this.u.draw(canvas);
                    pn.drawAnimatedEmojis(canvas, this.u, this.D, 0.0f, null, lineTop, r2.getHeight(), 0.0f, f9);
                    canvas.restore();
                }
            } catch (Exception e) {
                xc4.g(e, true);
            }
        }
        canvas.restoreToCount(save);
    }

    public final void d(Canvas canvas, float f, float f2, float f3, float f4, float f5, float f6, float f7) {
        float f8;
        float height = this.u.getHeight() + f2 + f3 + pm.M(4.0f);
        float M = pm.M(48.0f);
        eab e = e(f, f2, f3);
        float f9 = e.a;
        if (e.b) {
            canvas.saveLayerAlpha(f4, e.c, f5, e.d, jq7.d4);
            c(canvas, f, f2, f3, f4, f5, e.c, e.d, f6, f7);
            float M2 = pm.M(10.0f);
            boolean z = e.f;
            Paint paint = this.i;
            if (z) {
                float f10 = e.e - M2;
                paint.setShader(new LinearGradient(f10, 0.0f, f10 - M, 0.0f, -16777216, 0, Shader.TileMode.CLAMP));
                canvas.drawRect(Math.max(f4, (e.e - M2) - M), e.c, f5, e.d, paint);
                f8 = f5;
            } else {
                float f11 = e.e + M2;
                paint.setShader(new LinearGradient(f11, 0.0f, f11 + M, 0.0f, -16777216, 0, Shader.TileMode.CLAMP));
                f8 = f5;
                canvas.drawRect(f4, e.c, Math.min(f8, e.e + M2 + M), e.d, paint);
            }
            canvas.restore();
            f9 = e.d;
        } else {
            f8 = f5;
        }
        float f12 = f9;
        if (f12 < height) {
            c(canvas, f, f2, f3, f4, f8, f12, height, f6, f7);
        }
    }

    public final eab e(float f, float f2, float f3) {
        float f4 = 4.0f;
        eab eabVar = this.R;
        eabVar.a = f2 - pm.M(4.0f);
        int i = 0;
        eabVar.b = false;
        if (this.r != null && this.u != null) {
            float a = this.x.a();
            if (a > 0.0f) {
                int floor = (int) Math.floor(a);
                float f5 = a - floor;
                int lineCount = this.r.getLineCount();
                if (floor >= lineCount) {
                    floor = lineCount - 1;
                    f5 = 1.0f;
                }
                float lineTop = f2 + this.r.getLineTop(floor);
                float lineBottom = f2 + this.r.getLineBottom(floor);
                eabVar.f = this.r.getParagraphDirection(floor) == -1;
                int lineCount2 = this.u.getLineCount();
                int i2 = 0;
                while (true) {
                    if (i2 >= lineCount2) {
                        break;
                    }
                    int i3 = this.v;
                    float f6 = f2 + ((i3 < 0 || i2 < i3) ? 0.0f : f3);
                    float lineTop2 = (this.u.getLineTop(i2) + f6) - (i2 == 0 ? pm.M(f4) : i);
                    float f7 = f4;
                    float lineBottom2 = this.u.getLineBottom(i2) + f6 + (i2 == lineCount2 + (-1) ? pm.M(f7) : i);
                    float lineBottom3 = ((this.u.getLineBottom(i2) + this.u.getLineTop(i2)) / 2.0f) + f6;
                    if (lineBottom3 < lineTop) {
                        eabVar.a = lineBottom2;
                        i2++;
                        f4 = f7;
                        i = 0;
                    } else if (lineBottom3 < lineBottom && f5 > 0.0f) {
                        eabVar.b = true;
                        eabVar.c = lineTop2;
                        eabVar.d = lineBottom2;
                        boolean z = eabVar.f;
                        float f8 = this.l;
                        eabVar.e = z ? vd4.A(1.0f, f5, f8, f) : (f8 * f5) + f;
                    }
                }
            }
        }
        return eabVar;
    }

    public final boolean f() {
        if ((!this.z && this.u != null) || this.c.g() || this.w.b() || this.x.b() || this.B.b() || i() < this.q.length()) {
            return false;
        }
        ArrayList arrayList = this.s;
        return !arrayList.isEmpty() && ((fab) b50.g(1, arrayList)).b == null;
    }

    public final void g() {
        this.J = null;
        if (this.t == null || this.l <= 0) {
            this.u = null;
            return;
        }
        TextPaint textPaint = this.b;
        TextPaint textPaint2 = this.h;
        textPaint2.set(textPaint);
        StaticLayout h = h(this.t, textPaint2, this.l, this.m, this.n, this.o, this.p ? 1 : 0);
        this.u = h;
        this.D = pn.update(0, this.a, this.D, h);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x005e, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int i() {
        int length = this.q.length();
        co coVar = this.c;
        ArrayList arrayList = coVar.e;
        CharSequence charSequence = coVar.d;
        int length2 = charSequence == null ? 0 : charSequence.length();
        long uptimeMillis = SystemClock.uptimeMillis();
        int i = 0;
        loop0: while (true) {
            if (i >= arrayList.size()) {
                break;
            }
            bo boVar = (bo) arrayList.get(i);
            if (boVar.q != null) {
                if (uptimeMillis < boVar.p) {
                    int i2 = 0;
                    while (true) {
                        zn[] znVarArr = boVar.q;
                        if (i2 < znVarArr.length) {
                            zn znVar = znVarArr[i2];
                            if (znVar.g > uptimeMillis) {
                                length2 = znVar.a;
                                break loop0;
                            }
                            i2++;
                        }
                    }
                } else {
                    continue;
                }
                i++;
            } else {
                if (boVar.o > 0 && boVar.n > uptimeMillis && boVar.l <= 0.01f) {
                    length2 = boVar.d;
                    break;
                }
                i++;
            }
        }
        return Math.min(length, length2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x00ca, code lost:
    
        if ((r10.b == null) == (r9.b == null)) goto L56;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(CharSequence charSequence, int i, CharSequence charSequence2, int i2, boolean z) {
        int i3;
        CharSequence charSequence3;
        CharSequence charSequence4;
        View view = this.a;
        boolean z2 = false;
        boolean z3 = z && this.r != null && this.l > 0 && view.isAttachedToWindow();
        int length = charSequence.length();
        boolean z4 = charSequence2 != null && charSequence2.length() > 0;
        int max = Math.max(0, Math.min(length, i));
        if (z4) {
            i3 = Math.max(0, Math.min(i2, charSequence2.length()));
            charSequence3 = charSequence2;
        } else {
            i3 = 0;
            charSequence3 = null;
        }
        fab fabVar = new fab(max, i3, charSequence3);
        ArrayList arrayList = this.s;
        if (!z3) {
            arrayList.clear();
            this.A = 0.0f;
            this.v = -1;
            this.w.c(false, 0.0f);
            this.x.c(false, 0.0f);
            this.y = 0L;
            this.z = !z4;
            if (z4) {
                if (i > 0 && (charSequence4 = this.t) != null && charSequence2.length() <= charSequence4.length()) {
                    int length2 = charSequence4.length() - charSequence2.length();
                    for (int i4 = 0; i4 < charSequence2.length(); i4++) {
                        if (charSequence4.charAt(length2 + i4) == charSequence2.charAt(i4)) {
                        }
                    }
                }
                this.t = charSequence2;
                break;
            }
            if (!z4) {
                this.t = null;
            }
            g();
        }
        fab fabVar2 = arrayList.isEmpty() ? null : (fab) b50.g(1, arrayList);
        if (fabVar2 != null && fabVar2.a == fabVar.a) {
        }
        arrayList.add(fabVar);
        this.q = charSequence;
        int i5 = this.l;
        if (i5 > 0) {
            StaticLayout h = h(charSequence, this.b, i5, this.m, this.n, this.o, 0);
            this.r = h;
            this.C = pn.update(0, view, this.C, h);
            this.c.m(this.r, z3);
            l(z3);
        }
        if (!z3) {
            if (this.u != null && !this.z) {
                z2 = true;
            }
            this.j.g(z2, true);
        }
        view.invalidate();
    }

    public final void k(int i) {
        int max = Math.max(1, i);
        if (this.l == max) {
            return;
        }
        this.l = max;
        boolean z = false;
        this.Q = false;
        this.A = 0.0f;
        this.v = -1;
        this.w.c(false, 0.0f);
        StaticLayout h = h(this.q, this.b, this.l, this.m, this.n, this.o, 0);
        this.r = h;
        this.C = pn.update(0, this.a, this.C, h);
        this.c.m(this.r, false);
        g();
        l(false);
        if (this.u != null && !this.z) {
            z = true;
        }
        this.j.g(z, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x014a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l(boolean z) {
        float f;
        boolean z2;
        float f2;
        float f3;
        float f4;
        float f5;
        if (this.r == null) {
            return;
        }
        int i = z ? i() : this.q.length();
        fab fabVar = null;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.s;
            if (i2 >= arrayList.size()) {
                break;
            }
            if (((fab) arrayList.get(i2)).a <= i) {
                fabVar = (fab) arrayList.get(i2);
            }
            i2++;
        }
        int i3 = i;
        while (true) {
            if (i3 <= 0) {
                f = 0.0f;
                break;
            } else {
                if (this.q.charAt(i3 - 1) != '\n') {
                    StaticLayout staticLayout = this.r;
                    f = staticLayout.getLineBottom(staticLayout.getLineForOffset(i3));
                    break;
                }
                i3--;
            }
        }
        dab dabVar = this.w;
        boolean z3 = true;
        if (fabVar != null) {
            CharSequence charSequence = fabVar.b;
            if (charSequence == null) {
                if (!this.z) {
                    if (!z || this.u == null) {
                        this.z = true;
                    } else if (this.y == 0) {
                        this.y = SystemClock.uptimeMillis();
                    }
                }
            } else if (this.u != null && this.t != null && charSequence.length() <= this.t.length()) {
                int length = this.t.length() - charSequence.length();
                int min = Math.min(fabVar.c, charSequence.length());
                int min2 = Math.min(i, this.q.length());
                int i4 = fabVar.a;
                loop2: while (true) {
                    z2 = z3;
                    if (i4 >= min2) {
                        break;
                    }
                    if (this.q.charAt(i4) == '\n') {
                        while (i4 < min2) {
                            if (this.q.charAt(i4) == '\n') {
                                i4++;
                            } else {
                                while (min < charSequence.length() && charSequence.charAt(min) == '\n') {
                                    min++;
                                }
                                while (min < charSequence.length() && charSequence.charAt(min) != '\n') {
                                    min++;
                                }
                            }
                        }
                        break loop2;
                    }
                    i4++;
                    z3 = z2;
                }
                int i5 = length + min;
                int i6 = i5;
                while (i6 < this.t.length() && this.t.charAt(i6) == '\n') {
                    i6++;
                }
                if (i6 < this.t.length() && i5 > 0) {
                    int lineForOffset = this.u.getLineForOffset(i5 - 1);
                    int lineForOffset2 = this.u.getLineForOffset(i6);
                    if (i3 > 0) {
                        StaticLayout staticLayout2 = this.r;
                        f5 = a(staticLayout2, staticLayout2.getLineForOffset(i3));
                    } else {
                        f5 = 0.0f;
                    }
                    if (f5 - a(this.u, lineForOffset) > dabVar.c + 0.5f && lineForOffset2 > lineForOffset) {
                        if (this.v < 0) {
                            this.v = lineForOffset2;
                        }
                        dabVar.c(z, Math.round(r5));
                    }
                }
                if (i <= 0) {
                    int lineForOffset3 = this.r.getLineForOffset(i);
                    int lineStart = this.r.getLineStart(lineForOffset3);
                    if (i >= this.r.getLineEnd(lineForOffset3) && lineForOffset3 < this.r.getLineCount() - 1) {
                        f4 = 1.0f;
                    } else if (i <= lineStart) {
                        f4 = 0.0f;
                    } else {
                        float primaryHorizontal = this.r.getPrimaryHorizontal(i);
                        StaticLayout staticLayout3 = this.r;
                        int paragraphDirection = staticLayout3.getParagraphDirection(staticLayout3.getLineForOffset(i));
                        int i7 = this.l;
                        if (paragraphDirection == -1) {
                            f3 = i7;
                            primaryHorizontal = f3 - primaryHorizontal;
                        } else {
                            f3 = i7;
                        }
                        f4 = primaryHorizontal / f3;
                    }
                    f2 = Math.max(0.0f, Math.min(1.0f, f4)) + lineForOffset3;
                } else {
                    f2 = 0.0f;
                }
                dab dabVar2 = this.x;
                if (z) {
                    dabVar2.c(false, f2);
                } else if (f2 > dabVar2.c) {
                    dabVar2.c(z2, f2);
                }
                if (fabVar != null && fabVar.b == null) {
                    f = this.r.getHeight();
                }
                if (this.u != null) {
                    f = Math.max(f, r2.getHeight() + (this.v >= 0 ? dabVar.c : 0.0f));
                }
                float max = Math.max(f, this.A);
                this.A = max;
                this.B.c(z, max);
            }
        }
        z2 = true;
        if (i <= 0) {
        }
        dab dabVar22 = this.x;
        if (z) {
        }
        if (fabVar != null) {
            f = this.r.getHeight();
        }
        if (this.u != null) {
        }
        float max2 = Math.max(f, this.A);
        this.A = max2;
        this.B.c(z, max2);
    }
}
