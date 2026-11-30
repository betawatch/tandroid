// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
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
                gfc gfcVar = (gfc) obj2;
                if (((gi0) obj3).a == 0) {
                    gl.d3(new jn0(gfcVar, b2));
                    break;
                }
                break;
            case 2:
                tn0 tn0Var = (tn0) obj2;
                if (((gi0) obj3).a == 0) {
                    gl.d3(new oz(tn0Var, (byte) 15));
                    break;
                }
                break;
            case 3:
                ((ndb) obj3).v0((y88) obj2, (Integer) obj);
                break;
            case 4:
                fw4 fw4Var = (fw4) obj2;
                int i = ((gi0) obj3).a;
                z = i == 0;
                gl.d3(new zs6((Object) fw4Var, z, (Object) (z ? null : di0.i(i)), (byte) 24));
                break;
            default:
                ze2 ze2Var = (ze2) obj2;
                int i2 = ((gi0) obj3).a;
                z = i2 == 0;
                gl.d3(new zs6((Object) ze2Var, z, (Object) (z ? null : di0.i(i2)), (byte) 25));
                break;
        }
    }
}
