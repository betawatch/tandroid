// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class baa {
    public long a;
    public boolean b;
    public int c;
    public ug7 d;
    public int e;
    public long f;
    public long g;
    public long h;
    public boolean i;
    public int j;
    public int k;

    public static baa a(int i, TLRPC.Message message) {
        baa baaVar = new baa();
        baaVar.a = ug7.T1(ztc.h(i).e(), message);
        baaVar.b = false;
        baaVar.c = message.id;
        baaVar.d = new ug7(i, message, null, null, null, null, null, false, false, 0L, false, false, true, 0);
        return baaVar;
    }

    public static baa b(int i, TLRPC.savedDialog saveddialog, ArrayList arrayList) {
        TLRPC.Message message;
        baa baaVar = new baa();
        baaVar.a = gl3.n(saveddialog.peer);
        baaVar.b = saveddialog.pinned;
        baaVar.c = saveddialog.top_message;
        baaVar.f = saveddialog.unread_count;
        baaVar.g = saveddialog.read_inbox_max_id;
        baaVar.h = saveddialog.read_outbox_max_id;
        int i2 = 0;
        while (true) {
            if (i2 >= arrayList.size()) {
                message = null;
                break;
            }
            message = (TLRPC.Message) arrayList.get(i2);
            if (baaVar.c == message.id) {
                break;
            }
            i2++;
        }
        TLRPC.Message message2 = message;
        if (message2 != null) {
            baaVar.d = new ug7(i, message2, null, null, null, null, null, false, false, 0L, false, false, true, 0);
        }
        return baaVar;
    }

    public final int c() {
        TLRPC.Message message;
        ug7 ug7Var = this.d;
        return (ug7Var == null || (message = ug7Var.k) == null) ? this.j : (message.flags & 32768) != 0 ? message.edit_date : message.date;
    }

    public final boolean d() {
        TLRPC.Message message;
        ug7 ug7Var = this.d;
        return (ug7Var == null || (message = ug7Var.k) == null || !(message.action instanceof TLRPC.TL_messageActionHistoryClear)) ? false : true;
    }
}
