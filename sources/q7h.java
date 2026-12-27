// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class q7h {
    public static nj6 a(Context context, float f, int i, boolean z, bqd bqdVar) {
        int i2 = fqd.Rc;
        nj6 nj6Var = new nj6(context, null);
        nj6Var.setTextSize(1, f);
        hrd.X(nj6Var, i, bqdVar);
        hrd.G(nj6Var, i2, bqdVar);
        if (z) {
            nj6Var.setTypeface(an.o());
        }
        return nj6Var;
    }

    public static TextView b(Context context, float f, int i, boolean z, bqd bqdVar) {
        TextView textView = new TextView(context);
        textView.setTextSize(1, f);
        hrd.X(textView, i, bqdVar);
        if (z) {
            textView.setTypeface(an.o());
        }
        return textView;
    }
}
