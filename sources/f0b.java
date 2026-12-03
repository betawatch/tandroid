// default package

import android.content.Context;
import android.text.SpannableStringBuilder;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class f0b extends w51 {
    public final rtb Q;
    public String R;
    public int S;

    public f0b(Context context, rtb rtbVar) {
        super(context);
        this.Q = rtbVar;
        uub.X(this, wtb.G6, rtbVar);
        setTextSize(1, 14.0f);
        setPadding(0, ol.M(4.0f), 0, ol.M(4.0f));
    }

    public final void e(String str, int i, fxa fxaVar) {
        if (str == this.R && this.S == i) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(sx3.m(str, getPaint().getFontMetricsInt(), false, null, 0));
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) x51.b(cc.J0(i), fxaVar != null ? new p49(this, fxaVar, i, (byte) 14) : null, this.Q, null));
        setText(spannableStringBuilder);
        this.R = str;
        this.S = i;
    }
}
