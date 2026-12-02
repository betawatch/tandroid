// default package

import android.content.Context;
import android.text.SpannableStringBuilder;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class g0b extends w51 {
    public final stb Q;
    public String R;
    public int S;

    public g0b(Context context, stb stbVar) {
        super(context);
        this.Q = stbVar;
        vub.X(this, xtb.G6, stbVar);
        setTextSize(1, 14.0f);
        setPadding(0, ol.M(4.0f), 0, ol.M(4.0f));
    }

    public final void e(String str, int i, gxa gxaVar) {
        if (str == this.R && this.S == i) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(sx3.m(str, getPaint().getFontMetricsInt(), false, null, 0));
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) x51.b(cc.J0(i), gxaVar != null ? new q49(this, gxaVar, i, (byte) 14) : null, this.Q, null));
        setText(spannableStringBuilder);
        this.R = str;
        this.S = i;
    }
}
