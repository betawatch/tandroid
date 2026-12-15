// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class qx2 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ qx2(Object obj, long j, byte b) {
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
                by2 by2Var = (by2) obj;
                ArrayList arrayList = by2Var.x;
                if (tL_error == null) {
                    TLRPC.contacts_Contacts contacts_contacts = (TLRPC.contacts_Contacts) tLObject;
                    int i = 0;
                    if (j != 0 && (contacts_contacts instanceof TLRPC.TL_contacts_contactsNotModified)) {
                        by2Var.h = true;
                        if (!arrayList.isEmpty() && by2Var.r) {
                            by2Var.c(arrayList, null, null, null);
                            arrayList.clear();
                        }
                        by2Var.getUserConfig().r = (int) (System.currentTimeMillis() / 1000);
                        by2Var.getUserConfig().u(false);
                        bm.f3(new hx2(by2Var, (byte) 7));
                        if (o21.a) {
                            bg4.b("load contacts don't change");
                            break;
                        }
                    } else {
                        by2Var.getUserConfig().h = contacts_contacts.saved_count;
                        by2Var.getUserConfig().u(false);
                        bm.f3(new sx2(by2Var, contacts_contacts.users, i, contacts_contacts.contacts, (byte) 0));
                        break;
                    }
                }
                break;
            case 1:
                nj6 nj6Var = (nj6) obj;
                if (tLObject != null) {
                    bm.f3(new bh2(nj6Var, tLObject, this.b, (byte) 28));
                    break;
                }
                break;
            case 2:
                bk6 bk6Var = (bk6) obj;
                if (tL_error == null) {
                    bm.f3(new bh2(bk6Var, this.b, tLObject, (byte) 1));
                    break;
                }
                break;
            case 3:
                bm.f3(new hw6(obj, (Object) tLObject, this.b, (byte) 24));
                break;
            case 4:
                s6a s6aVar = (s6a) obj;
                if (j != 0) {
                    s6aVar.getMessagesStorage().u1(j);
                    break;
                }
                break;
            case 5:
                qga qgaVar = (qga) obj;
                if (tL_error == null) {
                    qgaVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    qgaVar.getMessagesStorage().u1(j);
                    break;
                }
                break;
            case 6:
                bm.f3(new ifb((bgb) obj, this.b, tLObject, (byte) 0));
                break;
            default:
                z8c z8cVar = (z8c) obj;
                z8cVar.getClass();
                bm.f3(new ifb(z8cVar, this.b, tLObject, (byte) 7));
                break;
        }
    }
}
