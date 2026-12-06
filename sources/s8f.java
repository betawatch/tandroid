// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public abstract class s8f {
    public static db6 a(Context context, float f, int i, boolean z, nvb nvbVar) {
        int i2 = svb.Xc;
        db6 db6Var = new db6(context, null);
        db6Var.setTextSize(1, f);
        qwb.X(db6Var, i, nvbVar);
        qwb.G(db6Var, i2, nvbVar);
        if (z) {
            db6Var.setTypeface(ul.o());
        }
        return db6Var;
    }

    public static TextView b(Context context, float f, int i, boolean z, nvb nvbVar) {
        TextView textView = new TextView(context);
        textView.setTextSize(1, f);
        qwb.X(textView, i, nvbVar);
        if (z) {
            textView.setTypeface(ul.o());
        }
        return textView;
    }
}
