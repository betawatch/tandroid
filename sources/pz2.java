// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pz2 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ pz2(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        long j = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                b03 b03Var = (b03) obj;
                ArrayList arrayList = b03Var.x;
                if (tL_error == null) {
                    ejc ejcVar = (ejc) tLObject;
                    int i = 0;
                    if (j != 0 && (ejcVar instanceof hjc)) {
                        b03Var.h = true;
                        if (!arrayList.isEmpty() && b03Var.r) {
                            b03Var.c(arrayList, null, null, null);
                            arrayList.clear();
                        }
                        b03Var.getUserConfig().r = (int) (System.currentTimeMillis() / 1000);
                        b03Var.getUserConfig().u(false);
                        an.h3(new gz2(b03Var, (byte) 7));
                        if (a41.a) {
                            mk4.b("load contacts don't change");
                            break;
                        }
                    } else {
                        b03Var.getUserConfig().h = ejcVar.saved_count;
                        b03Var.getUserConfig().u(false);
                        an.h3(new rz2(b03Var, ejcVar.users, i, ejcVar.contacts, (byte) 0));
                        break;
                    }
                }
                break;
            case 1:
                xp6 xp6Var = (xp6) obj;
                if (tLObject != null) {
                    an.h3(new zo6((Object) xp6Var, (Object) tLObject, this.b, (byte) 0));
                    break;
                }
                break;
            case 2:
                lq6 lq6Var = (lq6) obj;
                if (tL_error == null) {
                    an.h3(new zi2(lq6Var, this.b, tLObject, (byte) 1));
                    break;
                }
                break;
            case 3:
                an.h3(new zo6(obj, (Object) tLObject, this.b, (byte) 29));
                break;
            case 4:
                tfa tfaVar = (tfa) obj;
                if (j != 0) {
                    tfaVar.getMessagesStorage().v1(j);
                    break;
                }
                break;
            case 5:
                wpa wpaVar = (wpa) obj;
                if (tL_error == null) {
                    wpaVar.getMessagesController().f4((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    wpaVar.getMessagesStorage().v1(j);
                    break;
                }
                break;
            case 6:
                an.h3(new nya((npb) obj, this.b, tLObject, (byte) 5));
                break;
            default:
                u2e u2eVar = (u2e) obj;
                u2eVar.getClass();
                an.h3(new nya(u2eVar, this.b, tLObject, (byte) 12));
                break;
        }
    }
}
