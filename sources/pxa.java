// default package

import android.content.Context;
import android.text.SpannableStringBuilder;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class pxa extends g61 {
    public final wue T;
    public String U;
    public int V;

    public pxa(Context context, wue wueVar) {
        super(context);
        this.T = wueVar;
        bwe.X(this, ave.A6, wueVar);
        setTextSize(1, 14.0f);
        setPadding(0, pm.M(4.0f), 0, pm.M(4.0f));
    }

    public final void f(String str, int i, ava avaVar) {
        if (str == this.U && this.V == i) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(wx3.m(str, getPaint().getFontMetricsInt(), false, null, 0));
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) h61.b(fc.R0(i), avaVar != null ? new lw8(this, avaVar, i, (byte) 16) : null, this.T, null));
        setText(spannableStringBuilder);
        this.U = str;
        this.V = i;
    }
}
