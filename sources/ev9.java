// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class ev9 extends hic {
    public static final /* synthetic */ int b = 0;

    static {
        hic.h(new ev9());
    }

    @Override // hic
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        ((gv9) view).d((wl0) iicVar.H, (dv9) iicVar.I, iicVar.s);
    }

    @Override // hic
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        gv9 gv9Var = new gv9(context, aybVar);
        gv9Var.setBackground(new rp9(eyb.u0(eyb.X5, aybVar)));
        return gv9Var;
    }

    @Override // hic
    public final boolean f() {
        return false;
    }
}
