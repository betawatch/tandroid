// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class h13 extends hic {
    public static final /* synthetic */ int b = 0;

    static {
        hic.h(new h13());
    }

    @Override // hic
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        uba ubaVar = (uba) view;
        ubaVar.w = (TLRPC.TL_help_country) iicVar.H;
        ubaVar.f();
        ubaVar.setDivider(z);
        ubaVar.c(iicVar.e, false);
    }

    @Override // hic
    public final boolean c(iic iicVar, iic iicVar2) {
        return iicVar.K(iicVar2);
    }

    @Override // hic
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        uba ubaVar = new uba(context, aybVar);
        ubaVar.setBackground(null);
        return ubaVar;
    }

    @Override // hic
    public final boolean e(iic iicVar, iic iicVar2) {
        return iicVar.L(iicVar2);
    }
}
