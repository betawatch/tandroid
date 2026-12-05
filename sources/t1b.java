// default package

import android.content.Context;
import android.text.SpannableStringBuilder;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class t1b extends x51 {
    public final hvb Q;
    public String R;
    public int S;

    public t1b(Context context, hvb hvbVar) {
        super(context);
        this.Q = hvbVar;
        jwb.X(this, lvb.G6, hvbVar);
        setTextSize(1, 14.0f);
        setPadding(0, pl.M(4.0f), 0, pl.M(4.0f));
    }

    public final void e(String str, int i, uya uyaVar) {
        if (str == this.R && this.S == i) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ux3.m(str, getPaint().getFontMetricsInt(), false, null, 0));
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) y51.b(cc.J0(i), uyaVar != null ? new a69(this, uyaVar, i, (byte) 14) : null, this.Q, null));
        setText(spannableStringBuilder);
        this.R = str;
        this.S = i;
    }
}
