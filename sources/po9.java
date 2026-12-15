// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class po9 extends hic {
    public static final /* synthetic */ int b = 0;

    static {
        hic.h(new po9());
    }

    @Override // hic
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        qo9 qo9Var = (qo9) view;
        wl0 wl0Var = (wl0) iicVar.H;
        kq9 kq9Var = (kq9) iicVar.I;
        qo9Var.a = wl0Var;
        qo9Var.w = kq9Var;
        qo9Var.x = ii6.a0;
        qo9Var.c(wl0Var);
    }

    @Override // hic
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        return new qo9(context, aybVar);
    }

    @Override // hic
    public final boolean f() {
        return false;
    }
}
