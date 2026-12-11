// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class kd0 implements tv2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ kd0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // tv2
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
                xkc xkcVar = (xkc) obj2;
                if (((qj0) obj3).a == 0) {
                    am.f3(new so0(xkcVar, b2));
                    break;
                }
                break;
            case 2:
                cp0 cp0Var = (cp0) obj2;
                if (((qj0) obj3).a == 0) {
                    am.f3(new tz(cp0Var, (byte) 18));
                    break;
                }
                break;
            case 3:
                ((fjb) obj3).p0((le8) obj2, (Integer) obj);
                break;
            case 4:
                iz4 iz4Var = (iz4) obj2;
                int i = ((qj0) obj3).a;
                z = i == 0;
                am.f3(new jx6((Object) iz4Var, z, (Object) (z ? null : mj0.i(i)), (byte) 26));
                break;
            default:
                og2 og2Var = (og2) obj2;
                int i2 = ((qj0) obj3).a;
                z = i2 == 0;
                am.f3(new jx6((Object) og2Var, z, (Object) (z ? null : mj0.i(i2)), (byte) 27));
                break;
        }
    }
}
