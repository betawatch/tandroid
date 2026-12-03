// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public abstract class t6f {
    public static oa6 a(Context context, float f, int i, boolean z, stb stbVar) {
        int i2 = wtb.Xc;
        oa6 oa6Var = new oa6(context, null);
        oa6Var.setTextSize(1, f);
        uub.X(oa6Var, i, stbVar);
        uub.G(oa6Var, i2, stbVar);
        if (z) {
            oa6Var.setTypeface(pl.o());
        }
        return oa6Var;
    }

    public static TextView b(Context context, float f, int i, boolean z, stb stbVar) {
        TextView textView = new TextView(context);
        textView.setTextSize(1, f);
        uub.X(textView, i, stbVar);
        if (z) {
            textView.setTypeface(pl.o());
        }
        return textView;
    }
}
