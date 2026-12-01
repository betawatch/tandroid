// default package

import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class nq4 extends URLSpan {
    public static final /* synthetic */ int e = 0;
    public final String a;
    public final TLRPC.TL_messageEntityFormattedDate b;
    public final urb c;
    public final boolean d;

    public nq4(nq4 nq4Var, boolean z) {
        super(nq4Var.a);
        this.a = nq4Var.a;
        this.b = nq4Var.b;
        this.c = nq4Var.c;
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
            nq4[] nq4VarArr = (nq4[]) spanned.getSpans(0, spanned.length(), nq4.class);
            int length = nq4VarArr.length;
            ?? r4 = 0;
            int i = 0;
            while (i < length) {
                nq4 nq4Var = nq4VarArr[i];
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = nq4Var.b;
                if (tL_messageEntityFormattedDate.flags != 0 && (nq4Var.d != z || (z && tL_messageEntityFormattedDate.relative))) {
                    if (r4 == 0) {
                        charSequence = new SpannableStringBuilder(spanned);
                        r4 = charSequence;
                    }
                    int spanStart = r4.getSpanStart(nq4Var);
                    int spanEnd = r4.getSpanEnd(nq4Var);
                    if (spanStart >= 0 && spanEnd >= spanStart) {
                        String A = z ? ve6.A(nq4Var.b, System.currentTimeMillis(), Locale.getDefault(), false) : nq4Var.a;
                        r4.removeSpan(nq4Var);
                        r4.replace(spanStart, spanEnd, A);
                        r4.setSpan(new nq4(nq4Var, z), spanStart, A.length() + spanStart, 33);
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
        urb urbVar = this.c;
        if (urbVar != null) {
            urbVar.a(textPaint);
        }
        textPaint.setUnderlineText(i == color);
    }

    public nq4(String str, urb urbVar, TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate) {
        super(str);
        this.a = str;
        this.b = tL_messageEntityFormattedDate;
        this.c = urbVar;
        this.d = false;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
    }
}
