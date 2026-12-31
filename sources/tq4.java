// default package

import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
import java.util.Locale;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class tq4 extends URLSpan {
    public static final /* synthetic */ int e = 0;
    public final String a;
    public final sec b;
    public final qte c;
    public final boolean d;

    public tq4(tq4 tq4Var, boolean z) {
        super(tq4Var.a);
        this.a = tq4Var.a;
        this.b = tq4Var.b;
        this.c = tq4Var.c;
        this.d = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    public static CharSequence a(CharSequence charSequence, boolean z) {
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            tq4[] tq4VarArr = (tq4[]) spanned.getSpans(0, spanned.length(), tq4.class);
            int length = tq4VarArr.length;
            ?? r4 = 0;
            int i = 0;
            while (i < length) {
                tq4 tq4Var = tq4VarArr[i];
                sec secVar = tq4Var.b;
                if (secVar.flags != 0 && (tq4Var.d != z || (z && secVar.relative))) {
                    if (r4 == 0) {
                        charSequence = new SpannableStringBuilder(spanned);
                        r4 = charSequence;
                    }
                    int spanStart = r4.getSpanStart(tq4Var);
                    int spanEnd = r4.getSpanEnd(tq4Var);
                    if (spanStart >= 0 && spanEnd >= spanStart) {
                        String A = z ? rf6.A(tq4Var.b, System.currentTimeMillis(), Locale.getDefault(), false) : tq4Var.a;
                        r4.removeSpan(tq4Var);
                        r4.replace(spanStart, spanEnd, A);
                        r4.setSpan(new tq4(tq4Var, z), spanStart, A.length() + spanStart, 33);
                    }
                }
                i++;
                r4 = r4;
            }
        }
        return charSequence;
    }

    public static CharSequence b(SpannableStringBuilder spannableStringBuilder) {
        return a(spannableStringBuilder, false);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        int i = textPaint.linkColor;
        int color = textPaint.getColor();
        super.updateDrawState(textPaint);
        qte qteVar = this.c;
        if (qteVar != null) {
            qteVar.a(textPaint);
        }
        textPaint.setUnderlineText(i == color);
    }

    public tq4(String str, qte qteVar, sec secVar) {
        super(str);
        this.a = str;
        this.b = secVar;
        this.c = qteVar;
        this.d = false;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
    }
}
