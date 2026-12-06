// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class pa5 implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ td5 b;

    public /* synthetic */ pa5(td5 td5Var, byte b) {
        this.a = b;
        this.b = td5Var;
    }

    @Override // fkc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        td5 td5Var = this.b;
        TLRPC.Updates updates = (TLRPC.Updates) obj;
        switch (b) {
            case 0:
                if (updates != null) {
                    qh7.s1(td5Var.j1.a).Z3(updates, false);
                } else {
                    td5Var.getClass();
                }
                ul.e3(new ga5(td5Var, (byte) 8));
                break;
            default:
                if (updates != null) {
                    qh7.s1(td5Var.j1.a).Z3(updates, false);
                    break;
                }
                break;
        }
    }
}
