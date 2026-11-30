// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class hv2 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ hv2(Object obj, long j, byte b) {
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
                uv2 uv2Var = (uv2) obj;
                ArrayList arrayList = uv2Var.x;
                if (tL_error == null) {
                    TLRPC.contacts_Contacts contacts_contacts = (TLRPC.contacts_Contacts) tLObject;
                    int i = 0;
                    if (j != 0 && (contacts_contacts instanceof TLRPC.TL_contacts_contactsNotModified)) {
                        uv2Var.h = true;
                        if (!arrayList.isEmpty() && uv2Var.r) {
                            uv2Var.c(arrayList, null, null, null);
                            arrayList.clear();
                        }
                        uv2Var.getUserConfig().r = (int) (System.currentTimeMillis() / 1000);
                        uv2Var.getUserConfig().u(false);
                        gl.d3(new yu2(uv2Var, (byte) 7));
                        if (g11.a) {
                            yc4.b("load contacts don't change");
                            break;
                        }
                    } else {
                        uv2Var.getUserConfig().h = contacts_contacts.saved_count;
                        uv2Var.getUserConfig().u(false);
                        gl.d3(new jv2((byte) 0, i, contacts_contacts.contacts, uv2Var, contacts_contacts.users));
                        break;
                    }
                }
                break;
            case 1:
                yd6 yd6Var = (yd6) obj;
                if (tLObject != null) {
                    gl.d3(new df2(yd6Var, tLObject, this.b, (byte) 28));
                    break;
                }
                break;
            case 2:
                me6 me6Var = (me6) obj;
                if (tL_error == null) {
                    gl.d3(new df2(me6Var, this.b, tLObject, (byte) 1));
                    break;
                }
                break;
            case 3:
                gl.d3(new fr6(obj, (Object) tLObject, this.b, (byte) 24));
                break;
            case 4:
                h0a h0aVar = (h0a) obj;
                if (j != 0) {
                    h0aVar.getMessagesStorage().r1(j);
                    break;
                }
                break;
            case 5:
                eaa eaaVar = (eaa) obj;
                if (tL_error == null) {
                    eaaVar.getMessagesController().Y3((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    eaaVar.getMessagesStorage().r1(j);
                    break;
                }
                break;
            case 6:
                gl.d3(new z7b((s8b) obj, this.b, tLObject, (byte) 0));
                break;
            default:
                h1c h1cVar = (h1c) obj;
                h1cVar.getClass();
                gl.d3(new z7b(h1cVar, this.b, tLObject, (byte) 7));
                break;
        }
    }
}
