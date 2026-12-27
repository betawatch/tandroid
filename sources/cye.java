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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public class cye extends FrameLayout implements a38 {
    public static Typeface o0;
    public static Typeface p0;
    public final vxe H;
    public final FrameLayout I;
    public View.OnClickListener J;
    public final vz0 K;
    public final u79 L;
    public final Paint M;
    public float N;
    public final go O;
    public final View P;
    public final LinearLayout Q;
    public final zxe R;
    public final zxe S;
    public final j4b T;
    public final FrameLayout.LayoutParams U;
    public String V;
    public int W;
    public boolean a;
    public final byte a0;
    public float b;
    public float b0;
    public final Matrix c;
    public float c0;
    public final Matrix d;
    public int d0;
    public final Matrix e;
    public c e0;
    public final RectF f;
    public float[] f0;
    public int g0;
    public float h;
    public int h0;
    public float i0;
    public float j0;
    public final go k0;
    public final go l0;
    public lye m0;
    public boolean n;
    public boolean n0;
    public float r;
    public float s;
    public final Matrix w;
    public final Matrix x;
    public final Matrix y;

    /* JADX WARN: Multi-variable type inference failed */
    public cye(Context context, int i, int i2) {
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
        this.M = new Paint(e38.W2);
        final byte b = 0;
        Runnable runnable = new Runnable(this) { // from class: wxe
            public final /* synthetic */ cye b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                cye cyeVar = this.b;
                switch (b2) {
                    case 0:
                        cyeVar.L.invalidate();
                        break;
                    case 1:
                        cyeVar.R.invalidate();
                        cyeVar.S.invalidate();
                        break;
                    default:
                        cyeVar.K.invalidate();
                        break;
                }
            }
        };
        d93 d93Var = d93.h;
        this.O = new go(runnable, 240L, d93Var, 0);
        this.d0 = mfe.w0;
        final byte b2 = 1;
        this.k0 = new go(new Runnable(this) { // from class: wxe
            public final /* synthetic */ cye b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                cye cyeVar = this.b;
                switch (b22) {
                    case 0:
                        cyeVar.L.invalidate();
                        break;
                    case 1:
                        cyeVar.R.invalidate();
                        cyeVar.S.invalidate();
                        break;
                    default:
                        cyeVar.K.invalidate();
                        break;
                }
            }
        }, 240L, d93Var, 0);
        final byte b3 = 2;
        this.l0 = new go(new Runnable(this) { // from class: wxe
            public final /* synthetic */ cye b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b3;
                cye cyeVar = this.b;
                switch (b22) {
                    case 0:
                        cyeVar.L.invalidate();
                        break;
                    case 1:
                        cyeVar.R.invalidate();
                        cyeVar.S.invalidate();
                        break;
                    default:
                        cyeVar.K.invalidate();
                        break;
                }
            }
        }, 240L, d93Var, 0);
        this.W = i;
        this.a0 = i2;
        setClipChildren(false);
        setClipToPadding(false);
        setPadding(an.M(12.0f), an.M(12.0f), an.M(12.0f), an.M(12.0f));
        vxe vxeVar = new vxe(getContext(), this.W, i2);
        this.H = vxeVar;
        this.I = vxeVar.getFrontFace();
        float[] fArr = this.f0;
        if (fArr != null) {
            setStickerStyle(fArr);
        }
        setAdditionalTilt(this.r);
        setUseGyroscope(this.s);
        this.H.setOnClickListener(this.J);
        addView(this.H, 0, tzg.c(-2.0f, -1));
        vz0 vz0Var = new vz0((byte) 10, context, this);
        this.K = vz0Var;
        Typeface typeface = p0;
        if (typeface == null) {
            if (Build.VERSION.SDK_INT >= 26) {
                zl.e();
                typeface = new Typeface.Builder(context.getAssets(), "fonts/rmono_var.ttf").setFontVariationSettings("'wght' 500").setWeight(500).build();
                p0 = typeface;
            } else {
                typeface = an.r1("fonts/rmono.ttf");
                p0 = typeface;
            }
        }
        vz0Var.setTypeface(typeface);
        vz0Var.setTextColor(-1);
        vz0Var.setTextSize(1, 13.0f);
        vz0Var.setEllipsize(TextUtils.TruncateAt.END);
        vz0Var.setMaxLines(1);
        vz0Var.setSingleLine();
        this.I.addView(vz0Var, tzg.d(-1, -2.0f, 83, 24.0f, 0.0f, 64.0f, 17.2f));
        u79 u79Var = new u79((byte) 17, context, this);
        this.L = u79Var;
        this.I.addView(u79Var, tzg.c(-1.0f, -1));
        View view = new View(context);
        this.P = view;
        this.I.addView(view, tzg.d(1, 1.0f, 19, 24.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.Q = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        FrameLayout.LayoutParams d = tzg.d(-1, -2.0f, 51, 24.0f, 71.0f, 24.0f, 0.0f);
        this.U = d;
        this.I.addView(linearLayout, d);
        zxe zxeVar = new zxe(this, context, b);
        this.R = zxeVar;
        zxeVar.getDrawable().N = an.M(4096.0f);
        zxeVar.c.m(0.35f, 320L, 3.5f, d93Var);
        zxeVar.setScaleProperty(0.6f);
        zxeVar.setTypeface(an.r1("fonts/gram.ttf"));
        zxeVar.setTextSize(an.M(23.0f));
        zxeVar.setTextColor(-1);
        zxeVar.setIgnoreRTL(true);
        linearLayout.addView(zxeVar, tzg.o(-1, 28));
        zxe zxeVar2 = new zxe(this, context, b2);
        this.S = zxeVar2;
        zxeVar2.c.m(0.35f, 320L, 3.5f, d93Var);
        zxeVar2.setScaleProperty(0.6f);
        zxeVar2.setTypeface(an.r1("fonts/gram.ttf"));
        zxeVar2.setTextSize(an.M(14.0f));
        zxeVar2.setTextColor(-7868417);
        zxeVar2.setLayoutDirection(0);
        zxeVar2.setTextDirection(3);
        zxeVar2.setGravity(19);
        zxeVar2.setIgnoreRTL(true);
        linearLayout.addView(zxeVar2, tzg.k(0.0f, 2.0f, 0.0f, 0.0f, -1, 16));
        j4b j4bVar = new j4b(this, context);
        this.T = j4bVar;
        j4bVar.setVisibility(8);
        this.I.addView(j4bVar, tzg.d(-2, 18.0f, 51, 20.0f, 16.0f, 0.0f, 0.0f));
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
        float c = this.R.getDrawable().c();
        float max = Math.max(0.0f, (((((336.0f - this.a0) - 48.0f) * this.I.getWidth()) / 336.0f) - this.U.leftMargin) - an.M(8.0f));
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
        Typeface typeface = o0;
        if (typeface == null) {
            if (Build.VERSION.SDK_INT >= 26) {
                zl.e();
                typeface = new Typeface.Builder(context.getAssets(), "fonts/rmono_var.ttf").setFontVariationSettings("'wght' 400").setWeight(400).build();
                o0 = typeface;
            } else {
                typeface = an.r1("fonts/rmono.ttf");
                o0 = typeface;
            }
        }
        Paint paint = this.M;
        paint.setTypeface(typeface);
        paint.setTextSize(47.345238f * f2);
        paint.setTextAlign(Paint.Align.CENTER);
        float[] fArr = this.f0;
        byte b = 0;
        paint.setColor(gr2.f((fArr == null || fArr.length < 18) ? 0.0f : fArr[8], jze.b(0, fArr), jze.b(1, fArr)));
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        final float f3 = (-(fontMetrics.ascent + fontMetrics.descent)) * 0.5f;
        final float f4 = f2 * 27.333332f;
        final String[] split = f(this.V).split("\\n");
        canvas.save();
        canvas.translate(f2 * 1527.738f, 0.5002976f * height);
        canvas.rotate(90.0f);
        c(f, new xxe(this, b), new Runnable() { // from class: yxe
            @Override // java.lang.Runnable
            public final void run() {
                cye cyeVar = cye.this;
                cyeVar.getClass();
                String[] strArr = split;
                String str = strArr[0];
                float f5 = f4;
                float f6 = f3;
                Paint paint2 = cyeVar.M;
                Canvas canvas2 = canvas;
                canvas2.drawText(str, 0.0f, (-f5) + f6, paint2);
                if (strArr.length > 1) {
                    canvas2.drawText(strArr[1], 0.0f, f5 + f6, paint2);
                }
            }
        });
        canvas.restore();
    }

    public final void c(float f, bye byeVar, Runnable runnable) {
        byeVar.a(f > 0.0f ? an.M(5.0f) : 0.0f, an.M(1.0f), Color.argb((int) (89.0f * f), 0, 0, 0));
        runnable.run();
        if (f <= 0.0f) {
            return;
        }
        byeVar.a(an.O(1.5f), 0.0f, Color.argb((int) (f * 140.0f), 0, 0, 0));
        this.n0 = true;
        runnable.run();
        this.n0 = false;
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.i4) {
            Object obj = objArr[0];
            c cVar = this.e0;
            if (obj == cVar) {
                m(cVar);
            }
        }
    }

    public final boolean g(View view, Matrix matrix) {
        if (!isAttachedToWindow() || !view.isAttachedToWindow() || getRootView() != view.getRootView()) {
            return false;
        }
        FrameLayout frameLayout = this.I;
        View view2 = (View) ((View) frameLayout.getParent()).getParent();
        vxe vxeVar = this.H;
        Matrix matrix2 = (Matrix) vxeVar.e.d;
        Matrix matrix3 = this.w;
        matrix3.set(matrix2);
        uxe uxeVar = vxeVar.f;
        matrix3.preTranslate(uxeVar.getLeft(), uxeVar.getTop());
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
        return this.P;
    }

    public LinearLayout getBalanceLayout() {
        return this.Q;
    }

    public ip getBalanceView() {
        return this.R;
    }

    public TextView getCardHolderView() {
        return this.K;
    }

    public float getCardRotationX() {
        return this.H.getCardRotationX();
    }

    public float getCardRotationY() {
        return this.H.getCardRotationY();
    }

    public FrameLayout getFrontFace() {
        return this.I;
    }

    public int getStickerLayerIndex() {
        int indexOfChild = this.I.indexOfChild(this.K);
        int indexOfChild2 = this.I.indexOfChild(this.Q);
        return indexOfChild < 0 ? indexOfChild2 < 0 ? this.I.getChildCount() : indexOfChild2 : indexOfChild2 < 0 ? indexOfChild : Math.min(indexOfChild, indexOfChild2);
    }

    public ArrayList<RectF> getStickerObstacles() {
        ArrayList<RectF> arrayList = new ArrayList<>();
        FrameLayout frameLayout = this.I;
        float width = frameLayout.getWidth() / 336.0f;
        float a = a();
        float c = this.R.getDrawable().c() * a;
        float c2 = this.S.getDrawable().c();
        FrameLayout.LayoutParams layoutParams = this.U;
        float f = layoutParams.leftMargin;
        float f2 = layoutParams.topMargin;
        float bottom = ((r4.getBottom() + r4.getTop()) / 2.0f) + f2;
        float height = (r4.getHeight() * a) / 2.0f;
        arrayList.add(new RectF(f, bottom - height, c + f, bottom + height));
        vz0 vz0Var = this.K;
        arrayList.add(new RectF(vz0Var.getLeft(), vz0Var.getTop(), vz0Var.getLeft() + Math.min(vz0Var.getWidth(), vz0Var.getPaint().measureText(vz0Var.getText().toString())), vz0Var.getBottom()));
        arrayList.add(new RectF(frameLayout.getWidth() - (34.0f * width), 18.0f * width, frameLayout.getWidth() - (12.0f * width), width * 187.0f));
        Path path = new Path();
        h(frameLayout.getWidth(), frameLayout.getHeight(), path);
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        arrayList.add(rectF);
        arrayList.add(new RectF(f, r6.getTop() + f2, c2 + f, f2 + r6.getBottom()));
        arrayList.add(this.a ? new RectF(this.f) : new RectF());
        arrayList.add(this.T.getVisibility() == 0 ? new RectF(r13.getLeft(), r13.getTop(), r13.getRight(), r13.getBottom()) : new RectF());
        return arrayList;
    }

    public float[] getStickerStyle() {
        return this.f0;
    }

    public ip getUsdBalanceView() {
        return this.S;
    }

    public final void h(float f, float f2, Path path) {
        path.rewind();
        float f3 = 336 - this.a0;
        path.addRoundRect(((f3 - 48.0f) * f) / 336.0f, 0.36097562f * f2, (f3 * f) / 336.0f, 0.5365854f * f2, (f * 8.0f) / 336.0f, 0.03902439f * f2, Path.Direction.CW);
    }

    public final void i(float f, float f2) {
        if (this.b0 == f && this.c0 == f2) {
            return;
        }
        this.b0 = f;
        if (f == 0.0f) {
            this.n = false;
        }
        this.c0 = f2;
        this.R.invalidate();
        this.S.invalidate();
    }

    public final void j(int i, long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        SpannableString spannableString = new SpannableString("GRAM");
        spannableString.setSpan(new aye(this), 0, spannableString.length(), 33);
        spannableStringBuilder.append((CharSequence) spannableString).append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) e(j));
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) qo6.M0(2131749175, null));
        spannableStringBuilder.setSpan(new sm(this, (byte) 4), length, spannableStringBuilder.length(), 33);
        this.R.setText(spannableStringBuilder);
        long round = Math.round((j / 1.0E9d) * kq7.w1(i).r4.k.i * 100.0d);
        zxe zxeVar = this.S;
        vk0.h();
        zxeVar.setText(vk0.f("USD", 2, round, round % 100 == 0));
    }

    public final void k(long j, long j2) {
        j4b j4bVar = this.T;
        if (j <= 0) {
            j4bVar.setVisibility(8);
            return;
        }
        String a0 = qo6.a0(null, null, 2131742380, u1f.d(j));
        String a02 = j2 > 0 ? qo6.a0(null, null, 2131742620, u1f.e(j2, true)) : null;
        j4bVar.getClass();
        j4bVar.e = new eod(a0, 11.5f, an.o());
        j4bVar.f = a02 != null ? new eod(a02, 11.5f, null) : null;
        if (a02 != null) {
            a0 = ((Object) a0) + " " + ((Object) a02);
        }
        j4bVar.setContentDescription(a0);
        j4bVar.requestLayout();
        j4bVar.invalidate();
        j4bVar.setVisibility(0);
    }

    public final void m(c cVar) {
        if (cVar != null) {
            int i = cVar.a;
            setCardHolder(zfe.r(mfe.h(i).f()).toUpperCase());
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
        if (this.m0 != null) {
            float[] fArr = this.f0;
            char c = '\t';
            int i2 = 2;
            boolean z = true;
            float f2 = 0.0f;
            if (fArr == null) {
                fArr = new float[]{0.0f, 1.0f, 1.0f, 0.0f, 1.0f, 1.0f, 0.5f, 0.5f, 1.0f, 1.0f};
            }
            float[] fArr2 = jze.c;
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
                    System.arraycopy(jze.b, 0, fArr3, i3 * 12, 12);
                    fArr3[i3 + 28] = 1.0f;
                    System.arraycopy(fArr2, 0, fArr3, (i3 * 3) + 30, 3);
                } else {
                    fArr3[i3 + 28] = 0.6f;
                    int i6 = (int) fArr[i5];
                    int i7 = i3 * 3;
                    int i8 = i7 + 30;
                    float f3 = ((i6 >> 16) & e38.d4) / 255.0f;
                    f = f2;
                    float f4 = ((i6 >> 8) & e38.d4) / 255.0f;
                    float f5 = (i6 & e38.d4) / 255.0f;
                    float min = Math.min(f3, Math.min(f4, f5));
                    float max = Math.max(f3, Math.max(f4, f5)) - min;
                    float f6 = (fArr2[i2] * 0.0722f) + (fArr2[z2 ? 1 : 0] * 0.7152f) + (fArr2[0] * 0.2126f);
                    float min2 = Math.min(1.0f, max / 0.15f);
                    fArr3[i8] = kl4.z(max > f ? (f3 - min) / max : f, f6, min2, f6);
                    fArr3[i7 + 31] = kl4.z(max > f ? (f4 - min) / max : f, f6, min2, f6);
                    fArr3[i7 + 32] = kl4.z(max > f ? (f5 - min) / max : f, f6, min2, f6);
                    int i9 = (int) fArr[i5];
                    int i10 = (int) fArr[i4 + 11];
                    int o = jze.o(-16216082, i9, i10);
                    int o2 = jze.o(-15291399, i9, i10);
                    for (int i11 = 0; i11 < 3; i11++) {
                        int i12 = 16 - (i11 << 3);
                        float i13 = jze.i(o, i12) * 0.73f;
                        float i14 = jze.i(o2, i12) * 0.73f;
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
                int f8 = (fArr.length < 18 || fArr[i18 + 10] < f7) ? gr2.f(0.2f, -16611884, -16748084) : gr2.f(0.2f, ((int) fArr[i18 + 12]) | (-16777216), ((int) fArr[i18 + 11]) | (-16777216));
                int i19 = i16 * 3;
                fArr3[i19 + 36] = ((f8 >> 16) & e38.d4) / 255.0f;
                fArr3[i19 + 37] = ((f8 >> 8) & e38.d4) / 255.0f;
                fArr3[i19 + 38] = (f8 & e38.d4) / 255.0f;
                i16++;
            }
            System.arraycopy(fArr, 6, fArr3, 24, 4);
            float[] fArr4 = this.f0;
            float max2 = (fArr4 == null || fArr4.length <= 8) ? 1.0f : Math.max(f7, Math.min(1.0f, fArr4[8]));
            lye lyeVar = this.m0;
            float V1 = an.V1(fArr3[30], fArr3[33], max2);
            float V12 = an.V1(fArr3[31], fArr3[34], max2);
            float V13 = an.V1(fArr3[32], fArr3[35], max2);
            float[] fArr5 = lye.j;
            float[] a = lye.a(V1, V12, V13);
            float f9 = a[0];
            float f10 = a[z3 ? 1 : 0];
            float f11 = a[2];
            if (f9 == lyeVar.e && f10 == lyeVar.f && f11 == lyeVar.g) {
                return;
            }
            lyeVar.e = f9;
            lyeVar.f = f10;
            lyeVar.g = f11;
            float[] fArr6 = lye.k;
            if (fArr6 == null) {
                fArr6 = lye.a(0.0f, 0.47809f, 1.0f);
                lye.k = fArr6;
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
            lyeVar.d.setColorFilter(new ColorMatrixColorFilter(fArr7));
            lyeVar.invalidateSelf();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        View view = getParent() instanceof View ? (View) getParent() : null;
        if (view != null) {
            view.setTranslationZ(an.M(16.0f));
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                viewGroup.setClipChildren(false);
                viewGroup.setClipToPadding(false);
            }
        }
        if (this.e0 != null) {
            e38.f(this.d0).b(this, e38.i4);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        View view = getParent() instanceof View ? (View) getParent() : null;
        if (view != null) {
            view.setTranslationZ(0.0f);
        }
        super.onDetachedFromWindow();
        if (this.e0 != null) {
            e38.f(this.d0).n(this, e38.i4);
        }
    }

    public void setAdditionalTilt(float f) {
        this.r = f;
        this.H.setAdditionalTilt(f);
    }

    public void setCardHolder(CharSequence charSequence) {
        this.K.setText(charSequence);
    }

    public void setCardIcon(int i) {
        this.W = i;
        this.H.setCardIcon(i);
    }

    public void setCardNumber(String str) {
        if (str == null || str.equals(this.V)) {
            return;
        }
        this.V = str;
        this.H.setHasCardNumber(true);
        this.L.invalidate();
    }

    public void setCardOnClickListener(View.OnClickListener onClickListener) {
        this.J = onClickListener;
        this.H.setOnClickListener(onClickListener);
    }

    public void setDiamondOnCard(boolean z) {
        this.a = z;
        this.R.invalidate();
    }

    public void setOnFrontContentPresented(Runnable runnable) {
        if (runnable != null) {
            runnable.run();
        }
    }

    public void setStickerImpact(float f) {
        this.H.setScaleX(f);
        this.H.setScaleY(f);
    }

    public void setStickerStyle(float[] fArr) {
        this.f0 = fArr;
        n();
        this.R.invalidate();
        this.L.invalidate();
        this.H.setStickerStyle(fArr);
        this.S.setTextColor(gr2.f(fArr[8], jze.q(-7868417, 0, fArr), jze.q(-7868417, 3, fArr)));
        this.K.invalidate();
        this.T.invalidate();
    }

    public void setUseGyroscope(float f) {
        this.s = f;
        this.H.setUseGyroscope(f);
    }

    public cye(Context context) {
        this(context, R.drawable.wallet_card_qr, 46);
    }
}
