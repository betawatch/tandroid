// default package

import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class lx4 extends URLSpan {
    public static final /* synthetic */ int e = 0;
    public final String a;
    public final TLRPC.TL_messageEntityFormattedDate b;
    public final c7c c;
    public final boolean d;

    public lx4(lx4 lx4Var, boolean z) {
        super(lx4Var.a);
        this.a = lx4Var.a;
        this.b = lx4Var.b;
        this.c = lx4Var.c;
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
            lx4[] lx4VarArr = (lx4[]) spanned.getSpans(0, spanned.length(), lx4.class);
            int length = lx4VarArr.length;
            ?? r4 = 0;
            int i = 0;
            while (i < length) {
                lx4 lx4Var = lx4VarArr[i];
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = lx4Var.b;
                if (tL_messageEntityFormattedDate.flags != 0 && (lx4Var.d != z || (z && tL_messageEntityFormattedDate.relative))) {
                    if (r4 == 0) {
                        charSequence = new SpannableStringBuilder(spanned);
                        r4 = charSequence;
                    }
                    int spanStart = r4.getSpanStart(lx4Var);
                    int spanEnd = r4.getSpanEnd(lx4Var);
                    if (spanStart >= 0 && spanEnd >= spanStart) {
                        String A = z ? xo6.A(lx4Var.b, System.currentTimeMillis(), Locale.getDefault(), false) : lx4Var.a;
                        r4.removeSpan(lx4Var);
                        r4.replace(spanStart, spanEnd, A);
                        r4.setSpan(new lx4(lx4Var, z), spanStart, A.length() + spanStart, 33);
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
        c7c c7cVar = this.c;
        if (c7cVar != null) {
            c7cVar.a(textPaint);
        }
        textPaint.setUnderlineText(i == color);
    }

    public lx4(String str, c7c c7cVar, TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate) {
        super(str);
        this.a = str;
        this.b = tL_messageEntityFormattedDate;
        this.c = c7cVar;
        this.d = false;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
    }
}
