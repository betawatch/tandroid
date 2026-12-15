// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public abstract class kbf {
    public static fd6 a(Context context, float f, int i, boolean z, yxb yxbVar) {
        int i2 = cyb.Rc;
        fd6 fd6Var = new fd6(context, null);
        fd6Var.setTextSize(1, f);
        ezb.X(fd6Var, i, yxbVar);
        ezb.G(fd6Var, i2, yxbVar);
        if (z) {
            fd6Var.setTypeface(bm.o());
        }
        return fd6Var;
    }

    public static TextView b(Context context, float f, int i, boolean z, yxb yxbVar) {
        TextView textView = new TextView(context);
        textView.setTextSize(1, f);
        ezb.X(textView, i, yxbVar);
        if (z) {
            textView.setTypeface(bm.o());
        }
        return textView;
    }
}
