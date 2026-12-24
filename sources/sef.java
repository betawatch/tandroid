// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public abstract class sef {
    public static ud6 a(Context context, float f, int i, boolean z, k0c k0cVar) {
        int i2 = p0c.Rc;
        ud6 ud6Var = new ud6(context, null);
        ud6Var.setTextSize(1, f);
        r1c.X(ud6Var, i, k0cVar);
        r1c.G(ud6Var, i2, k0cVar);
        if (z) {
            ud6Var.setTypeface(bm.o());
        }
        return ud6Var;
    }

    public static TextView b(Context context, float f, int i, boolean z, k0c k0cVar) {
        TextView textView = new TextView(context);
        textView.setTextSize(1, f);
        r1c.X(textView, i, k0cVar);
        if (z) {
            textView.setTypeface(bm.o());
        }
        return textView;
    }
}
