// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ad0 implements mv2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ad0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // mv2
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
                qic qicVar = (qic) obj2;
                if (((fj0) obj3).a == 0) {
                    pl.e3(new ho0(qicVar, b2));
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
                ((sgb) obj3).x0((ac8) obj2, (Integer) obj);
                break;
            case 4:
                sy4 sy4Var = (sy4) obj2;
                int i = ((fj0) obj3).a;
                z = i == 0;
                pl.e3(new tv6((Object) sy4Var, z, (Object) (z ? null : bj0.i(i)), (byte) 24));
                break;
            default:
                hg2 hg2Var = (hg2) obj2;
                int i2 = ((fj0) obj3).a;
                z = i2 == 0;
                pl.e3(new tv6((Object) hg2Var, z, (Object) (z ? null : bj0.i(i2)), (byte) 25));
                break;
        }
    }
}
