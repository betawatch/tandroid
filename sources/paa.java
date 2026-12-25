// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class paa {
    public long a;
    public boolean b;
    public int c;
    public qh7 d;
    public int e;
    public long f;
    public long g;
    public long h;
    public boolean i;
    public int j;
    public int k;

    public static paa a(int i, TLRPC.Message message) {
        paa paaVar = new paa();
        paaVar.a = qh7.X1(yuc.h(i).e(), message);
        paaVar.b = false;
        paaVar.c = message.id;
        paaVar.d = new qh7(i, message, null, null, null, null, null, false, false, 0L, false, false, true, 0);
        return paaVar;
    }

    public static paa b(int i, TLRPC.savedDialog saveddialog, ArrayList arrayList) {
        TLRPC.Message message;
        paa paaVar = new paa();
        paaVar.a = im3.n(saveddialog.peer);
        paaVar.b = saveddialog.pinned;
        paaVar.c = saveddialog.top_message;
        paaVar.f = saveddialog.unread_count;
        paaVar.g = saveddialog.read_inbox_max_id;
        paaVar.h = saveddialog.read_outbox_max_id;
        int i2 = 0;
        while (true) {
            if (i2 >= arrayList.size()) {
                message = null;
                break;
            }
            message = (TLRPC.Message) arrayList.get(i2);
            if (paaVar.c == message.id) {
                break;
            }
            i2++;
        }
        TLRPC.Message message2 = message;
        if (message2 != null) {
            paaVar.d = new qh7(i, message2, null, null, null, null, null, false, false, 0L, false, false, true, 0);
        }
        return paaVar;
    }

    public final int c() {
        TLRPC.Message message;
        qh7 qh7Var = this.d;
        return (qh7Var == null || (message = qh7Var.k) == null) ? this.j : (message.flags & 32768) != 0 ? message.edit_date : message.date;
    }

    public final boolean d() {
        TLRPC.Message message;
        qh7 qh7Var = this.d;
        return (qh7Var == null || (message = qh7Var.k) == null || !(message.action instanceof TLRPC.TL_messageActionHistoryClear)) ? false : true;
    }
}
