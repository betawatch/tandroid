// default package

import android.content.Context;
import android.text.SpannableStringBuilder;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class iya extends z41 {
    public final trb Q;
    public String R;
    public int S;

    public iya(Context context, trb trbVar) {
        super(context);
        this.Q = trbVar;
        vsb.X(this, xrb.G6, trbVar);
        setTextSize(1, 14.0f);
        setPadding(0, hl.M(4.0f), 0, hl.M(4.0f));
    }

    public final void e(String str, int i, iva ivaVar) {
        if (str == this.R && this.S == i) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(bw3.m(str, getPaint().getFontMetricsInt(), false, null, 0));
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) a51.b(cc.I0(i), ivaVar != null ? new o69(this, ivaVar, i, (byte) 13) : null, this.Q, null));
        setText(spannableStringBuilder);
        this.R = str;
        this.S = i;
    }
}
