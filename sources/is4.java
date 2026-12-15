// default package

import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class is4 extends URLSpan {
    public static final /* synthetic */ int e = 0;
    public final String a;
    public final TLRPC.TL_messageEntityFormattedDate b;
    public final owb c;
    public final boolean d;

    public is4(is4 is4Var, boolean z) {
        super(is4Var.a);
        this.a = is4Var.a;
        this.b = is4Var.b;
        this.c = is4Var.c;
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
            is4[] is4VarArr = (is4[]) spanned.getSpans(0, spanned.length(), is4.class);
            int length = is4VarArr.length;
            ?? r4 = 0;
            int i = 0;
            while (i < length) {
                is4 is4Var = is4VarArr[i];
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = is4Var.b;
                if (tL_messageEntityFormattedDate.flags != 0 && (is4Var.d != z || (z && tL_messageEntityFormattedDate.relative))) {
                    if (r4 == 0) {
                        charSequence = new SpannableStringBuilder(spanned);
                        r4 = charSequence;
                    }
                    int spanStart = r4.getSpanStart(is4Var);
                    int spanEnd = r4.getSpanEnd(is4Var);
                    if (spanStart >= 0 && spanEnd >= spanStart) {
                        String A = z ? fi6.A(is4Var.b, System.currentTimeMillis(), Locale.getDefault(), false) : is4Var.a;
                        r4.removeSpan(is4Var);
                        r4.replace(spanStart, spanEnd, A);
                        r4.setSpan(new is4(is4Var, z), spanStart, A.length() + spanStart, 33);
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
        owb owbVar = this.c;
        if (owbVar != null) {
            owbVar.a(textPaint);
        }
        textPaint.setUnderlineText(i == color);
    }

    public is4(String str, owb owbVar, TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate) {
        super(str);
        this.a = str;
        this.b = tL_messageEntityFormattedDate;
        this.c = owbVar;
        this.d = false;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
    }
}
