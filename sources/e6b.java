// default package

import android.content.Context;
import android.text.SpannableStringBuilder;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class e6b extends h61 {
    public final k0c Q;
    public String R;
    public int S;

    public e6b(Context context, k0c k0cVar) {
        super(context);
        this.Q = k0cVar;
        r1c.X(this, p0c.A6, k0cVar);
        setTextSize(1, 14.0f);
        setPadding(0, bm.M(4.0f), 0, bm.M(4.0f));
    }

    public final void e(String str, int i, e3b e3bVar) {
        if (str == this.R && this.S == i) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(sy3.m(str, getPaint().getFontMetricsInt(), false, null, 0));
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) i61.b(fc.K0(i), e3bVar != null ? new b29(this, e3bVar, i, (byte) 16) : null, this.Q, null));
        setText(spannableStringBuilder);
        this.R = str;
        this.S = i;
    }
}
