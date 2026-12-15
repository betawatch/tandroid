// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ld0 implements fw2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ld0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // fw2
    public final void accept(Object obj) {
        boolean z;
        byte b = this.a;
        byte b2 = 0;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                md0 md0Var = (md0) obj3;
                hd0 hd0Var = (hd0) obj2;
                nd0[] nd0VarArr = hd0Var.i;
                jd0 jd0Var = hd0Var.j;
                if (!md0Var.F) {
                    if (!(obj instanceof TLRPC.UserFull)) {
                        if (obj instanceof TLRPC.ChatFull) {
                            md0Var.a(hd0.a((TLRPC.Chat) jd0Var.c, (TLRPC.ChatFull) obj, nd0VarArr));
                            break;
                        }
                    } else {
                        md0Var.a(hd0.c((TLRPC.User) jd0Var.c, (TLRPC.UserFull) obj, nd0VarArr));
                        break;
                    }
                }
                break;
            case 1:
                xmc xmcVar = (xmc) obj2;
                if (((qj0) obj3).a == 0) {
                    bm.f3(new so0(xmcVar, b2));
                    break;
                }
                break;
            case 2:
                cp0 cp0Var = (cp0) obj2;
                if (((qj0) obj3).a == 0) {
                    bm.f3(new uz(cp0Var, (byte) 18));
                    break;
                }
                break;
            case 3:
                ((ykb) obj3).p0((qf8) obj2, (Integer) obj);
                break;
            case 4:
                yz4 yz4Var = (yz4) obj2;
                int i = ((qj0) obj3).a;
                z = i == 0;
                bm.f3(new hy6((Object) yz4Var, z, (Object) (z ? null : mj0.i(i)), (byte) 26));
                break;
            default:
                xg2 xg2Var = (xg2) obj2;
                int i2 = ((qj0) obj3).a;
                z = i2 == 0;
                bm.f3(new hy6((Object) xg2Var, z, (Object) (z ? null : mj0.i(i2)), (byte) 27));
                break;
        }
    }
}
