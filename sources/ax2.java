// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class ax2 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ax2(Object obj, long j, byte b) {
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
                nx2 nx2Var = (nx2) obj;
                ArrayList arrayList = nx2Var.x;
                if (tL_error == null) {
                    TLRPC.contacts_Contacts contacts_contacts = (TLRPC.contacts_Contacts) tLObject;
                    int i = 0;
                    if (j != 0 && (contacts_contacts instanceof TLRPC.TL_contacts_contactsNotModified)) {
                        nx2Var.h = true;
                        if (!arrayList.isEmpty() && nx2Var.r) {
                            nx2Var.c(arrayList, null, null, null);
                            arrayList.clear();
                        }
                        nx2Var.getUserConfig().r = (int) (System.currentTimeMillis() / 1000);
                        nx2Var.getUserConfig().u(false);
                        ul.e3(new rw2(nx2Var, (byte) 7));
                        if (j21.a) {
                            if4.b("load contacts don't change");
                            break;
                        }
                    } else {
                        nx2Var.getUserConfig().h = contacts_contacts.saved_count;
                        nx2Var.getUserConfig().u(false);
                        ul.e3(new cx2(nx2Var, contacts_contacts.users, i, contacts_contacts.contacts, (byte) 0));
                        break;
                    }
                }
                break;
            case 1:
                lh6 lh6Var = (lh6) obj;
                if (tLObject != null) {
                    ul.e3(new pg2(lh6Var, tLObject, this.b, (byte) 28));
                    break;
                }
                break;
            case 2:
                zh6 zh6Var = (zh6) obj;
                if (tL_error == null) {
                    ul.e3(new pg2(zh6Var, this.b, tLObject, (byte) 1));
                    break;
                }
                break;
            case 3:
                ul.e3(new qu6(obj, (Object) tLObject, this.b, (byte) 24));
                break;
            case 4:
                z4a z4aVar = (z4a) obj;
                if (j != 0) {
                    z4aVar.getMessagesStorage().s1(j);
                    break;
                }
                break;
            case 5:
                vea veaVar = (vea) obj;
                if (tL_error == null) {
                    veaVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    veaVar.getMessagesStorage().s1(j);
                    break;
                }
                break;
            case 6:
                ul.e3(new cdb((vdb) obj, this.b, tLObject, (byte) 0));
                break;
            default:
                l6c l6cVar = (l6c) obj;
                l6cVar.getClass();
                ul.e3(new cdb(l6cVar, this.b, tLObject, (byte) 7));
                break;
        }
    }
}
