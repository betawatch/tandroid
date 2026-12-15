// default package

import android.content.Context;
import android.text.SpannableStringBuilder;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class e4b extends k61 {
    public final rxb Q;
    public String R;
    public int S;

    public e4b(Context context, rxb rxbVar) {
        super(context);
        this.Q = rxbVar;
        xyb.X(this, vxb.A6, rxbVar);
        setTextSize(1, 14.0f);
        setPadding(0, bm.M(4.0f), 0, bm.M(4.0f));
    }

    public final void e(String str, int i, d1b d1bVar) {
        if (str == this.R && this.S == i) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(oy3.m(str, getPaint().getFontMetricsInt(), false, null, 0));
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) l61.b(fc.K0(i), d1bVar != null ? new i09(this, d1bVar, i, (byte) 16) : null, this.Q, null));
        setText(spannableStringBuilder);
        this.R = str;
        this.S = i;
    }
}
