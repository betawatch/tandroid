// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public abstract class n9f {
    public static ic6 a(Context context, float f, int i, boolean z, iwb iwbVar) {
        int i2 = nwb.Xc;
        ic6 ic6Var = new ic6(context, null);
        ic6Var.setTextSize(1, f);
        lxb.X(ic6Var, i, iwbVar);
        lxb.G(ic6Var, i2, iwbVar);
        if (z) {
            ic6Var.setTypeface(bm.o());
        }
        return ic6Var;
    }

    public static TextView b(Context context, float f, int i, boolean z, iwb iwbVar) {
        TextView textView = new TextView(context);
        textView.setTextSize(1, f);
        lxb.X(textView, i, iwbVar);
        if (z) {
            textView.setTypeface(bm.o());
        }
        return textView;
    }
}
