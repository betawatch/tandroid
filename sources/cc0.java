// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cc0 implements yt2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ cc0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // yt2
    public final void accept(Object obj) {
        boolean z;
        byte b = this.a;
        byte b2 = 0;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                dc0 dc0Var = (dc0) obj3;
                yb0 yb0Var = (yb0) obj2;
                ec0[] ec0VarArr = yb0Var.i;
                ac0 ac0Var = yb0Var.j;
                if (!dc0Var.F) {
                    if (!(obj instanceof TLRPC.UserFull)) {
                        if (obj instanceof TLRPC.ChatFull) {
                            dc0Var.a(yb0.a((TLRPC.Chat) ac0Var.c, (TLRPC.ChatFull) obj, ec0VarArr));
                            break;
                        }
                    } else {
                        dc0Var.a(yb0.c((TLRPC.User) ac0Var.c, (TLRPC.UserFull) obj, ec0VarArr));
                        break;
                    }
                }
                break;
            case 1:
                ngc ngcVar = (ngc) obj2;
                if (((gi0) obj3).a == 0) {
                    hl.d3(new jn0(ngcVar, b2));
                    break;
                }
                break;
            case 2:
                tn0 tn0Var = (tn0) obj2;
                if (((gi0) obj3).a == 0) {
                    hl.d3(new oz(tn0Var, (byte) 15));
                    break;
                }
                break;
            case 3:
                ((ueb) obj3).v0((fa8) obj2, (Integer) obj);
                break;
            case 4:
                ax4 ax4Var = (ax4) obj2;
                int i = ((gi0) obj3).a;
                z = i == 0;
                hl.d3(new bu6((Object) ax4Var, z, (Object) (z ? null : di0.i(i)), (byte) 24));
                break;
            default:
                af2 af2Var = (af2) obj2;
                int i2 = ((gi0) obj3).a;
                z = i2 == 0;
                hl.d3(new bu6((Object) af2Var, z, (Object) (z ? null : di0.i(i2)), (byte) 25));
                break;
        }
    }
}
