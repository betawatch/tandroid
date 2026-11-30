// default package

import android.content.Context;
import android.text.SpannableStringBuilder;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class axa extends z41 {
    public final kqb Q;
    public String R;
    public int S;

    public axa(Context context, kqb kqbVar) {
        super(context);
        this.Q = kqbVar;
        nrb.X(this, pqb.G6, kqbVar);
        setTextSize(1, 14.0f);
        setPadding(0, gl.M(4.0f), 0, gl.M(4.0f));
    }

    public final void e(String str, int i, aua auaVar) {
        if (str == this.R && this.S == i) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(yv3.m(str, getPaint().getFontMetricsInt(), false, null, 0));
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) a51.b(bc.I0(i), auaVar != null ? new i59(this, auaVar, i, (byte) 13) : null, this.Q, null));
        setText(spannableStringBuilder);
        this.R = str;
        this.S = i;
    }
}
