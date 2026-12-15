// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public abstract class abf {
    public static dd6 a(Context context, float f, int i, boolean z, rxb rxbVar) {
        int i2 = vxb.Rc;
        dd6 dd6Var = new dd6(context, null);
        dd6Var.setTextSize(1, f);
        xyb.X(dd6Var, i, rxbVar);
        xyb.G(dd6Var, i2, rxbVar);
        if (z) {
            dd6Var.setTypeface(bm.o());
        }
        return dd6Var;
    }

    public static TextView b(Context context, float f, int i, boolean z, rxb rxbVar) {
        TextView textView = new TextView(context);
        textView.setTextSize(1, f);
        xyb.X(textView, i, rxbVar);
        if (z) {
            textView.setTypeface(bm.o());
        }
        return textView;
    }
}
