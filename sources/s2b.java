// default package

import android.content.Context;
import android.text.SpannableStringBuilder;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class s2b extends r61 {
    public final wie T;
    public String U;
    public int V;

    public s2b(Context context, wie wieVar) {
        super(context);
        this.T = wieVar;
        cke.X(this, aje.A6, wieVar);
        setTextSize(1, 14.0f);
        setPadding(0, nm.M(4.0f), 0, nm.M(4.0f));
    }

    public final void f(String str, int i, tza tzaVar) {
        if (str == this.U && this.V == i) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(nz3.m(str, getPaint().getFontMetricsInt(), false, null, 0));
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) s61.b(dc.R0(i), tzaVar != null ? new wz8(this, tzaVar, i, (byte) 18) : null, this.T, null));
        setText(spannableStringBuilder);
        this.U = str;
        this.V = i;
    }
}
