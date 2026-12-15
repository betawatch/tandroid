// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class oe9 extends fic {
    public static final /* synthetic */ int b = 0;

    static {
        fic.h(new oe9());
    }

    @Override // fic
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        kc7 kc7Var = (kc7) view;
        kc7Var.a((TLObject) gicVar.H, gicVar.A, true);
        kc7Var.setOnClickListener(gicVar.E);
    }

    @Override // fic
    public final boolean c(gic gicVar, gic gicVar2) {
        return gicVar.C == gicVar2.C;
    }

    @Override // fic
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        kc7 kc7Var = new kc7(context);
        kc7Var.setBackground(cyb.K0(false));
        return kc7Var;
    }

    @Override // fic
    public final boolean e(gic gicVar, gic gicVar2) {
        return gicVar.C == gicVar2.C;
    }
}
