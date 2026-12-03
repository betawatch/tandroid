// default package

import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class fr4 extends URLSpan {
    public static final /* synthetic */ int e = 0;
    public final String a;
    public final TLRPC.TL_messageEntityFormattedDate b;
    public final osb c;
    public final boolean d;

    public fr4(fr4 fr4Var, boolean z) {
        super(fr4Var.a);
        this.a = fr4Var.a;
        this.b = fr4Var.b;
        this.c = fr4Var.c;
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
            fr4[] fr4VarArr = (fr4[]) spanned.getSpans(0, spanned.length(), fr4.class);
            int length = fr4VarArr.length;
            ?? r4 = 0;
            int i = 0;
            while (i < length) {
                fr4 fr4Var = fr4VarArr[i];
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = fr4Var.b;
                if (tL_messageEntityFormattedDate.flags != 0 && (fr4Var.d != z || (z && tL_messageEntityFormattedDate.relative))) {
                    if (r4 == 0) {
                        charSequence = new SpannableStringBuilder(spanned);
                        r4 = charSequence;
                    }
                    int spanStart = r4.getSpanStart(fr4Var);
                    int spanEnd = r4.getSpanEnd(fr4Var);
                    if (spanStart >= 0 && spanEnd >= spanStart) {
                        String A = z ? of6.A(fr4Var.b, System.currentTimeMillis(), Locale.getDefault(), false) : fr4Var.a;
                        r4.removeSpan(fr4Var);
                        r4.replace(spanStart, spanEnd, A);
                        r4.setSpan(new fr4(fr4Var, z), spanStart, A.length() + spanStart, 33);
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
        osb osbVar = this.c;
        if (osbVar != null) {
            osbVar.a(textPaint);
        }
        textPaint.setUnderlineText(i == color);
    }

    public fr4(String str, osb osbVar, TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate) {
        super(str);
        this.a = str;
        this.b = tL_messageEntityFormattedDate;
        this.c = osbVar;
        this.d = false;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
    }
}
