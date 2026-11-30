// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public abstract class r4f {
    public static v86 a(Context context, float f, int i, boolean z, trb trbVar) {
        int i2 = xrb.Xc;
        v86 v86Var = new v86(context, null);
        v86Var.setTextSize(1, f);
        vsb.X(v86Var, i, trbVar);
        vsb.G(v86Var, i2, trbVar);
        if (z) {
            v86Var.setTypeface(hl.o());
        }
        return v86Var;
    }

    public static TextView b(Context context, float f, int i, boolean z, trb trbVar) {
        TextView textView = new TextView(context);
        textView.setTextSize(1, f);
        vsb.X(textView, i, trbVar);
        if (z) {
            textView.setTypeface(hl.o());
        }
        return textView;
    }
}
