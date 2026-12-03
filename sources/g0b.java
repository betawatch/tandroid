// default package

import android.content.Context;
import android.text.SpannableStringBuilder;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class g0b extends x51 {
    public final stb Q;
    public String R;
    public int S;

    public g0b(Context context, stb stbVar) {
        super(context);
        this.Q = stbVar;
        uub.X(this, wtb.G6, stbVar);
        setTextSize(1, 14.0f);
        setPadding(0, pl.M(4.0f), 0, pl.M(4.0f));
    }

    public final void e(String str, int i, gxa gxaVar) {
        if (str == this.R && this.S == i) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tx3.m(str, getPaint().getFontMetricsInt(), false, null, 0));
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) y51.b(cc.J0(i), gxaVar != null ? new q49(this, gxaVar, i, (byte) 14) : null, this.Q, null));
        setText(spannableStringBuilder);
        this.R = str;
        this.S = i;
    }
}
