// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class p0 extends q5a {
    public final /* synthetic */ h5a[] i2;
    public final /* synthetic */ r0 j2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(r0 r0Var, Context context, Integer num, wue wueVar, h5a[] h5aVarArr) {
        super(null, context, true, num, 15, wueVar);
        this.j2 = r0Var;
        this.i2 = h5aVarArr;
    }

    @Override // q5a
    public final boolean E(nxc nxcVar) {
        return nxcVar == null || l0b.v(this.j2.a, false).k(nxcVar.id) == null || gg7.g1().getInt("statusgiftpage", 0) >= 2;
    }

    @Override // q5a
    public final void n(View view, Long l, TLRPC.Document document, nxc nxcVar, Integer num) {
        r0 r0Var = this.j2;
        r0Var.b2 = l;
        r0Var.W0();
        r0Var.V0();
        h5a h5aVar = this.i2[0];
        if (h5aVar != null) {
            r0Var.c2 = null;
            h5aVar.dismiss();
        }
    }
}
