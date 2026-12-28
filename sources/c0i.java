// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class c0i {
    public static kd6 a(Context context, float f, int i, boolean z, wie wieVar) {
        int i2 = aje.Rc;
        kd6 kd6Var = new kd6(context, null);
        kd6Var.setTextSize(1, f);
        cke.X(kd6Var, i, wieVar);
        cke.G(kd6Var, i2, wieVar);
        if (z) {
            kd6Var.setTypeface(nm.o());
        }
        return kd6Var;
    }

    public static TextView b(Context context, float f, int i, boolean z, wie wieVar) {
        TextView textView = new TextView(context);
        textView.setTextSize(1, f);
        cke.X(textView, i, wieVar);
        if (z) {
            textView.setTypeface(nm.o());
        }
        return textView;
    }
}
