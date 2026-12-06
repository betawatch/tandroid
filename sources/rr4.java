// default package

import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class rr4 extends URLSpan {
    public static final /* synthetic */ int e = 0;
    public final String a;
    public final TLRPC.TL_messageEntityFormattedDate b;
    public final jub c;
    public final boolean d;

    public rr4(rr4 rr4Var, boolean z) {
        super(rr4Var.a);
        this.a = rr4Var.a;
        this.b = rr4Var.b;
        this.c = rr4Var.c;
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
            rr4[] rr4VarArr = (rr4[]) spanned.getSpans(0, spanned.length(), rr4.class);
            int length = rr4VarArr.length;
            ?? r4 = 0;
            int i = 0;
            while (i < length) {
                rr4 rr4Var = rr4VarArr[i];
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = rr4Var.b;
                if (tL_messageEntityFormattedDate.flags != 0 && (rr4Var.d != z || (z && tL_messageEntityFormattedDate.relative))) {
                    if (r4 == 0) {
                        charSequence = new SpannableStringBuilder(spanned);
                        r4 = charSequence;
                    }
                    int spanStart = r4.getSpanStart(rr4Var);
                    int spanEnd = r4.getSpanEnd(rr4Var);
                    if (spanStart >= 0 && spanEnd >= spanStart) {
                        String A = z ? fg6.A(rr4Var.b, System.currentTimeMillis(), Locale.getDefault(), false) : rr4Var.a;
                        r4.removeSpan(rr4Var);
                        r4.replace(spanStart, spanEnd, A);
                        r4.setSpan(new rr4(rr4Var, z), spanStart, A.length() + spanStart, 33);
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
        jub jubVar = this.c;
        if (jubVar != null) {
            jubVar.a(textPaint);
        }
        textPaint.setUnderlineText(i == color);
    }

    public rr4(String str, jub jubVar, TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate) {
        super(str);
        this.a = str;
        this.b = tL_messageEntityFormattedDate;
        this.c = jubVar;
        this.d = false;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
    }
}
