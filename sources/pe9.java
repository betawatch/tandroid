// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class pe9 extends hic {
    public static final /* synthetic */ int b = 0;

    static {
        hic.h(new pe9());
    }

    @Override // hic
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        lc7 lc7Var = (lc7) view;
        lc7Var.a((TLObject) iicVar.H, iicVar.A, true);
        lc7Var.setOnClickListener(iicVar.E);
    }

    @Override // hic
    public final boolean c(iic iicVar, iic iicVar2) {
        return iicVar.C == iicVar2.C;
    }

    @Override // hic
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        lc7 lc7Var = new lc7(context);
        lc7Var.setBackground(eyb.K0(false));
        return lc7Var;
    }

    @Override // hic
    public final boolean e(iic iicVar, iic iicVar2) {
        return iicVar.C == iicVar2.C;
    }
}
