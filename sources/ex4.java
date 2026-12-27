// default package

import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ex4 extends URLSpan {
    public static final /* synthetic */ int e = 0;
    public final String a;
    public final TLRPC.TL_messageEntityFormattedDate b;
    public final xod c;
    public final boolean d;

    public ex4(ex4 ex4Var, boolean z) {
        super(ex4Var.a);
        this.a = ex4Var.a;
        this.b = ex4Var.b;
        this.c = ex4Var.c;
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
            ex4[] ex4VarArr = (ex4[]) spanned.getSpans(0, spanned.length(), ex4.class);
            int length = ex4VarArr.length;
            ?? r4 = 0;
            int i = 0;
            while (i < length) {
                ex4 ex4Var = ex4VarArr[i];
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = ex4Var.b;
                if (tL_messageEntityFormattedDate.flags != 0 && (ex4Var.d != z || (z && tL_messageEntityFormattedDate.relative))) {
                    if (r4 == 0) {
                        charSequence = new SpannableStringBuilder(spanned);
                        r4 = charSequence;
                    }
                    int spanStart = r4.getSpanStart(ex4Var);
                    int spanEnd = r4.getSpanEnd(ex4Var);
                    if (spanStart >= 0 && spanEnd >= spanStart) {
                        String A = z ? oo6.A(ex4Var.b, System.currentTimeMillis(), Locale.getDefault(), false) : ex4Var.a;
                        r4.removeSpan(ex4Var);
                        r4.replace(spanStart, spanEnd, A);
                        r4.setSpan(new ex4(ex4Var, z), spanStart, A.length() + spanStart, 33);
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
        xod xodVar = this.c;
        if (xodVar != null) {
            xodVar.a(textPaint);
        }
        textPaint.setUnderlineText(i == color);
    }

    public ex4(String str, xod xodVar, TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate) {
        super(str);
        this.a = str;
        this.b = tL_messageEntityFormattedDate;
        this.c = xodVar;
        this.d = false;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
    }
}
