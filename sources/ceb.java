// default package

import android.content.Context;
import android.text.SpannableStringBuilder;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class ceb extends b81 {
    public final h8c T;
    public String U;
    public int V;

    public ceb(Context context, h8c h8cVar) {
        super(context);
        this.T = h8cVar;
        n9c.X(this, l8c.A6, h8cVar);
        setTextSize(1, 14.0f);
        setPadding(0, cn.M(4.0f), 0, cn.M(4.0f));
    }

    public final void e(String str, int i, zab zabVar) {
        if (str == this.U && this.V == i) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(u24.m(str, getPaint().getFontMetricsInt(), false, null, 0));
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) c81.b(fc.R0(i), zabVar != null ? new s89(this, zabVar, i, (byte) 16) : null, this.T, null));
        setText(spannableStringBuilder);
        this.U = str;
        this.V = i;
    }
}
