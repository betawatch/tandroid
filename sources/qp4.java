// default package

import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class qp4 extends URLSpan {
    public static final /* synthetic */ int e = 0;
    public final String a;
    public final TLRPC.TL_messageEntityFormattedDate b;
    public final pqb c;
    public final boolean d;

    public qp4(qp4 qp4Var, boolean z) {
        super(qp4Var.a);
        this.a = qp4Var.a;
        this.b = qp4Var.b;
        this.c = qp4Var.c;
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
            qp4[] qp4VarArr = (qp4[]) spanned.getSpans(0, spanned.length(), qp4.class);
            int length = qp4VarArr.length;
            ?? r4 = 0;
            int i = 0;
            while (i < length) {
                qp4 qp4Var = qp4VarArr[i];
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = qp4Var.b;
                if (tL_messageEntityFormattedDate.flags != 0 && (qp4Var.d != z || (z && tL_messageEntityFormattedDate.relative))) {
                    if (r4 == 0) {
                        charSequence = new SpannableStringBuilder(spanned);
                        r4 = charSequence;
                    }
                    int spanStart = r4.getSpanStart(qp4Var);
                    int spanEnd = r4.getSpanEnd(qp4Var);
                    if (spanStart >= 0 && spanEnd >= spanStart) {
                        String A = z ? xd6.A(qp4Var.b, System.currentTimeMillis(), Locale.getDefault(), false) : qp4Var.a;
                        r4.removeSpan(qp4Var);
                        r4.replace(spanStart, spanEnd, A);
                        r4.setSpan(new qp4(qp4Var, z), spanStart, A.length() + spanStart, 33);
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
        pqb pqbVar = this.c;
        if (pqbVar != null) {
            pqbVar.a(textPaint);
        }
        textPaint.setUnderlineText(i == color);
    }

    public qp4(String str, pqb pqbVar, TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate) {
        super(str);
        this.a = str;
        this.b = tL_messageEntityFormattedDate;
        this.c = pqbVar;
        this.d = false;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
    }
}
