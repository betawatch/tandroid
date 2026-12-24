// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public abstract class tef {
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
