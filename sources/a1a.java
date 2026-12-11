// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class a1a {
    public long a;
    public boolean b;
    public int c;
    public ca7 d;
    public int e;
    public long f;
    public long g;
    public long h;
    public boolean i;
    public int j;
    public int k;

    public static a1a a(int i, TLRPC.Message message) {
        a1a a1aVar = new a1a();
        a1aVar.a = ca7.R1(djc.h(i).e(), message);
        a1aVar.b = false;
        a1aVar.c = message.id;
        a1aVar.d = new ca7(i, message, null, null, null, null, null, false, false, 0L, false, false, true, 0);
        return a1aVar;
    }

    public static a1a b(int i, TLRPC.savedDialog saveddialog, ArrayList arrayList) {
        TLRPC.Message message;
        a1a a1aVar = new a1a();
        a1aVar.a = fi3.n(saveddialog.peer);
        a1aVar.b = saveddialog.pinned;
        a1aVar.c = saveddialog.top_message;
        a1aVar.f = saveddialog.unread_count;
        a1aVar.g = saveddialog.read_inbox_max_id;
        a1aVar.h = saveddialog.read_outbox_max_id;
        int i2 = 0;
        while (true) {
            if (i2 >= arrayList.size()) {
                message = null;
                break;
            }
            message = (TLRPC.Message) arrayList.get(i2);
            if (a1aVar.c == message.id) {
                break;
            }
            i2++;
        }
        TLRPC.Message message2 = message;
        if (message2 != null) {
            a1aVar.d = new ca7(i, message2, null, null, null, null, null, false, false, 0L, false, false, true, 0);
        }
        return a1aVar;
    }

    public final int c() {
        TLRPC.Message message;
        ca7 ca7Var = this.d;
        return (ca7Var == null || (message = ca7Var.k) == null) ? this.j : (message.flags & 32768) != 0 ? message.edit_date : message.date;
    }

    public final boolean d() {
        TLRPC.Message message;
        ca7 ca7Var = this.d;
        return (ca7Var == null || (message = ca7Var.k) == null || !(message.action instanceof TLRPC.TL_messageActionHistoryClear)) ? false : true;
    }
}
