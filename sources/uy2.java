// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uy2 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ uy2(Object obj, long j, byte b) {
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
                gz2 gz2Var = (gz2) obj;
                ArrayList arrayList = gz2Var.x;
                if (tL_error == null) {
                    TLRPC.contacts_Contacts contacts_contacts = (TLRPC.contacts_Contacts) tLObject;
                    int i = 0;
                    if (j != 0 && (contacts_contacts instanceof TLRPC.TL_contacts_contactsNotModified)) {
                        gz2Var.h = true;
                        if (!arrayList.isEmpty() && gz2Var.r) {
                            gz2Var.c(arrayList, null, null, null);
                            arrayList.clear();
                        }
                        gz2Var.getUserConfig().r = (int) (System.currentTimeMillis() / 1000);
                        gz2Var.getUserConfig().u(false);
                        cm.f3(new ly2(gz2Var, (byte) 7));
                        if (g31.a) {
                            pj4.b("load contacts don't change");
                            break;
                        }
                    } else {
                        gz2Var.getUserConfig().h = contacts_contacts.saved_count;
                        gz2Var.getUserConfig().u(false);
                        cm.f3(new wy2(gz2Var, contacts_contacts.users, i, contacts_contacts.contacts, (byte) 0));
                        break;
                    }
                }
                break;
            case 1:
                vo6 vo6Var = (vo6) obj;
                if (tLObject != null) {
                    cm.f3(new xn6((Object) vo6Var, (Object) tLObject, this.b, (byte) 0));
                    break;
                }
                break;
            case 2:
                jp6 jp6Var = (jp6) obj;
                if (tL_error == null) {
                    cm.f3(new ei2(jp6Var, this.b, tLObject, (byte) 1));
                    break;
                }
                break;
            case 3:
                cm.f3(new xn6(obj, (Object) tLObject, this.b, (byte) 29));
                break;
            case 4:
                lea leaVar = (lea) obj;
                if (j != 0) {
                    leaVar.getMessagesStorage().u1(j);
                    break;
                }
                break;
            case 5:
                noa noaVar = (noa) obj;
                if (tL_error == null) {
                    noaVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    noaVar.getMessagesStorage().u1(j);
                    break;
                }
                break;
            case 6:
                cm.f3(new exa((vnb) obj, this.b, tLObject, (byte) 5));
                break;
            default:
                khc khcVar = (khc) obj;
                khcVar.getClass();
                cm.f3(new exa(khcVar, this.b, tLObject, (byte) 12));
                break;
        }
    }
}
