// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ad0 implements lv2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ad0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // lv2
    public final void accept(Object obj) {
        boolean z;
        byte b = this.a;
        byte b2 = 0;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                bd0 bd0Var = (bd0) obj3;
                wc0 wc0Var = (wc0) obj2;
                cd0[] cd0VarArr = wc0Var.i;
                yc0 yc0Var = wc0Var.j;
                if (!bd0Var.F) {
                    if (!(obj instanceof TLRPC.UserFull)) {
                        if (obj instanceof TLRPC.ChatFull) {
                            bd0Var.a(wc0.a((TLRPC.Chat) yc0Var.c, (TLRPC.ChatFull) obj, cd0VarArr));
                            break;
                        }
                    } else {
                        bd0Var.a(wc0.c((TLRPC.User) yc0Var.c, (TLRPC.UserFull) obj, cd0VarArr));
                        break;
                    }
                }
                break;
            case 1:
                fkc fkcVar = (fkc) obj2;
                if (((fj0) obj3).a == 0) {
                    pl.e3(new ho0(fkcVar, b2));
                    break;
                }
                break;
            case 2:
                ro0 ro0Var = (ro0) obj2;
                if (((fj0) obj3).a == 0) {
                    pl.e3(new f00(ro0Var, (byte) 17));
                    break;
                }
                break;
            case 3:
                ((fib) obj3).x0((id8) obj2, (Integer) obj);
                break;
            case 4:
                az4 az4Var = (az4) obj2;
                int i = ((fj0) obj3).a;
                z = i == 0;
                pl.e3(new dw6((Object) az4Var, z, (Object) (z ? null : bj0.i(i)), (byte) 25));
                break;
            default:
                gg2 gg2Var = (gg2) obj2;
                int i2 = ((fj0) obj3).a;
                z = i2 == 0;
                pl.e3(new dw6((Object) gg2Var, z, (Object) (z ? null : bj0.i(i2)), (byte) 26));
                break;
        }
    }
}
