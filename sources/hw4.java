// default package

import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class hw4 extends URLSpan {
    public static final /* synthetic */ int e = 0;
    public final String a;
    public final TLRPC.TL_messageEntityFormattedDate b;
    public final a5c c;
    public final boolean d;

    public hw4(hw4 hw4Var, boolean z) {
        super(hw4Var.a);
        this.a = hw4Var.a;
        this.b = hw4Var.b;
        this.c = hw4Var.c;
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
            hw4[] hw4VarArr = (hw4[]) spanned.getSpans(0, spanned.length(), hw4.class);
            int length = hw4VarArr.length;
            ?? r4 = 0;
            int i = 0;
            while (i < length) {
                hw4 hw4Var = hw4VarArr[i];
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = hw4Var.b;
                if (tL_messageEntityFormattedDate.flags != 0 && (hw4Var.d != z || (z && tL_messageEntityFormattedDate.relative))) {
                    if (r4 == 0) {
                        charSequence = new SpannableStringBuilder(spanned);
                        r4 = charSequence;
                    }
                    int spanStart = r4.getSpanStart(hw4Var);
                    int spanEnd = r4.getSpanEnd(hw4Var);
                    if (spanStart >= 0 && spanEnd >= spanStart) {
                        String A = z ? on6.A(hw4Var.b, System.currentTimeMillis(), Locale.getDefault(), false) : hw4Var.a;
                        r4.removeSpan(hw4Var);
                        r4.replace(spanStart, spanEnd, A);
                        r4.setSpan(new hw4(hw4Var, z), spanStart, A.length() + spanStart, 33);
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
        a5c a5cVar = this.c;
        if (a5cVar != null) {
            a5cVar.a(textPaint);
        }
        textPaint.setUnderlineText(i == color);
    }

    public hw4(String str, a5c a5cVar, TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate) {
        super(str);
        this.a = str;
        this.b = tL_messageEntityFormattedDate;
        this.c = a5cVar;
        this.d = false;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
    }
}
