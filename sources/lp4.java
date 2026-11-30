// default package

import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class lp4 extends URLSpan {
    public static final /* synthetic */ int e = 0;
    public final String a;
    public final TLRPC.TL_messageEntityFormattedDate b;
    public final hpb c;
    public final boolean d;

    public lp4(lp4 lp4Var, boolean z) {
        super(lp4Var.a);
        this.a = lp4Var.a;
        this.b = lp4Var.b;
        this.c = lp4Var.c;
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
            lp4[] lp4VarArr = (lp4[]) spanned.getSpans(0, spanned.length(), lp4.class);
            int length = lp4VarArr.length;
            ?? r4 = 0;
            int i = 0;
            while (i < length) {
                lp4 lp4Var = lp4VarArr[i];
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = lp4Var.b;
                if (tL_messageEntityFormattedDate.flags != 0 && (lp4Var.d != z || (z && tL_messageEntityFormattedDate.relative))) {
                    if (r4 == 0) {
                        charSequence = new SpannableStringBuilder(spanned);
                        r4 = charSequence;
                    }
                    int spanStart = r4.getSpanStart(lp4Var);
                    int spanEnd = r4.getSpanEnd(lp4Var);
                    if (spanStart >= 0 && spanEnd >= spanStart) {
                        String A = z ? sc6.A(lp4Var.b, System.currentTimeMillis(), Locale.getDefault(), false) : lp4Var.a;
                        r4.removeSpan(lp4Var);
                        r4.replace(spanStart, spanEnd, A);
                        r4.setSpan(new lp4(lp4Var, z), spanStart, A.length() + spanStart, 33);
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
        hpb hpbVar = this.c;
        if (hpbVar != null) {
            hpbVar.a(textPaint);
        }
        textPaint.setUnderlineText(i == color);
    }

    public lp4(String str, hpb hpbVar, TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate) {
        super(str);
        this.a = str;
        this.b = tL_messageEntityFormattedDate;
        this.c = hpbVar;
        this.d = false;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
    }
}
