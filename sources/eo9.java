// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.style.ReplacementSpan;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class eo9 extends ReplacementSpan {
    public final co9 a;
    public final TL_iv.textButton b;
    public final RectF c = new RectF();
    public float d;
    public boolean e;
    public int f;
    public View h;

    /* JADX WARN: Removed duplicated region for block: B:12:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public eo9(fp9 fp9Var, int i, TL_iv.textButton textbutton, Boolean bool) {
        boolean z;
        boolean z2;
        this.b = textbutton;
        urc urcVar = textbutton.text;
        if (urcVar instanceof dsc) {
            dsc dscVar = (dsc) urcVar;
            if (!dscVar.texts.isEmpty()) {
                boolean z3 = dscVar.texts.get(0) instanceof esc;
                z2 = c50.g(1, dscVar.texts) instanceof esc;
                z = z3;
                src srcVar = textbutton.style;
                boolean z4 = srcVar == null && srcVar.link;
                SpannableStringBuilder l = fp9Var.l(textbutton.text, !z4 ? fp9.Q(512, 0) : fp9.Q(16, 13));
                TL_keyboard.InlineButtonType inlineButtonType = textbutton.type;
                co9 co9Var = new co9(fp9Var, i, l, null, inlineButtonType, textbutton.style, inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeDisabled, z, z2, z4, true, bool, new jj9(this, (byte) 6));
                this.a = co9Var;
                co9Var.e = co9Var.h();
            }
        }
        z = false;
        z2 = false;
        src srcVar2 = textbutton.style;
        if (srcVar2 == null) {
        }
        SpannableStringBuilder l2 = fp9Var.l(textbutton.text, !z4 ? fp9.Q(512, 0) : fp9.Q(16, 13));
        TL_keyboard.InlineButtonType inlineButtonType2 = textbutton.type;
        co9 co9Var2 = new co9(fp9Var, i, l2, null, inlineButtonType2, textbutton.style, inlineButtonType2 instanceof TL_keyboard.TL_inlineButtonTypeDisabled, z, z2, z4, true, bool, new jj9(this, (byte) 6));
        this.a = co9Var2;
        co9Var2.e = co9Var2.h();
    }

    public final void a(View view) {
        this.h = view;
        this.a.a.k(view);
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        float f2;
        co9 co9Var = this.a;
        int i6 = co9Var.a.s;
        int i7 = (i6 <= 0 || this.f <= 0) ? 0 : 1;
        if (i7 == 0 && i6 > 0 && (charSequence instanceof Spanned)) {
            cp9[] cp9VarArr = (cp9[]) ((Spanned) charSequence).getSpans(i, i2, cp9.class);
            int length = cp9VarArr.length;
            int i8 = 0;
            while (true) {
                if (i8 >= length) {
                    break;
                }
                if ((cp9VarArr[i8].b & 15) == 14) {
                    i7 = 1;
                    break;
                }
                i8++;
            }
        }
        if (i7 != 0) {
            f2 = (i3 + i5) / 2.0f;
        } else {
            Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
            f2 = ((fontMetricsInt.ascent + fontMetricsInt.descent) / 2.0f) + i4;
        }
        canvas.save();
        int round = Math.round(f + (co9Var.s ? 0 : pm.M(1.0f)));
        int ceil = (int) Math.ceil((f2 - (co9Var.c() / 2.0f)) + (i7 ^ 1));
        float f3 = round;
        float f4 = ceil;
        this.c.set(f3, f4, round + co9Var.e, co9Var.c() + ceil);
        canvas.translate(f3, f4);
        co9Var.a(canvas);
        canvas.restore();
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        boolean z = this.e && fontMetricsInt != null;
        if (z) {
            i3 = fontMetricsInt.top;
            i4 = fontMetricsInt.ascent;
            i5 = fontMetricsInt.descent;
            i6 = fontMetricsInt.bottom;
            i7 = fontMetricsInt.leading;
        } else {
            i3 = 0;
            i4 = 0;
            i5 = 0;
            i6 = 0;
            i7 = 0;
        }
        int M = pm.M(8.0f);
        int M2 = pm.M(10.0f);
        co9 co9Var = this.a;
        if (fontMetricsInt != null && co9Var.s) {
            float f = this.d;
            int i8 = (int) (((-M2) - M) * f);
            fontMetricsInt.top = i8;
            int i9 = (int) ((M2 - M) * f);
            fontMetricsInt.bottom = i9;
            fontMetricsInt.ascent = i8;
            fontMetricsInt.descent = i9;
            fontMetricsInt.leading = 0;
        }
        if (z) {
            fontMetricsInt.top = i3;
            fontMetricsInt.ascent = i4;
            fontMetricsInt.descent = i5;
            fontMetricsInt.bottom = i6;
            fontMetricsInt.leading = i7;
            int i10 = this.f;
            int i11 = i5 - i4;
            if (i10 > i11) {
                int i12 = i10 - i11;
                int i13 = (i12 + 1) / 2;
                int i14 = i4 - i13;
                fontMetricsInt.ascent = i14;
                fontMetricsInt.descent = i5 + (i12 - i13);
                fontMetricsInt.top = Math.min(i3, i14);
                fontMetricsInt.bottom = Math.max(fontMetricsInt.bottom, fontMetricsInt.descent);
            }
        }
        return co9Var.e + (co9Var.s ? 0 : pm.M(1.0f) << 1);
    }
}
