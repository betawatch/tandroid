// default package

import android.content.Context;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class dv1 extends ds0 {
    public final /* synthetic */ iv1 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dv1(iv1 iv1Var, Context context, int i, f6c f6cVar) {
        super(i, f6cVar, context);
        this.P = iv1Var;
    }

    @Override // ds0
    public final int getSideMenuWidth() {
        zw1 zw1Var = this.P.U;
        int i = zw1.Td;
        return zw1Var.s7();
    }
}
