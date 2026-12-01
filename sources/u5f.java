// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public abstract class u5f {
    public static t96 a(Context context, float f, int i, boolean z, ysb ysbVar) {
        int i2 = ctb.Xc;
        t96 t96Var = new t96(context, null);
        t96Var.setTextSize(1, f);
        aub.X(t96Var, i, ysbVar);
        aub.G(t96Var, i2, ysbVar);
        if (z) {
            t96Var.setTypeface(gl.o());
        }
        return t96Var;
    }

    public static TextView b(Context context, float f, int i, boolean z, ysb ysbVar) {
        TextView textView = new TextView(context);
        textView.setTextSize(1, f);
        aub.X(textView, i, ysbVar);
        if (z) {
            textView.setTypeface(gl.o());
        }
        return textView;
    }
}
