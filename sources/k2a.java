// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class k2a {
    public long a;
    public boolean b;
    public int c;
    public bb7 d;
    public int e;
    public long f;
    public long g;
    public long h;
    public boolean i;
    public int j;
    public int k;

    public static k2a a(int i, TLRPC.Message message) {
        k2a k2aVar = new k2a();
        k2aVar.a = bb7.R1(glc.h(i).e(), message);
        k2aVar.b = false;
        k2aVar.c = message.id;
        k2aVar.d = new bb7(i, message, null, null, null, null, null, false, false, 0L, false, false, true, 0);
        return k2aVar;
    }

    public static k2a b(int i, TLRPC.savedDialog saveddialog, ArrayList arrayList) {
        TLRPC.Message message;
        k2a k2aVar = new k2a();
        k2aVar.a = si3.n(saveddialog.peer);
        k2aVar.b = saveddialog.pinned;
        k2aVar.c = saveddialog.top_message;
        k2aVar.f = saveddialog.unread_count;
        k2aVar.g = saveddialog.read_inbox_max_id;
        k2aVar.h = saveddialog.read_outbox_max_id;
        int i2 = 0;
        while (true) {
            if (i2 >= arrayList.size()) {
                message = null;
                break;
            }
            message = (TLRPC.Message) arrayList.get(i2);
            if (k2aVar.c == message.id) {
                break;
            }
            i2++;
        }
        TLRPC.Message message2 = message;
        if (message2 != null) {
            k2aVar.d = new bb7(i, message2, null, null, null, null, null, false, false, 0L, false, false, true, 0);
        }
        return k2aVar;
    }

    public final int c() {
        TLRPC.Message message;
        bb7 bb7Var = this.d;
        return (bb7Var == null || (message = bb7Var.k) == null) ? this.j : (message.flags & 32768) != 0 ? message.edit_date : message.date;
    }

    public final boolean d() {
        TLRPC.Message message;
        bb7 bb7Var = this.d;
        return (bb7Var == null || (message = bb7Var.k) == null || !(message.action instanceof TLRPC.TL_messageActionHistoryClear)) ? false : true;
    }
}
