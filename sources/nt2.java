// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class nt2 implements jhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qt2 b;

    public /* synthetic */ nt2(qt2 qt2Var, byte b) {
        this.a = b;
        this.b = qt2Var;
    }

    @Override // jhe
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        qt2 qt2Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                qt2Var.q.dismiss();
                qt2Var.q = null;
                qt2Var.r = 0;
                if (tL_error == null) {
                    pt2 pt2Var = qt2Var.h;
                    if (pt2Var != null) {
                        pt2Var.close();
                        break;
                    }
                } else {
                    qt2Var.c.g0(tL_error, false);
                    break;
                }
                break;
            case 1:
                zic zicVar = (zic) obj;
                qt2Var.m = false;
                if (zicVar != null) {
                    qt2Var.j.addAll(zicVar.requests);
                    String str = zicVar.next_offset;
                    qt2Var.k = str;
                    qt2Var.l = zicVar.total_count;
                    qt2Var.n = str == null;
                    qt2Var.a();
                    pt2 pt2Var2 = qt2Var.h;
                    if (pt2Var2 != null) {
                        pt2Var2.T();
                        break;
                    }
                }
                break;
            default:
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 != null) {
                    qt2Var.c.g0(tL_error2, false);
                    break;
                }
                break;
        }
    }
}
