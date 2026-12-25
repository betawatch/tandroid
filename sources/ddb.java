// default package

import android.content.Context;
import android.text.SpannableStringBuilder;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class ddb extends z71 {
    public final z6c T;
    public String U;
    public int V;

    public ddb(Context context, z6c z6cVar) {
        super(context);
        this.T = z6cVar;
        f8c.X(this, d7c.A6, z6cVar);
        setTextSize(1, 14.0f);
        setPadding(0, cn.M(4.0f), 0, cn.M(4.0f));
    }

    public final void e(String str, int i, aab aabVar) {
        if (str == this.U && this.V == i) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(s24.m(str, getPaint().getFontMetricsInt(), false, null, 0));
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) a81.b(fc.R0(i), aabVar != null ? new v79(this, aabVar, i, (byte) 16) : null, this.T, null));
        setText(spannableStringBuilder);
        this.U = str;
        this.V = i;
    }
}
