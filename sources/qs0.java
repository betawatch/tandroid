// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class qs0 extends hic {
    public static final /* synthetic */ int b = 0;

    static {
        hic.h(new qs0());
    }

    @Override // hic
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        rs0 rs0Var = (rs0) view;
        bfc bfcVar = (bfc) iicVar.H;
        rs0Var.a.setText(bfcVar.b);
        rs0Var.b.setText(bfcVar.c);
        if (rs0Var.c != z) {
            rs0Var.invalidate();
        }
        rs0Var.c = z;
        rs0Var.setWillNotDraw(!z);
    }

    @Override // hic
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        return new rs0(context);
    }
}
