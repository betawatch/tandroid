// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class h04 extends yo {
    public final /* synthetic */ x24 c;

    public h04(x24 x24Var) {
        this.c = x24Var;
    }

    @Override // yo
    public final int i(int i) {
        x24 x24Var = this.c;
        s24 s24Var = x24Var.A0;
        r99 adapter = x24Var.E0.getAdapter();
        p24 p24Var = x24Var.z0;
        if (adapter != p24Var) {
            if (i == s24Var.y || !(s24Var.r.get(i) == null || (s24Var.r.get(i) instanceof TLRPC.Document))) {
                return p24Var.d;
            }
            return 1;
        }
        if (i == 0) {
            return p24Var.d;
        }
        if (i == p24Var.s || !(p24Var.h.get(i) == null || (p24Var.h.get(i) instanceof TLRPC.Document))) {
            return p24Var.d;
        }
        return 1;
    }
}
