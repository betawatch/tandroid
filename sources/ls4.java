// default package

import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ls4 extends URLSpan {
    public static final /* synthetic */ int e = 0;
    public final String a;
    public final TLRPC.TL_messageEntityFormattedDate b;
    public final zwb c;
    public final boolean d;

    public ls4(ls4 ls4Var, boolean z) {
        super(ls4Var.a);
        this.a = ls4Var.a;
        this.b = ls4Var.b;
        this.c = ls4Var.c;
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
            ls4[] ls4VarArr = (ls4[]) spanned.getSpans(0, spanned.length(), ls4.class);
            int length = ls4VarArr.length;
            ?? r4 = 0;
            int i = 0;
            while (i < length) {
                ls4 ls4Var = ls4VarArr[i];
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = ls4Var.b;
                if (tL_messageEntityFormattedDate.flags != 0 && (ls4Var.d != z || (z && tL_messageEntityFormattedDate.relative))) {
                    if (r4 == 0) {
                        charSequence = new SpannableStringBuilder(spanned);
                        r4 = charSequence;
                    }
                    int spanStart = r4.getSpanStart(ls4Var);
                    int spanEnd = r4.getSpanEnd(ls4Var);
                    if (spanStart >= 0 && spanEnd >= spanStart) {
                        String A = z ? ki6.A(ls4Var.b, System.currentTimeMillis(), Locale.getDefault(), false) : ls4Var.a;
                        r4.removeSpan(ls4Var);
                        r4.replace(spanStart, spanEnd, A);
                        r4.setSpan(new ls4(ls4Var, z), spanStart, A.length() + spanStart, 33);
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
        zwb zwbVar = this.c;
        if (zwbVar != null) {
            zwbVar.a(textPaint);
        }
        textPaint.setUnderlineText(i == color);
    }

    public ls4(String str, zwb zwbVar, TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate) {
        super(str);
        this.a = str;
        this.b = tL_messageEntityFormattedDate;
        this.c = zwbVar;
        this.d = false;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
    }
}
