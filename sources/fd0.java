// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class fd0 implements pv2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ fd0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // pv2
    public final void accept(Object obj) {
        boolean z;
        byte b = this.a;
        byte b2 = 0;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                gd0 gd0Var = (gd0) obj3;
                bd0 bd0Var = (bd0) obj2;
                hd0[] hd0VarArr = bd0Var.i;
                dd0 dd0Var = bd0Var.j;
                if (!gd0Var.F) {
                    if (!(obj instanceof TLRPC.UserFull)) {
                        if (obj instanceof TLRPC.ChatFull) {
                            gd0Var.a(bd0.a((TLRPC.Chat) dd0Var.c, (TLRPC.ChatFull) obj, hd0VarArr));
                            break;
                        }
                    } else {
                        gd0Var.a(bd0.c((TLRPC.User) dd0Var.c, (TLRPC.UserFull) obj, hd0VarArr));
                        break;
                    }
                }
                break;
            case 1:
                mkc mkcVar = (mkc) obj2;
                if (((kj0) obj3).a == 0) {
                    ul.e3(new mo0(mkcVar, b2));
                    break;
                }
                break;
            case 2:
                wo0 wo0Var = (wo0) obj2;
                if (((kj0) obj3).a == 0) {
                    ul.e3(new k00(wo0Var, (byte) 17));
                    break;
                }
                break;
            case 3:
                ((oib) obj3).p0((pd8) obj2, (Integer) obj);
                break;
            case 4:
                gz4 gz4Var = (gz4) obj2;
                int i = ((kj0) obj3).a;
                z = i == 0;
                ul.e3(new jw6((Object) gz4Var, z, (Object) (z ? null : gj0.i(i)), (byte) 26));
                break;
            default:
                lg2 lg2Var = (lg2) obj2;
                int i2 = ((kj0) obj3).a;
                z = i2 == 0;
                ul.e3(new jw6((Object) lg2Var, z, (Object) (z ? null : gj0.i(i2)), (byte) 27));
                break;
        }
    }
}
