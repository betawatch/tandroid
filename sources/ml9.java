// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ml9 extends yqc {
    public static final /* synthetic */ int b = 0;

    static {
        yqc.h(new ml9());
    }

    @Override // yqc
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        ci7 ci7Var = (ci7) view;
        ci7Var.a((TLObject) zqcVar.H, zqcVar.A, true);
        ci7Var.setOnClickListener(zqcVar.E);
    }

    @Override // yqc
    public final boolean c(zqc zqcVar, zqc zqcVar2) {
        return zqcVar.C == zqcVar2.C;
    }

    @Override // yqc
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        ci7 ci7Var = new ci7(context);
        ci7Var.setBackground(j6c.K0(false));
        return ci7Var;
    }

    @Override // yqc
    public final boolean e(zqc zqcVar, zqc zqcVar2) {
        return zqcVar.C == zqcVar2.C;
    }
}
