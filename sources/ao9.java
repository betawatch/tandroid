// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class ao9 extends hic {
    public static final /* synthetic */ int b = 0;

    static {
        hic.h(new ao9());
    }

    @Override // hic
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        bo9 bo9Var = (bo9) view;
        wl0 wl0Var = (wl0) iicVar.H;
        zn9 zn9Var = (zn9) iicVar.I;
        bo9Var.a = wl0Var;
        bo9Var.F = zn9Var;
        bo9Var.c(wl0Var);
        bo9Var.h();
    }

    @Override // hic
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        bo9 bo9Var = new bo9(i, aybVar, context);
        bo9Var.setBackground(new rp9(eyb.u0(eyb.X5, aybVar)));
        return bo9Var;
    }

    @Override // hic
    public final boolean f() {
        return false;
    }
}
