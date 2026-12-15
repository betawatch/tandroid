// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class g2a {
    public long a;
    public boolean b;
    public int c;
    public xa7 d;
    public int e;
    public long f;
    public long g;
    public long h;
    public boolean i;
    public int j;
    public int k;

    public static g2a a(int i, TLRPC.Message message) {
        g2a g2aVar = new g2a();
        g2aVar.a = xa7.R1(wkc.h(i).e(), message);
        g2aVar.b = false;
        g2aVar.c = message.id;
        g2aVar.d = new xa7(i, message, null, null, null, null, null, false, false, 0L, false, false, true, 0);
        return g2aVar;
    }

    public static g2a b(int i, TLRPC.savedDialog saveddialog, ArrayList arrayList) {
        TLRPC.Message message;
        g2a g2aVar = new g2a();
        g2aVar.a = ri3.n(saveddialog.peer);
        g2aVar.b = saveddialog.pinned;
        g2aVar.c = saveddialog.top_message;
        g2aVar.f = saveddialog.unread_count;
        g2aVar.g = saveddialog.read_inbox_max_id;
        g2aVar.h = saveddialog.read_outbox_max_id;
        int i2 = 0;
        while (true) {
            if (i2 >= arrayList.size()) {
                message = null;
                break;
            }
            message = (TLRPC.Message) arrayList.get(i2);
            if (g2aVar.c == message.id) {
                break;
            }
            i2++;
        }
        TLRPC.Message message2 = message;
        if (message2 != null) {
            g2aVar.d = new xa7(i, message2, null, null, null, null, null, false, false, 0L, false, false, true, 0);
        }
        return g2aVar;
    }

    public final int c() {
        TLRPC.Message message;
        xa7 xa7Var = this.d;
        return (xa7Var == null || (message = xa7Var.k) == null) ? this.j : (message.flags & 32768) != 0 ? message.edit_date : message.date;
    }

    public final boolean d() {
        TLRPC.Message message;
        xa7 xa7Var = this.d;
        return (xa7Var == null || (message = xa7Var.k) == null || !(message.action instanceof TLRPC.TL_messageActionHistoryClear)) ? false : true;
    }
}
