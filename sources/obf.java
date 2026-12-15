// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public abstract class obf {
    public static id6 a(Context context, float f, int i, boolean z, cyb cybVar) {
        int i2 = gyb.Rc;
        id6 id6Var = new id6(context, null);
        id6Var.setTextSize(1, f);
        izb.X(id6Var, i, cybVar);
        izb.G(id6Var, i2, cybVar);
        if (z) {
            id6Var.setTypeface(bm.o());
        }
        return id6Var;
    }

    public static TextView b(Context context, float f, int i, boolean z, cyb cybVar) {
        TextView textView = new TextView(context);
        textView.setTextSize(1, f);
        izb.X(textView, i, cybVar);
        if (z) {
            textView.setTypeface(bm.o());
        }
        return textView;
    }
}
