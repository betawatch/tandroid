// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public abstract class t6f {
    public static ma6 a(Context context, float f, int i, boolean z, rtb rtbVar) {
        int i2 = wtb.Xc;
        ma6 ma6Var = new ma6(context, null);
        ma6Var.setTextSize(1, f);
        uub.X(ma6Var, i, rtbVar);
        uub.G(ma6Var, i2, rtbVar);
        if (z) {
            ma6Var.setTypeface(ol.o());
        }
        return ma6Var;
    }

    public static TextView b(Context context, float f, int i, boolean z, rtb rtbVar) {
        TextView textView = new TextView(context);
        textView.setTextSize(1, f);
        uub.X(textView, i, rtbVar);
        if (z) {
            textView.setTypeface(ol.o());
        }
        return textView;
    }
}
