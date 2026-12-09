// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class fx2 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ fx2(Object obj, long j, byte b) {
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
                sx2 sx2Var = (sx2) obj;
                ArrayList arrayList = sx2Var.x;
                if (tL_error == null) {
                    TLRPC.contacts_Contacts contacts_contacts = (TLRPC.contacts_Contacts) tLObject;
                    int i = 0;
                    if (j != 0 && (contacts_contacts instanceof TLRPC.TL_contacts_contactsNotModified)) {
                        sx2Var.h = true;
                        if (!arrayList.isEmpty() && sx2Var.r) {
                            sx2Var.c(arrayList, null, null, null);
                            arrayList.clear();
                        }
                        sx2Var.getUserConfig().r = (int) (System.currentTimeMillis() / 1000);
                        sx2Var.getUserConfig().u(false);
                        bm.f3(new ww2(sx2Var, (byte) 7));
                        if (o21.a) {
                            mf4.b("load contacts don't change");
                            break;
                        }
                    } else {
                        sx2Var.getUserConfig().h = contacts_contacts.saved_count;
                        sx2Var.getUserConfig().u(false);
                        bm.f3(new hx2(sx2Var, contacts_contacts.users, i, contacts_contacts.contacts, (byte) 0));
                        break;
                    }
                }
                break;
            case 1:
                qi6 qi6Var = (qi6) obj;
                if (tLObject != null) {
                    bm.f3(new tg2(qi6Var, tLObject, this.b, (byte) 28));
                    break;
                }
                break;
            case 2:
                ej6 ej6Var = (ej6) obj;
                if (tL_error == null) {
                    bm.f3(new tg2(ej6Var, this.b, tLObject, (byte) 1));
                    break;
                }
                break;
            case 3:
                bm.f3(new vv6(obj, (Object) tLObject, this.b, (byte) 24));
                break;
            case 4:
                t5a t5aVar = (t5a) obj;
                if (j != 0) {
                    t5aVar.getMessagesStorage().s1(j);
                    break;
                }
                break;
            case 5:
                qfa qfaVar = (qfa) obj;
                if (tL_error == null) {
                    qfaVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    qfaVar.getMessagesStorage().s1(j);
                    break;
                }
                break;
            case 6:
                bm.f3(new ydb((reb) obj, this.b, tLObject, (byte) 0));
                break;
            default:
                f7c f7cVar = (f7c) obj;
                f7cVar.getClass();
                bm.f3(new ydb(f7cVar, this.b, tLObject, (byte) 7));
                break;
        }
    }
}
