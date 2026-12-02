// default package

import android.content.Context;
import android.text.SpannableStringBuilder;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class nza extends k51 {
    public final atb Q;
    public String R;
    public int S;

    public nza(Context context, atb atbVar) {
        super(context);
        this.Q = atbVar;
        cub.X(this, etb.G6, atbVar);
        setTextSize(1, 14.0f);
        setPadding(0, gl.M(4.0f), 0, gl.M(4.0f));
    }

    public final void e(String str, int i, nwa nwaVar) {
        if (str == this.R && this.S == i) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(yw3.m(str, getPaint().getFontMetricsInt(), false, null, 0));
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) l51.b(bc.J0(i), nwaVar != null ? new z39(this, nwaVar, i, (byte) 14) : null, this.Q, null));
        setText(spannableStringBuilder);
        this.R = str;
        this.S = i;
    }
}
