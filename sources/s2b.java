// default package

import android.content.Context;
import android.text.SpannableStringBuilder;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class s2b extends h61 {
    public final ewb Q;
    public String R;
    public int S;

    public s2b(Context context, ewb ewbVar) {
        super(context);
        this.Q = ewbVar;
        hxb.X(this, jwb.G6, ewbVar);
        setTextSize(1, 14.0f);
        setPadding(0, am.M(4.0f), 0, am.M(4.0f));
    }

    public final void e(String str, int i, sza szaVar) {
        if (str == this.R && this.S == i) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ay3.m(str, getPaint().getFontMetricsInt(), false, null, 0));
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) i61.b(ec.K0(i), szaVar != null ? new hz8(this, szaVar, i, (byte) 16) : null, this.Q, null));
        setText(spannableStringBuilder);
        this.R = str;
        this.S = i;
    }
}
