// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Build;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public class f5d extends FrameLayout implements tw7 {
    public static Typeface l0;
    public static Typeface m0;
    public final y4d E;
    public final FrameLayout F;
    public View.OnClickListener G;
    public final jy0 H;
    public final g19 I;
    public final Paint J;
    public float K;
    public final gn L;
    public final View M;
    public final LinearLayout N;
    public final b5d O;
    public final b5d P;
    public final zwa Q;
    public final FrameLayout.LayoutParams R;
    public String S;
    public int T;
    public final byte U;
    public float V;
    public float W;
    public boolean a;
    public int a0;
    public float b;
    public c b0;
    public final Matrix c;
    public float[] c0;
    public final Matrix d;
    public int d0;
    public final Matrix e;
    public int e0;
    public final RectF f;
    public float f0;
    public float g0;
    public float h;
    public final gn h0;
    public final gn i0;
    public o5d j0;
    public boolean k0;
    public boolean n;
    public float r;
    public float s;
    public final Matrix w;
    public final Matrix x;
    public final Matrix y;

    /* JADX WARN: Multi-variable type inference failed */
    public f5d(Context context, int i, int i2) {
        super(context);
        this.b = 1.0f;
        this.c = new Matrix();
        this.d = new Matrix();
        this.e = new Matrix();
        this.f = new RectF();
        this.s = 1.0f;
        this.w = new Matrix();
        this.x = new Matrix();
        this.y = new Matrix();
        this.J = new Paint(xw7.W2);
        final byte b = 0;
        Runnable runnable = new Runnable(this) { // from class: z4d
            public final /* synthetic */ f5d b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                f5d f5dVar = this.b;
                switch (b2) {
                    case 0:
                        f5dVar.I.invalidate();
                        break;
                    case 1:
                        f5dVar.O.invalidate();
                        f5dVar.P.invalidate();
                        break;
                    default:
                        f5dVar.H.invalidate();
                        break;
                }
            }
        };
        a73 a73Var = a73.h;
        this.L = new gn(runnable, 240L, a73Var, 0);
        this.a0 = znc.t0;
        final byte b2 = 1;
        this.h0 = new gn(new Runnable(this) { // from class: z4d
            public final /* synthetic */ f5d b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                f5d f5dVar = this.b;
                switch (b22) {
                    case 0:
                        f5dVar.I.invalidate();
                        break;
                    case 1:
                        f5dVar.O.invalidate();
                        f5dVar.P.invalidate();
                        break;
                    default:
                        f5dVar.H.invalidate();
                        break;
                }
            }
        }, 240L, a73Var, 0);
        final byte b3 = 2;
        this.i0 = new gn(new Runnable(this) { // from class: z4d
            public final /* synthetic */ f5d b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b3;
                f5d f5dVar = this.b;
                switch (b22) {
                    case 0:
                        f5dVar.I.invalidate();
                        break;
                    case 1:
                        f5dVar.O.invalidate();
                        f5dVar.P.invalidate();
                        break;
                    default:
                        f5dVar.H.invalidate();
                        break;
                }
            }
        }, 240L, a73Var, 0);
        this.T = i;
        this.U = i2;
        setClipChildren(false);
        setClipToPadding(false);
        setPadding(bm.M(12.0f), bm.M(12.0f), bm.M(12.0f), bm.M(12.0f));
        y4d y4dVar = new y4d(getContext(), this.T, i2);
        this.E = y4dVar;
        this.F = y4dVar.getFrontFace();
        float[] fArr = this.c0;
        if (fArr != null) {
            setStickerStyle(fArr);
        }
        setAdditionalTilt(this.r);
        setUseGyroscope(this.s);
        this.E.setOnClickListener(this.G);
        addView(this.E, 0, n6f.c(-2.0f, -1));
        jy0 jy0Var = new jy0((byte) 10, context, this);
        this.H = jy0Var;
        Typeface typeface = m0;
        if (typeface == null) {
            if (Build.VERSION.SDK_INT >= 26) {
                al.e();
                typeface = new Typeface.Builder(context.getAssets(), "fonts/rmono_var.ttf").setFontVariationSettings("'wght' 500").setWeight(500).build();
                m0 = typeface;
            } else {
                typeface = bm.r1("fonts/rmono.ttf");
                m0 = typeface;
            }
        }
        jy0Var.setTypeface(typeface);
        jy0Var.setTextColor(-1);
        jy0Var.setTextSize(1, 13.0f);
        jy0Var.setEllipsize(TextUtils.TruncateAt.END);
        jy0Var.setMaxLines(1);
        jy0Var.setSingleLine();
        this.F.addView(jy0Var, n6f.d(-1, -2.0f, 83, 24.0f, 0.0f, 64.0f, 17.2f));
        g19 g19Var = new g19((byte) 17, context, this);
        this.I = g19Var;
        this.F.addView(g19Var, n6f.c(-1.0f, -1));
        View view = new View(context);
        this.M = view;
        this.F.addView(view, n6f.d(1, 1.0f, 19, 24.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.N = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        FrameLayout.LayoutParams d = n6f.d(-1, -2.0f, 51, 24.0f, 71.0f, 24.0f, 0.0f);
        this.R = d;
        this.F.addView(linearLayout, d);
        b5d b5dVar = new b5d(this, context, b);
        this.O = b5dVar;
        b5dVar.getDrawable().N = bm.M(4096.0f);
        b5dVar.c.m(0.35f, 320L, 3.5f, a73Var);
        b5dVar.setScaleProperty(0.6f);
        b5dVar.setTypeface(bm.r1("fonts/gram.ttf"));
        b5dVar.setTextSize(bm.M(23.0f));
        b5dVar.setTextColor(-1);
        b5dVar.setIgnoreRTL(true);
        linearLayout.addView(b5dVar, n6f.o(-1, 28));
        b5d b5dVar2 = new b5d(this, context, b2);
        this.P = b5dVar2;
        b5dVar2.c.m(0.35f, 320L, 3.5f, a73Var);
        b5dVar2.setScaleProperty(0.6f);
        b5dVar2.setTypeface(bm.r1("fonts/gram.ttf"));
        b5dVar2.setTextSize(bm.M(14.0f));
        b5dVar2.setTextColor(-7868417);
        b5dVar2.setLayoutDirection(0);
        b5dVar2.setTextDirection(3);
        b5dVar2.setGravity(19);
        b5dVar2.setIgnoreRTL(true);
        linearLayout.addView(b5dVar2, n6f.k(0.0f, 2.0f, 0.0f, 0.0f, -1, 16));
        zwa zwaVar = new zwa(this, context);
        this.Q = zwaVar;
        zwaVar.setVisibility(8);
        this.F.addView(zwaVar, n6f.d(-2, 18.0f, 51, 20.0f, 16.0f, 0.0f, 0.0f));
    }

    public static String d(String str) {
        StringBuilder sb = new StringBuilder((str.length() / 4) + str.length());
        for (int i = 0; i < str.length(); i++) {
            if (i > 0 && i % 4 == 0) {
                sb.append(' ');
            }
            sb.append(str.charAt(i));
        }
        return sb.toString();
    }

    public static SpannableStringBuilder e(long j) {
        return c.w(new DecimalFormat("#,##0.#########", new DecimalFormatSymbols(Locale.US)).format(new BigDecimal(c.v(j, false))), 0.8f);
    }

    public static String f(String str) {
        String[] split = str.split(" ");
        if (split.length < 2) {
            return str;
        }
        int length = split.length / 2;
        StringBuilder sb = new StringBuilder(str.length() + 1);
        int i = 0;
        while (i < split.length) {
            if (i > 0) {
                sb.append(i == length ? '\n' : ' ');
            }
            sb.append(split[i]);
            i++;
        }
        return sb.toString();
    }

    public static void l(View view, Matrix matrix) {
        if (!(view.getParent() instanceof View)) {
            matrix.reset();
            return;
        }
        l((View) view.getParent(), matrix);
        matrix.preTranslate(view.getLeft() - r0.getScrollX(), view.getTop() - r0.getScrollY());
        matrix.preConcat(view.getMatrix());
    }

    public final float a() {
        float c = this.O.getDrawable().c();
        float max = Math.max(0.0f, (((((336.0f - this.U) - 48.0f) * this.F.getWidth()) / 336.0f) - this.R.leftMargin) - bm.M(8.0f));
        if (c > 0.0f) {
            return Math.min(1.0f, max / c);
        }
        return 1.0f;
    }

    public final void b(final Canvas canvas, float f) {
        float width = getFrontFace().getWidth();
        float height = getFrontFace().getHeight();
        float f2 = width / 1640.0f;
        Context context = getContext();
        Typeface typeface = l0;
        if (typeface == null) {
            if (Build.VERSION.SDK_INT >= 26) {
                al.e();
                typeface = new Typeface.Builder(context.getAssets(), "fonts/rmono_var.ttf").setFontVariationSettings("'wght' 400").setWeight(400).build();
                l0 = typeface;
            } else {
                typeface = bm.r1("fonts/rmono.ttf");
                l0 = typeface;
            }
        }
        Paint paint = this.J;
        paint.setTypeface(typeface);
        paint.setTextSize(47.345238f * f2);
        paint.setTextAlign(Paint.Align.CENTER);
        float[] fArr = this.c0;
        paint.setColor(fp2.f((fArr == null || fArr.length < 18) ? 0.0f : fArr[8], m6d.b(0, fArr), m6d.b(1, fArr)));
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        final float f3 = (-(fontMetrics.ascent + fontMetrics.descent)) * 0.5f;
        final float f4 = f2 * 27.333332f;
        final String[] split = f(this.S).split("\\n");
        canvas.save();
        canvas.translate(f2 * 1527.738f, 0.5002976f * height);
        canvas.rotate(90.0f);
        c(f, new ztb(this, (byte) 24), new Runnable() { // from class: a5d
            @Override // java.lang.Runnable
            public final void run() {
                f5d f5dVar = f5d.this;
                f5dVar.getClass();
                String[] strArr = split;
                String str = strArr[0];
                float f5 = f4;
                float f6 = f3;
                Paint paint2 = f5dVar.J;
                Canvas canvas2 = canvas;
                canvas2.drawText(str, 0.0f, (-f5) + f6, paint2);
                if (strArr.length > 1) {
                    canvas2.drawText(strArr[1], 0.0f, f5 + f6, paint2);
                }
            }
        });
        canvas.restore();
    }

    public final void c(float f, e5d e5dVar, Runnable runnable) {
        e5dVar.c(f > 0.0f ? bm.M(5.0f) : 0.0f, bm.M(1.0f), Color.argb((int) (89.0f * f), 0, 0, 0));
        runnable.run();
        if (f <= 0.0f) {
            return;
        }
        e5dVar.c(bm.O(1.5f), 0.0f, Color.argb((int) (f * 140.0f), 0, 0, 0));
        this.k0 = true;
        runnable.run();
        this.k0 = false;
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.h4) {
            Object obj = objArr[0];
            c cVar = this.b0;
            if (obj == cVar) {
                m(cVar);
            }
        }
    }

    public final boolean g(View view, Matrix matrix) {
        if (!isAttachedToWindow() || !view.isAttachedToWindow() || getRootView() != view.getRootView()) {
            return false;
        }
        FrameLayout frameLayout = this.F;
        View view2 = (View) ((View) frameLayout.getParent()).getParent();
        y4d y4dVar = this.E;
        Matrix matrix2 = (Matrix) y4dVar.e.d;
        Matrix matrix3 = this.w;
        matrix3.set(matrix2);
        x4d x4dVar = y4dVar.f;
        matrix3.preTranslate(x4dVar.getLeft(), x4dVar.getTop());
        l(view2, matrix);
        matrix.preConcat(matrix3);
        matrix.preTranslate(frameLayout.getLeft() - r1.getScrollX(), frameLayout.getTop() - r1.getScrollY());
        matrix.preConcat(frameLayout.getMatrix());
        Matrix matrix4 = this.x;
        l(view, matrix4);
        Matrix matrix5 = this.y;
        if (!matrix4.invert(matrix5)) {
            return false;
        }
        matrix.postConcat(matrix5);
        return true;
    }

    public View getBalanceAnchor() {
        return this.M;
    }

    public LinearLayout getBalanceLayout() {
        return this.N;
    }

    public jo getBalanceView() {
        return this.O;
    }

    public TextView getCardHolderView() {
        return this.H;
    }

    public float getCardRotationX() {
        return this.E.getCardRotationX();
    }

    public float getCardRotationY() {
        return this.E.getCardRotationY();
    }

    public FrameLayout getFrontFace() {
        return this.F;
    }

    public int getStickerLayerIndex() {
        int indexOfChild = this.F.indexOfChild(this.H);
        int indexOfChild2 = this.F.indexOfChild(this.N);
        return indexOfChild < 0 ? indexOfChild2 < 0 ? this.F.getChildCount() : indexOfChild2 : indexOfChild2 < 0 ? indexOfChild : Math.min(indexOfChild, indexOfChild2);
    }

    public ArrayList<RectF> getStickerObstacles() {
        ArrayList<RectF> arrayList = new ArrayList<>();
        FrameLayout frameLayout = this.F;
        float width = frameLayout.getWidth() / 336.0f;
        float a = a();
        float c = this.O.getDrawable().c() * a;
        float c2 = this.P.getDrawable().c();
        FrameLayout.LayoutParams layoutParams = this.R;
        float f = layoutParams.leftMargin;
        float f2 = layoutParams.topMargin;
        float bottom = ((r4.getBottom() + r4.getTop()) / 2.0f) + f2;
        float height = (r4.getHeight() * a) / 2.0f;
        arrayList.add(new RectF(f, bottom - height, c + f, bottom + height));
        jy0 jy0Var = this.H;
        arrayList.add(new RectF(jy0Var.getLeft(), jy0Var.getTop(), jy0Var.getLeft() + Math.min(jy0Var.getWidth(), jy0Var.getPaint().measureText(jy0Var.getText().toString())), jy0Var.getBottom()));
        arrayList.add(new RectF(frameLayout.getWidth() - (34.0f * width), 18.0f * width, frameLayout.getWidth() - (12.0f * width), width * 187.0f));
        Path path = new Path();
        h(frameLayout.getWidth(), frameLayout.getHeight(), path);
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        arrayList.add(rectF);
        arrayList.add(new RectF(f, r6.getTop() + f2, c2 + f, f2 + r6.getBottom()));
        arrayList.add(this.a ? new RectF(this.f) : new RectF());
        arrayList.add(this.Q.getVisibility() == 0 ? new RectF(r13.getLeft(), r13.getTop(), r13.getRight(), r13.getBottom()) : new RectF());
        return arrayList;
    }

    public float[] getStickerStyle() {
        return this.c0;
    }

    public jo getUsdBalanceView() {
        return this.P;
    }

    public final void h(float f, float f2, Path path) {
        path.rewind();
        float f3 = 336 - this.U;
        path.addRoundRect(((f3 - 48.0f) * f) / 336.0f, 0.36097562f * f2, (f3 * f) / 336.0f, 0.5365854f * f2, (f * 8.0f) / 336.0f, 0.03902439f * f2, Path.Direction.CW);
    }

    public final void i(float f, float f2) {
        if (this.V == f && this.W == f2) {
            return;
        }
        this.V = f;
        if (f == 0.0f) {
            this.n = false;
        }
        this.W = f2;
        this.O.invalidate();
        this.P.invalidate();
    }

    public final void j(int i, long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        SpannableString spannableString = new SpannableString("GRAM");
        spannableString.setSpan(new d5d(this), 0, spannableString.length(), 33);
        spannableStringBuilder.append((CharSequence) spannableString).append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) e(j));
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) wi6.M0(2131749205, null));
        spannableStringBuilder.setSpan(new tl(this, (byte) 4), length, spannableStringBuilder.length(), 33);
        this.O.setText(spannableStringBuilder);
        long round = Math.round((j / 1.0E9d) * pk7.u1(i).n4.k.i * 100.0d);
        b5d b5dVar = this.P;
        mj0.h();
        b5dVar.setText(mj0.f("USD", 2, round, round % 100 == 0));
    }

    public final void k(long j, long j2) {
        zwa zwaVar = this.Q;
        if (j <= 0) {
            zwaVar.setVisibility(8);
            return;
        }
        String a0 = wi6.a0(null, null, 2131742408, x8d.d(j));
        String a02 = j2 > 0 ? wi6.a0(null, null, 2131742648, x8d.e(j2, true)) : null;
        zwaVar.getClass();
        zwaVar.e = new dxb(a0, 11.5f, bm.o());
        zwaVar.f = a02 != null ? new dxb(a02, 11.5f, null) : null;
        if (a02 != null) {
            a0 = ((Object) a0) + " " + ((Object) a02);
        }
        zwaVar.setContentDescription(a0);
        zwaVar.requestLayout();
        zwaVar.invalidate();
        zwaVar.setVisibility(0);
    }

    public final void m(c cVar) {
        if (cVar != null) {
            int i = cVar.a;
            setCardHolder(moc.r(znc.h(i).f()).toUpperCase());
            if (cVar.A() != null) {
                setCardNumber(d(cVar.A().toUpperCase()));
            }
            if (cVar.R()) {
                j(i, cVar.C());
            }
        }
    }

    public final void n() {
        int i;
        float f;
        if (this.j0 != null) {
            float[] fArr = this.c0;
            char c = '\t';
            int i2 = 2;
            boolean z = true;
            float f2 = 0.0f;
            if (fArr == null) {
                fArr = new float[]{0.0f, 1.0f, 1.0f, 0.0f, 1.0f, 1.0f, 0.5f, 0.5f, 1.0f, 1.0f};
            }
            float[] fArr2 = m6d.c;
            float[] fArr3 = new float[42];
            int i3 = 0;
            while (true) {
                char c2 = c;
                if (i3 >= i2) {
                    break;
                }
                int i4 = i3 << 2;
                int i5 = i4 + 10;
                boolean z2 = z;
                if (fArr.length < 18 || fArr[i5] < f2) {
                    f = f2;
                    System.arraycopy(m6d.b, 0, fArr3, i3 * 12, 12);
                    fArr3[i3 + 28] = 1.0f;
                    System.arraycopy(fArr2, 0, fArr3, (i3 * 3) + 30, 3);
                } else {
                    fArr3[i3 + 28] = 0.6f;
                    int i6 = (int) fArr[i5];
                    int i7 = i3 * 3;
                    int i8 = i7 + 30;
                    float f3 = ((i6 >> 16) & xw7.d4) / 255.0f;
                    f = f2;
                    float f4 = ((i6 >> 8) & xw7.d4) / 255.0f;
                    float f5 = (i6 & xw7.d4) / 255.0f;
                    float min = Math.min(f3, Math.min(f4, f5));
                    float max = Math.max(f3, Math.max(f4, f5)) - min;
                    float f6 = (fArr2[i2] * 0.0722f) + (fArr2[z2 ? 1 : 0] * 0.7152f) + (fArr2[0] * 0.2126f);
                    float min2 = Math.min(1.0f, max / 0.15f);
                    fArr3[i8] = ho4.z(max > f ? (f3 - min) / max : f, f6, min2, f6);
                    fArr3[i7 + 31] = ho4.z(max > f ? (f4 - min) / max : f, f6, min2, f6);
                    fArr3[i7 + 32] = ho4.z(max > f ? (f5 - min) / max : f, f6, min2, f6);
                    int i9 = (int) fArr[i5];
                    int i10 = (int) fArr[i4 + 11];
                    int o = m6d.o(-16216082, i9, i10);
                    int o2 = m6d.o(-15291399, i9, i10);
                    for (int i11 = 0; i11 < 3; i11++) {
                        int i12 = 16 - (i11 << 3);
                        float i13 = m6d.i(o, i12) * 0.73f;
                        float i14 = m6d.i(o2, i12) * 0.73f;
                        int i15 = i3 * 12;
                        fArr3[i15 + i11] = (i13 + i14) / 2.0f;
                        fArr3[i15 + 3 + i11] = i13;
                        fArr3[i15 + 6 + i11] = i14;
                        fArr3[i15 + 9 + i11] = i13;
                    }
                }
                i3++;
                c = c2;
                z = z2 ? 1 : 0;
                f2 = f;
                i2 = 2;
            }
            boolean z3 = z;
            float f7 = f2;
            int i16 = 0;
            for (int i17 = i2; i16 < i17; i17 = 2) {
                int i18 = i16 << 2;
                int f8 = (fArr.length < 18 || fArr[i18 + 10] < f7) ? fp2.f(0.2f, -16611884, -16748084) : fp2.f(0.2f, ((int) fArr[i18 + 12]) | (-16777216), ((int) fArr[i18 + 11]) | (-16777216));
                int i19 = i16 * 3;
                fArr3[i19 + 36] = ((f8 >> 16) & xw7.d4) / 255.0f;
                fArr3[i19 + 37] = ((f8 >> 8) & xw7.d4) / 255.0f;
                fArr3[i19 + 38] = (f8 & xw7.d4) / 255.0f;
                i16++;
            }
            System.arraycopy(fArr, 6, fArr3, 24, 4);
            float[] fArr4 = this.c0;
            float max2 = (fArr4 == null || fArr4.length <= 8) ? 1.0f : Math.max(f7, Math.min(1.0f, fArr4[8]));
            o5d o5dVar = this.j0;
            float V1 = bm.V1(fArr3[30], fArr3[33], max2);
            float V12 = bm.V1(fArr3[31], fArr3[34], max2);
            float V13 = bm.V1(fArr3[32], fArr3[35], max2);
            float[] fArr5 = o5d.j;
            float[] a = o5d.a(V1, V12, V13);
            float f9 = a[0];
            float f10 = a[z3 ? 1 : 0];
            float f11 = a[2];
            if (f9 == o5dVar.e && f10 == o5dVar.f && f11 == o5dVar.g) {
                return;
            }
            o5dVar.e = f9;
            o5dVar.f = f10;
            o5dVar.g = f11;
            float[] fArr6 = o5d.k;
            if (fArr6 == null) {
                fArr6 = o5d.a(0.0f, 0.47809f, 1.0f);
                o5d.k = fArr6;
            }
            float f12 = fArr6[0];
            float f13 = fArr6[z3 ? 1 : 0];
            double d = (f12 - f13) / 1.4142135623730951d;
            double d2 = ((f12 + f13) - (fArr6[2] * 2.0f)) / 2.449489742783178d;
            double d3 = (f9 - f10) / 1.4142135623730951d;
            double d4 = ((f9 + f10) - (f11 * 2.0f)) / 2.449489742783178d;
            int i20 = 0;
            double IEEEremainder = Math.IEEEremainder(Math.atan2(d4, d3) - Math.atan2(d2, d), 6.283185307179586d);
            double min3 = ((Math.min(1.0d, Math.abs(IEEEremainder) / 1.0471975511965976d) * (-0.30000001192092896d)) + 1.0d) * (Math.hypot(d3, d4) / Math.hypot(d, d2));
            double cos = Math.cos(IEEEremainder);
            double sin = Math.sin(IEEEremainder) / 1.7320508075688772d;
            double d5 = ((cos - (cos * 0.3333333333333333d)) * min3) + 0.3333333333333333d;
            double d6 = 0.3333333333333333d - ((cos * min3) * 0.3333333333333333d);
            float[] fArr7 = new float[20];
            int i21 = 0;
            while (true) {
                i = 3;
                if (i21 >= 3) {
                    break;
                }
                int i22 = i20;
                while (i22 < i) {
                    double d7 = i21 == i22 ? d5 : d6;
                    if (i22 == (i21 + 1) % 3) {
                        d7 -= min3 * sin;
                    } else if (i22 == (i21 + 2) % 3) {
                        d7 = (min3 * sin) + d7;
                    }
                    int i23 = i20;
                    double d8 = sin;
                    fArr7[(i21 * 5) + i22] = (float) d7;
                    i22++;
                    i20 = i23;
                    sin = d8;
                    i = 3;
                }
                i21++;
            }
            int i24 = i20;
            int i25 = i24;
            while (i25 < i) {
                float f14 = (fArr5[2] * fArr7[i25 + 10]) + (fArr5[z3 ? 1 : 0] * fArr7[i25 + 5]) + (fArr5[i24] * fArr7[i25]);
                for (int i26 = i24; i26 < 3; i26++) {
                    int i27 = (i26 * 5) + i25;
                    fArr7[i27] = (fArr5[i25] - f14) + fArr7[i27];
                }
                i25++;
                i = 3;
            }
            fArr7[18] = 1.0f;
            o5dVar.d.setColorFilter(new ColorMatrixColorFilter(fArr7));
            o5dVar.invalidateSelf();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        View view = getParent() instanceof View ? (View) getParent() : null;
        if (view != null) {
            view.setTranslationZ(bm.M(16.0f));
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                viewGroup.setClipChildren(false);
                viewGroup.setClipToPadding(false);
            }
        }
        if (this.b0 != null) {
            xw7.f(this.a0).b(this, xw7.h4);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        View view = getParent() instanceof View ? (View) getParent() : null;
        if (view != null) {
            view.setTranslationZ(0.0f);
        }
        super.onDetachedFromWindow();
        if (this.b0 != null) {
            xw7.f(this.a0).n(this, xw7.h4);
        }
    }

    public void setAdditionalTilt(float f) {
        this.r = f;
        this.E.setAdditionalTilt(f);
    }

    public void setCardHolder(CharSequence charSequence) {
        this.H.setText(charSequence);
    }

    public void setCardIcon(int i) {
        this.T = i;
        this.E.setCardIcon(i);
    }

    public void setCardNumber(String str) {
        if (str == null || str.equals(this.S)) {
            return;
        }
        this.S = str;
        this.E.setHasCardNumber(true);
        this.I.invalidate();
    }

    public void setCardOnClickListener(View.OnClickListener onClickListener) {
        this.G = onClickListener;
        this.E.setOnClickListener(onClickListener);
    }

    public void setDiamondOnCard(boolean z) {
        this.a = z;
        this.O.invalidate();
    }

    public void setOnFrontContentPresented(Runnable runnable) {
        if (runnable != null) {
            runnable.run();
        }
    }

    public void setStickerImpact(float f) {
        this.E.setScaleX(f);
        this.E.setScaleY(f);
    }

    public void setStickerStyle(float[] fArr) {
        this.c0 = fArr;
        n();
        this.O.invalidate();
        this.I.invalidate();
        this.E.setStickerStyle(fArr);
        this.P.setTextColor(fp2.f(fArr[8], m6d.q(-7868417, 0, fArr), m6d.q(-7868417, 3, fArr)));
        this.H.invalidate();
        this.Q.invalidate();
    }

    public void setUseGyroscope(float f) {
        this.s = f;
        this.E.setUseGyroscope(f);
    }

    public f5d(Context context) {
        this(context, R.drawable.wallet_card_qr, 46);
    }
}
