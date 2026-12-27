// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ue0 implements fy2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ue0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // fy2
    public final void accept(Object obj) {
        boolean z;
        byte b = this.a;
        byte b2 = 0;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ve0 ve0Var = (ve0) obj3;
                qe0 qe0Var = (qe0) obj2;
                we0[] we0VarArr = qe0Var.i;
                se0 se0Var = qe0Var.j;
                if (!ve0Var.I) {
                    if (!(obj instanceof TLRPC.UserFull)) {
                        if (obj instanceof TLRPC.ChatFull) {
                            ve0Var.a(qe0.a((TLRPC.Chat) se0Var.c, (TLRPC.ChatFull) obj, we0VarArr));
                            break;
                        }
                    } else {
                        ve0Var.a(qe0.c((TLRPC.User) se0Var.c, (TLRPC.UserFull) obj, we0VarArr));
                        break;
                    }
                }
                break;
            case 1:
                ege egeVar = (ege) obj2;
                if (((yk0) obj3).a == 0) {
                    an.h3(new eq0(egeVar, b2));
                    break;
                }
                break;
            case 2:
                oq0 oq0Var = (oq0) obj2;
                if (((yk0) obj3).a == 0) {
                    an.h3(new f00(oq0Var, (byte) 19));
                    break;
                }
                break;
            case 3:
                ((rtb) obj3).p0((rm8) obj2, (Integer) obj);
                break;
            case 4:
                a55 a55Var = (a55) obj2;
                int i = ((yk0) obj3).a;
                z = i == 0;
                an.h3(new k47((Object) a55Var, z, (Object) (z ? null : vk0.i(i)), (byte) 28));
                break;
            default:
                ui2 ui2Var = (ui2) obj2;
                int i2 = ((yk0) obj3).a;
                z = i2 == 0;
                an.h3(new k47((Object) ui2Var, z, (Object) (z ? null : vk0.i(i2)), (byte) 29));
                break;
        }
    }
}
