// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ue0 implements gy2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ue0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // gy2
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
                qhe qheVar = (qhe) obj2;
                if (((yk0) obj3).a == 0) {
                    an.h3(new eq0(qheVar, b2));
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
                ((qub) obj3).p0((rn8) obj2, (Integer) obj);
                break;
            case 4:
                b55 b55Var = (b55) obj2;
                int i = ((yk0) obj3).a;
                z = i == 0;
                an.h3(new y47((Object) b55Var, z, (Object) (z ? null : vk0.i(i)), (byte) 28));
                break;
            default:
                vi2 vi2Var = (vi2) obj2;
                int i2 = ((yk0) obj3).a;
                z = i2 == 0;
                an.h3(new y47((Object) vi2Var, z, (Object) (z ? null : vk0.i(i2)), (byte) 29));
                break;
        }
    }
}
