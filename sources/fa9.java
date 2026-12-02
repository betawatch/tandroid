// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class fa9 extends gdc {
    public static final /* synthetic */ int b = 0;

    static {
        gdc.h(new fa9());
    }

    @Override // gdc
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        i97 i97Var = (i97) view;
        i97Var.a((TLObject) hdcVar.H, hdcVar.A, true);
        i97Var.setOnClickListener(hdcVar.E);
    }

    @Override // gdc
    public final boolean c(hdc hdcVar, hdc hdcVar2) {
        return hdcVar.C == hdcVar2.C;
    }

    @Override // gdc
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        i97 i97Var = new i97(context);
        i97Var.setBackground(etb.L0(false));
        return i97Var;
    }

    @Override // gdc
    public final boolean e(hdc hdcVar, hdc hdcVar2) {
        return hdcVar.C == hdcVar2.C;
    }
}
