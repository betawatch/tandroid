// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oz2 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ oz2(Object obj, long j, byte b) {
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
                a03 a03Var = (a03) obj;
                ArrayList arrayList = a03Var.x;
                if (tL_error == null) {
                    whc whcVar = (whc) tLObject;
                    int i = 0;
                    if (j != 0 && (whcVar instanceof zhc)) {
                        a03Var.h = true;
                        if (!arrayList.isEmpty() && a03Var.r) {
                            a03Var.c(arrayList, null, null, null);
                            arrayList.clear();
                        }
                        a03Var.getUserConfig().r = (int) (System.currentTimeMillis() / 1000);
                        a03Var.getUserConfig().u(false);
                        an.h3(new fz2(a03Var, (byte) 7));
                        if (z31.a) {
                            lk4.b("load contacts don't change");
                            break;
                        }
                    } else {
                        a03Var.getUserConfig().h = whcVar.saved_count;
                        a03Var.getUserConfig().u(false);
                        an.h3(new qz2(a03Var, whcVar.users, i, whcVar.contacts, (byte) 0));
                        break;
                    }
                }
                break;
            case 1:
                vp6 vp6Var = (vp6) obj;
                if (tLObject != null) {
                    an.h3(new xo6((Object) vp6Var, (Object) tLObject, this.b, (byte) 0));
                    break;
                }
                break;
            case 2:
                jq6 jq6Var = (jq6) obj;
                if (tL_error == null) {
                    an.h3(new yi2(jq6Var, this.b, tLObject, (byte) 1));
                    break;
                }
                break;
            case 3:
                an.h3(new xo6(obj, (Object) tLObject, this.b, (byte) 29));
                break;
            case 4:
                uea ueaVar = (uea) obj;
                if (j != 0) {
                    ueaVar.getMessagesStorage().v1(j);
                    break;
                }
                break;
            case 5:
                xoa xoaVar = (xoa) obj;
                if (tL_error == null) {
                    xoaVar.getMessagesController().f4((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    xoaVar.getMessagesStorage().v1(j);
                    break;
                }
                break;
            case 6:
                an.h3(new oxa((nob) obj, this.b, tLObject, (byte) 5));
                break;
            default:
                h1e h1eVar = (h1e) obj;
                h1eVar.getClass();
                an.h3(new oxa(h1eVar, this.b, tLObject, (byte) 12));
                break;
        }
    }
}
