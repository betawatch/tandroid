// default package

import android.content.Context;
import android.text.SpannableStringBuilder;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ixa extends y51 {
    public final wqb Q;
    public String R;
    public int S;

    public ixa(Context context, wqb wqbVar) {
        super(context);
        this.Q = wqbVar;
        asb.X(this, brb.G6, wqbVar);
        setTextSize(1, 14.0f);
        setPadding(0, hm.L(4.0f), 0, hm.L(4.0f));
    }

    public final void e(String str, int i, jua juaVar) {
        if (str == this.R && this.S == i) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(uw3.m(str, getPaint().getFontMetricsInt(), false, null, 0));
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) z51.b(cc.J0(i), juaVar != null ? new p59(this, juaVar, i, (byte) 13) : null, this.Q, null));
        setText(spannableStringBuilder);
        this.R = str;
        this.S = i;
    }
}
