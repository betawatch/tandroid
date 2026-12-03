// default package

import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class gr4 extends URLSpan {
    public static final /* synthetic */ int e = 0;
    public final String a;
    public final TLRPC.TL_messageEntityFormattedDate b;
    public final psb c;
    public final boolean d;

    public gr4(gr4 gr4Var, boolean z) {
        super(gr4Var.a);
        this.a = gr4Var.a;
        this.b = gr4Var.b;
        this.c = gr4Var.c;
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
            gr4[] gr4VarArr = (gr4[]) spanned.getSpans(0, spanned.length(), gr4.class);
            int length = gr4VarArr.length;
            ?? r4 = 0;
            int i = 0;
            while (i < length) {
                gr4 gr4Var = gr4VarArr[i];
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = gr4Var.b;
                if (tL_messageEntityFormattedDate.flags != 0 && (gr4Var.d != z || (z && tL_messageEntityFormattedDate.relative))) {
                    if (r4 == 0) {
                        charSequence = new SpannableStringBuilder(spanned);
                        r4 = charSequence;
                    }
                    int spanStart = r4.getSpanStart(gr4Var);
                    int spanEnd = r4.getSpanEnd(gr4Var);
                    if (spanStart >= 0 && spanEnd >= spanStart) {
                        String A = z ? pf6.A(gr4Var.b, System.currentTimeMillis(), Locale.getDefault(), false) : gr4Var.a;
                        r4.removeSpan(gr4Var);
                        r4.replace(spanStart, spanEnd, A);
                        r4.setSpan(new gr4(gr4Var, z), spanStart, A.length() + spanStart, 33);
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
        psb psbVar = this.c;
        if (psbVar != null) {
            psbVar.a(textPaint);
        }
        textPaint.setUnderlineText(i == color);
    }

    public gr4(String str, psb psbVar, TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate) {
        super(str);
        this.a = str;
        this.b = tL_messageEntityFormattedDate;
        this.c = psbVar;
        this.d = false;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
    }
}
