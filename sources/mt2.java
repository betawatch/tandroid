// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class mt2 implements xfe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pt2 b;

    public /* synthetic */ mt2(pt2 pt2Var, byte b) {
        this.a = b;
        this.b = pt2Var;
    }

    @Override // xfe
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        pt2 pt2Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                pt2Var.q.dismiss();
                pt2Var.q = null;
                pt2Var.r = 0;
                if (tL_error == null) {
                    ot2 ot2Var = pt2Var.h;
                    if (ot2Var != null) {
                        ot2Var.close();
                        break;
                    }
                } else {
                    pt2Var.c.g0(tL_error, false);
                    break;
                }
                break;
            case 1:
                rhc rhcVar = (rhc) obj;
                pt2Var.m = false;
                if (rhcVar != null) {
                    pt2Var.j.addAll(rhcVar.requests);
                    String str = rhcVar.next_offset;
                    pt2Var.k = str;
                    pt2Var.l = rhcVar.total_count;
                    pt2Var.n = str == null;
                    pt2Var.a();
                    ot2 ot2Var2 = pt2Var.h;
                    if (ot2Var2 != null) {
                        ot2Var2.T();
                        break;
                    }
                }
                break;
            default:
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 != null) {
                    pt2Var.c.g0(tL_error2, false);
                    break;
                }
                break;
        }
    }
}
