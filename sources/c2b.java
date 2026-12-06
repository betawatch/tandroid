// default package

import android.content.Context;
import android.text.SpannableStringBuilder;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class c2b extends c61 {
    public final nvb Q;
    public String R;
    public int S;

    public c2b(Context context, nvb nvbVar) {
        super(context);
        this.Q = nvbVar;
        qwb.X(this, svb.G6, nvbVar);
        setTextSize(1, 14.0f);
        setPadding(0, ul.M(4.0f), 0, ul.M(4.0f));
    }

    public final void e(String str, int i, dza dzaVar) {
        if (str == this.R && this.S == i) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(yx3.m(str, getPaint().getFontMetricsInt(), false, null, 0));
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) d61.b(ec.J0(i), dzaVar != null ? new j69(this, dzaVar, i, (byte) 14) : null, this.Q, null));
        setText(spannableStringBuilder);
        this.R = str;
        this.S = i;
    }
}
