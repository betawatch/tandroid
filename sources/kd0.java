// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kd0 implements vv2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ kd0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // vv2
    public final void accept(Object obj) {
        boolean z;
        byte b = this.a;
        byte b2 = 0;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ld0 ld0Var = (ld0) obj3;
                gd0 gd0Var = (gd0) obj2;
                md0[] md0VarArr = gd0Var.i;
                id0 id0Var = gd0Var.j;
                if (!ld0Var.F) {
                    if (!(obj instanceof TLRPC.UserFull)) {
                        if (obj instanceof TLRPC.ChatFull) {
                            ld0Var.a(gd0.a((TLRPC.Chat) id0Var.c, (TLRPC.ChatFull) obj, md0VarArr));
                            break;
                        }
                    } else {
                        ld0Var.a(gd0.c((TLRPC.User) id0Var.c, (TLRPC.UserFull) obj, md0VarArr));
                        break;
                    }
                }
                break;
            case 1:
                glc glcVar = (glc) obj2;
                if (((pj0) obj3).a == 0) {
                    bm.f3(new ro0(glcVar, b2));
                    break;
                }
                break;
            case 2:
                bp0 bp0Var = (bp0) obj2;
                if (((pj0) obj3).a == 0) {
                    bm.f3(new bz(bp0Var, (byte) 19));
                    break;
                }
                break;
            case 3:
                ((kjb) obj3).p0((ue8) obj2, (Integer) obj);
                break;
            case 4:
                kz4 kz4Var = (kz4) obj2;
                int i = ((pj0) obj3).a;
                z = i == 0;
                bm.f3(new ox6((Object) kz4Var, z, (Object) (z ? null : lj0.i(i)), (byte) 27));
                break;
            default:
                pg2 pg2Var = (pg2) obj2;
                int i2 = ((pj0) obj3).a;
                z = i2 == 0;
                bm.f3(new ox6((Object) pg2Var, z, (Object) (z ? null : lj0.i(i2)), (byte) 28));
                break;
        }
    }
}
