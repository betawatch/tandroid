// default package

import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class pr4 extends URLSpan {
    public static final /* synthetic */ int e = 0;
    public final String a;
    public final TLRPC.TL_messageEntityFormattedDate b;
    public final cub c;
    public final boolean d;

    public pr4(pr4 pr4Var, boolean z) {
        super(pr4Var.a);
        this.a = pr4Var.a;
        this.b = pr4Var.b;
        this.c = pr4Var.c;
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
            pr4[] pr4VarArr = (pr4[]) spanned.getSpans(0, spanned.length(), pr4.class);
            int length = pr4VarArr.length;
            ?? r4 = 0;
            int i = 0;
            while (i < length) {
                pr4 pr4Var = pr4VarArr[i];
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = pr4Var.b;
                if (tL_messageEntityFormattedDate.flags != 0 && (pr4Var.d != z || (z && tL_messageEntityFormattedDate.relative))) {
                    if (r4 == 0) {
                        charSequence = new SpannableStringBuilder(spanned);
                        r4 = charSequence;
                    }
                    int spanStart = r4.getSpanStart(pr4Var);
                    int spanEnd = r4.getSpanEnd(pr4Var);
                    if (spanStart >= 0 && spanEnd >= spanStart) {
                        String A = z ? ag6.A(pr4Var.b, System.currentTimeMillis(), Locale.getDefault(), false) : pr4Var.a;
                        r4.removeSpan(pr4Var);
                        r4.replace(spanStart, spanEnd, A);
                        r4.setSpan(new pr4(pr4Var, z), spanStart, A.length() + spanStart, 33);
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
        cub cubVar = this.c;
        if (cubVar != null) {
            cubVar.a(textPaint);
        }
        textPaint.setUnderlineText(i == color);
    }

    public pr4(String str, cub cubVar, TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate) {
        super(str);
        this.a = str;
        this.b = tL_messageEntityFormattedDate;
        this.c = cubVar;
        this.d = false;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
    }
}
