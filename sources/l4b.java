// default package

import android.content.Context;
import android.text.SpannableStringBuilder;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class l4b extends s61 {
    public final ule T;
    public String U;
    public int V;

    public l4b(Context context, ule uleVar) {
        super(context);
        this.T = uleVar;
        ane.X(this, yle.A6, uleVar);
        setTextSize(1, 14.0f);
        setPadding(0, nm.M(4.0f), 0, nm.M(4.0f));
    }

    public final void f(String str, int i, n1b n1bVar) {
        if (str == this.U && this.V == i) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(oz3.m(str, getPaint().getFontMetricsInt(), false, null, 0));
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) t61.b(dc.R0(i), n1bVar != null ? new n19(this, n1bVar, i, (byte) 16) : null, this.T, null));
        setText(spannableStringBuilder);
        this.U = str;
        this.V = i;
    }
}
