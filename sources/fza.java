// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class fza extends rhc {
    public final /* synthetic */ kza Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fza(kza kzaVar, ye9 ye9Var, Context context, int i, cq8 cq8Var, ewb ewbVar) {
        super(ye9Var, context, i, 0, true, cq8Var, ewbVar);
        this.Q = kzaVar;
    }

    @Override // rhc, df9
    public final void t(zf9 zf9Var, int i) {
        super.t(zf9Var, i);
        View view = zf9Var.a;
        if (view instanceof iza) {
            iza izaVar = (iza) view;
            gza gzaVar = izaVar.w;
            boolean V0 = this.Q.V0(gzaVar);
            izaVar.c.g(V0, false);
            izaVar.r.a(V0, false);
            izaVar.setOnClickListener(new gx8(this, gzaVar, (byte) 19));
        }
    }
}
