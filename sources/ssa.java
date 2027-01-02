// default package

import android.content.Context;
import android.text.SpannableStringBuilder;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ssa extends a61 {
    public final ave T;
    public String U;
    public int V;

    public ssa(Context context, ave aveVar) {
        super(context);
        this.T = aveVar;
        fwe.X(this, eve.A6, aveVar);
        setTextSize(1, 14.0f);
        setPadding(0, pm.M(4.0f), 0, pm.M(4.0f));
    }

    public final void f(String str, int i, eqa eqaVar) {
        if (str == this.U && this.V == i) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(lw3.m(str, getPaint().getFontMetricsInt(), false, null, 0));
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) b61.b(fc.R0(i), eqaVar != null ? new ft8(this, eqaVar, i, (byte) 16) : null, this.T, null));
        setText(spannableStringBuilder);
        this.U = str;
        this.V = i;
    }
}
