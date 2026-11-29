// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cd0 implements uu2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ cd0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // uu2
    public final void accept(Object obj) {
        boolean z;
        byte b = this.a;
        byte b2 = 0;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                dd0 dd0Var = (dd0) obj3;
                yc0 yc0Var = (yc0) obj2;
                ed0[] ed0VarArr = yc0Var.i;
                ad0 ad0Var = yc0Var.j;
                if (!dd0Var.F) {
                    if (!(obj instanceof TLRPC.UserFull)) {
                        if (obj instanceof TLRPC.ChatFull) {
                            dd0Var.a(yc0.a((TLRPC.Chat) ad0Var.c, (TLRPC.ChatFull) obj, ed0VarArr));
                            break;
                        }
                    } else {
                        dd0Var.a(yc0.c((TLRPC.User) ad0Var.c, (TLRPC.UserFull) obj, ed0VarArr));
                        break;
                    }
                }
                break;
            case 1:
                rfc rfcVar = (rfc) obj2;
                if (((gj0) obj3).a == 0) {
                    hm.c3(new jo0(rfcVar, b2));
                    break;
                }
                break;
            case 2:
                to0 to0Var = (to0) obj2;
                if (((gj0) obj3).a == 0) {
                    hm.c3(new f00(to0Var, (byte) 17));
                    break;
                }
                break;
            case 3:
                ((wdb) obj3).v0((j98) obj2, (Integer) obj);
                break;
            case 4:
                ax4 ax4Var = (ax4) obj2;
                int i = ((gj0) obj3).a;
                z = i == 0;
                hm.c3(new tt6((Object) ax4Var, z, (Object) (z ? null : dj0.i(i)), (byte) 24));
                break;
            default:
                wf2 wf2Var = (wf2) obj2;
                int i2 = ((gj0) obj3).a;
                z = i2 == 0;
                hm.c3(new tt6((Object) wf2Var, z, (Object) (z ? null : dj0.i(i2)), (byte) 25));
                break;
        }
    }
}
