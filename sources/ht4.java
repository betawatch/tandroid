// default package

import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ht4 extends URLSpan {
    public static final /* synthetic */ int e = 0;
    public final String a;
    public final TLRPC.TL_messageEntityFormattedDate b;
    public final oke c;
    public final boolean d;

    public ht4(ht4 ht4Var, boolean z) {
        super(ht4Var.a);
        this.a = ht4Var.a;
        this.b = ht4Var.b;
        this.c = ht4Var.c;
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
            ht4[] ht4VarArr = (ht4[]) spanned.getSpans(0, spanned.length(), ht4.class);
            int length = ht4VarArr.length;
            ?? r4 = 0;
            int i = 0;
            while (i < length) {
                ht4 ht4Var = ht4VarArr[i];
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = ht4Var.b;
                if (tL_messageEntityFormattedDate.flags != 0 && (ht4Var.d != z || (z && tL_messageEntityFormattedDate.relative))) {
                    if (r4 == 0) {
                        charSequence = new SpannableStringBuilder(spanned);
                        r4 = charSequence;
                    }
                    int spanStart = r4.getSpanStart(ht4Var);
                    int spanEnd = r4.getSpanEnd(ht4Var);
                    if (spanStart >= 0 && spanEnd >= spanStart) {
                        String A = z ? fj6.A(ht4Var.b, System.currentTimeMillis(), Locale.getDefault(), false) : ht4Var.a;
                        r4.removeSpan(ht4Var);
                        r4.replace(spanStart, spanEnd, A);
                        r4.setSpan(new ht4(ht4Var, z), spanStart, A.length() + spanStart, 33);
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
        oke okeVar = this.c;
        if (okeVar != null) {
            okeVar.a(textPaint);
        }
        textPaint.setUnderlineText(i == color);
    }

    public ht4(String str, oke okeVar, TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate) {
        super(str);
        this.a = str;
        this.b = tL_messageEntityFormattedDate;
        this.c = okeVar;
        this.d = false;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
    }
}
