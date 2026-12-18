// default package

import android.content.Context;
import android.text.SpannableStringBuilder;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class fcb extends b71 {
    public final f6c T;
    public String U;
    public int V;

    public fcb(Context context, f6c f6cVar) {
        super(context);
        this.T = f6cVar;
        m7c.X(this, j6c.A6, f6cVar);
        setTextSize(1, 14.0f);
        setPadding(0, cm.M(4.0f), 0, cm.M(4.0f));
    }

    public final void e(String str, int i, b9b b9bVar) {
        if (str == this.U && this.V == i) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(m14.m(str, getPaint().getFontMetricsInt(), false, null, 0));
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) c71.b(fc.R0(i), b9bVar != null ? new e59(this, b9bVar, i, (byte) 17) : null, this.T, null));
        setText(spannableStringBuilder);
        this.U = str;
        this.V = i;
    }
}
