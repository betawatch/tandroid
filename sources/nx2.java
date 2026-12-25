// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class nx2 extends rld {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nx2(String str, lld lldVar, int i, byte b) {
        super(str, lldVar, i);
        this.b = b;
    }

    @Override // rld
    public final void a() {
        byte b = this.b;
        lld lldVar = this.a;
        switch (b) {
            case 0:
                try {
                    lldVar.b();
                    break;
                } catch (mld e) {
                    tq4 tq4Var = lldVar.d;
                    tq4Var.d(e);
                    ArrayList arrayList = (ArrayList) tq4Var.r();
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        uf5 uf5Var = (uf5) obj;
                        try {
                            try {
                                cn.g3(new g27((Object) uf5Var.c, tq4Var.b, uf5Var.a, (Object) "connect error: ".concat(vf5.b(e)), (byte) 25));
                            } catch (Throwable unused) {
                            }
                        } catch (Throwable unused2) {
                            uf5Var.getClass();
                        }
                    }
                    return;
                }
            default:
                lldVar.d();
                break;
        }
    }
}
