// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mc0 implements su2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ mc0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // su2
    public final void accept(Object obj) {
        boolean z;
        byte b = this.a;
        byte b2 = 0;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                nc0 nc0Var = (nc0) obj3;
                ic0 ic0Var = (ic0) obj2;
                oc0[] oc0VarArr = ic0Var.i;
                kc0 kc0Var = ic0Var.j;
                if (!nc0Var.F) {
                    if (!(obj instanceof TLRPC.UserFull)) {
                        if (obj instanceof TLRPC.ChatFull) {
                            nc0Var.a(ic0.a((TLRPC.Chat) kc0Var.c, (TLRPC.ChatFull) obj, oc0VarArr));
                            break;
                        }
                    } else {
                        nc0Var.a(ic0.c((TLRPC.User) kc0Var.c, (TLRPC.UserFull) obj, oc0VarArr));
                        break;
                    }
                }
                break;
            case 1:
                vhc vhcVar = (vhc) obj2;
                if (((ri0) obj3).a == 0) {
                    gl.d3(new un0(vhcVar, b2));
                    break;
                }
                break;
            case 2:
                eo0 eo0Var = (eo0) obj2;
                if (((ri0) obj3).a == 0) {
                    gl.d3(new rz(eo0Var, (byte) 17));
                    break;
                }
                break;
            case 3:
                ((zfb) obj3).v0((kb8) obj2, (Integer) obj);
                break;
            case 4:
                wx4 wx4Var = (wx4) obj2;
                int i = ((ri0) obj3).a;
                z = i == 0;
                gl.d3(new yu6((Object) wx4Var, z, (Object) (z ? null : ni0.i(i)), (byte) 24));
                break;
            default:
                tf2 tf2Var = (tf2) obj2;
                int i2 = ((ri0) obj3).a;
                z = i2 == 0;
                gl.d3(new yu6((Object) tf2Var, z, (Object) (z ? null : ni0.i(i2)), (byte) 25));
                break;
        }
    }
}
