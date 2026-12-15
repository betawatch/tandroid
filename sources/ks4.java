// default package

import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ks4 extends URLSpan {
    public static final /* synthetic */ int e = 0;
    public final String a;
    public final TLRPC.TL_messageEntityFormattedDate b;
    public final vwb c;
    public final boolean d;

    public ks4(ks4 ks4Var, boolean z) {
        super(ks4Var.a);
        this.a = ks4Var.a;
        this.b = ks4Var.b;
        this.c = ks4Var.c;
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
            ks4[] ks4VarArr = (ks4[]) spanned.getSpans(0, spanned.length(), ks4.class);
            int length = ks4VarArr.length;
            ?? r4 = 0;
            int i = 0;
            while (i < length) {
                ks4 ks4Var = ks4VarArr[i];
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = ks4Var.b;
                if (tL_messageEntityFormattedDate.flags != 0 && (ks4Var.d != z || (z && tL_messageEntityFormattedDate.relative))) {
                    if (r4 == 0) {
                        charSequence = new SpannableStringBuilder(spanned);
                        r4 = charSequence;
                    }
                    int spanStart = r4.getSpanStart(ks4Var);
                    int spanEnd = r4.getSpanEnd(ks4Var);
                    if (spanStart >= 0 && spanEnd >= spanStart) {
                        String A = z ? hi6.A(ks4Var.b, System.currentTimeMillis(), Locale.getDefault(), false) : ks4Var.a;
                        r4.removeSpan(ks4Var);
                        r4.replace(spanStart, spanEnd, A);
                        r4.setSpan(new ks4(ks4Var, z), spanStart, A.length() + spanStart, 33);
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
        vwb vwbVar = this.c;
        if (vwbVar != null) {
            vwbVar.a(textPaint);
        }
        textPaint.setUnderlineText(i == color);
    }

    public ks4(String str, vwb vwbVar, TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate) {
        super(str);
        this.a = str;
        this.b = tL_messageEntityFormattedDate;
        this.c = vwbVar;
        this.d = false;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
    }
}
