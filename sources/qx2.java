// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
                            cg4.b("load contacts don't change");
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
                oj6 oj6Var = (oj6) obj;
                if (tLObject != null) {
                    bm.f3(new bh2(oj6Var, tLObject, this.b, (byte) 28));
                    break;
                }
                break;
            case 2:
                ck6 ck6Var = (ck6) obj;
                if (tL_error == null) {
                    bm.f3(new bh2(ck6Var, this.b, tLObject, (byte) 1));
                    break;
                }
                break;
            case 3:
                bm.f3(new iw6(obj, (Object) tLObject, this.b, (byte) 24));
                break;
            case 4:
                t6a t6aVar = (t6a) obj;
                if (j != 0) {
                    t6aVar.getMessagesStorage().u1(j);
                    break;
                }
                break;
            case 5:
                rga rgaVar = (rga) obj;
                if (tL_error == null) {
                    rgaVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    rgaVar.getMessagesStorage().u1(j);
                    break;
                }
                break;
            case 6:
                bm.f3(new jfb((cgb) obj, this.b, tLObject, (byte) 0));
                break;
            default:
                b9c b9cVar = (b9c) obj;
                b9cVar.getClass();
                bm.f3(new jfb(b9cVar, this.b, tLObject, (byte) 7));
                break;
        }
    }
}
