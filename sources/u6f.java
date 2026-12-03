// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public abstract class u6f {
    public static na6 a(Context context, float f, int i, boolean z, stb stbVar) {
        int i2 = xtb.Xc;
        na6 na6Var = new na6(context, null);
        na6Var.setTextSize(1, f);
        vub.X(na6Var, i, stbVar);
        vub.G(na6Var, i2, stbVar);
        if (z) {
            na6Var.setTypeface(ol.o());
        }
        return na6Var;
    }

    public static TextView b(Context context, float f, int i, boolean z, stb stbVar) {
        TextView textView = new TextView(context);
        textView.setTextSize(1, f);
        vub.X(textView, i, stbVar);
        if (z) {
            textView.setTypeface(ol.o());
        }
        return textView;
    }
}
