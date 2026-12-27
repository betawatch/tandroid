// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class iaa {
    public long a;
    public boolean b;
    public int c;
    public hh7 d;
    public int e;
    public long f;
    public long g;
    public long h;
    public boolean i;
    public int j;
    public int k;

    public static iaa a(int i, TLRPC.Message message) {
        iaa iaaVar = new iaa();
        iaaVar.a = hh7.X1(aee.h(i).e(), message);
        iaaVar.b = false;
        iaaVar.c = message.id;
        iaaVar.d = new hh7(i, message, null, null, null, null, null, false, false, 0L, false, false, true, 0);
        return iaaVar;
    }

    public static iaa b(int i, TLRPC.savedDialog saveddialog, ArrayList arrayList) {
        TLRPC.Message message;
        iaa iaaVar = new iaa();
        iaaVar.a = cm3.n(saveddialog.peer);
        iaaVar.b = saveddialog.pinned;
        iaaVar.c = saveddialog.top_message;
        iaaVar.f = saveddialog.unread_count;
        iaaVar.g = saveddialog.read_inbox_max_id;
        iaaVar.h = saveddialog.read_outbox_max_id;
        int i2 = 0;
        while (true) {
            if (i2 >= arrayList.size()) {
                message = null;
                break;
            }
            message = (TLRPC.Message) arrayList.get(i2);
            if (iaaVar.c == message.id) {
                break;
            }
            i2++;
        }
        TLRPC.Message message2 = message;
        if (message2 != null) {
            iaaVar.d = new hh7(i, message2, null, null, null, null, null, false, false, 0L, false, false, true, 0);
        }
        return iaaVar;
    }

    public final int c() {
        TLRPC.Message message;
        hh7 hh7Var = this.d;
        return (hh7Var == null || (message = hh7Var.k) == null) ? this.j : (message.flags & 32768) != 0 ? message.edit_date : message.date;
    }

    public final boolean d() {
        TLRPC.Message message;
        hh7 hh7Var = this.d;
        return (hh7Var == null || (message = hh7Var.k) == null || !(message.action instanceof TLRPC.TL_messageActionHistoryClear)) ? false : true;
    }
}
