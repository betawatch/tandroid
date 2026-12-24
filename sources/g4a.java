// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class g4a {
    public long a;
    public boolean b;
    public int c;
    public fc7 d;
    public int e;
    public long f;
    public long g;
    public long h;
    public boolean i;
    public int j;
    public int k;

    public static g4a a(int i, TLRPC.Message message) {
        g4a g4aVar = new g4a();
        g4aVar.a = fc7.U1(znc.h(i).e(), message);
        g4aVar.b = false;
        g4aVar.c = message.id;
        g4aVar.d = new fc7(i, message, null, null, null, null, null, false, false, 0L, false, false, true, 0);
        return g4aVar;
    }

    public static g4a b(int i, TLRPC.savedDialog saveddialog, ArrayList arrayList) {
        TLRPC.Message message;
        g4a g4aVar = new g4a();
        g4aVar.a = qi3.n(saveddialog.peer);
        g4aVar.b = saveddialog.pinned;
        g4aVar.c = saveddialog.top_message;
        g4aVar.f = saveddialog.unread_count;
        g4aVar.g = saveddialog.read_inbox_max_id;
        g4aVar.h = saveddialog.read_outbox_max_id;
        int i2 = 0;
        while (true) {
            if (i2 >= arrayList.size()) {
                message = null;
                break;
            }
            message = (TLRPC.Message) arrayList.get(i2);
            if (g4aVar.c == message.id) {
                break;
            }
            i2++;
        }
        TLRPC.Message message2 = message;
        if (message2 != null) {
            g4aVar.d = new fc7(i, message2, null, null, null, null, null, false, false, 0L, false, false, true, 0);
        }
        return g4aVar;
    }

    public final int c() {
        TLRPC.Message message;
        fc7 fc7Var = this.d;
        return (fc7Var == null || (message = fc7Var.k) == null) ? this.j : (message.flags & 32768) != 0 ? message.edit_date : message.date;
    }

    public final boolean d() {
        TLRPC.Message message;
        fc7 fc7Var = this.d;
        return (fc7Var == null || (message = fc7Var.k) == null || !(message.action instanceof TLRPC.TL_messageActionHistoryClear)) ? false : true;
    }
}
