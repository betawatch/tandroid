// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class j1a {
    public long a;
    public boolean b;
    public int c;
    public pa7 d;
    public int e;
    public long f;
    public long g;
    public long h;
    public boolean i;
    public int j;
    public int k;

    public static j1a a(int i, TLRPC.Message message) {
        j1a j1aVar = new j1a();
        j1aVar.a = pa7.R1(njc.h(i).e(), message);
        j1aVar.b = false;
        j1aVar.c = message.id;
        j1aVar.d = new pa7(i, message, null, null, null, null, null, false, false, 0L, false, false, true, 0);
        return j1aVar;
    }

    public static j1a b(int i, TLRPC.savedDialog saveddialog, ArrayList arrayList) {
        TLRPC.Message message;
        j1a j1aVar = new j1a();
        j1aVar.a = gi3.n(saveddialog.peer);
        j1aVar.b = saveddialog.pinned;
        j1aVar.c = saveddialog.top_message;
        j1aVar.f = saveddialog.unread_count;
        j1aVar.g = saveddialog.read_inbox_max_id;
        j1aVar.h = saveddialog.read_outbox_max_id;
        int i2 = 0;
        while (true) {
            if (i2 >= arrayList.size()) {
                message = null;
                break;
            }
            message = (TLRPC.Message) arrayList.get(i2);
            if (j1aVar.c == message.id) {
                break;
            }
            i2++;
        }
        TLRPC.Message message2 = message;
        if (message2 != null) {
            j1aVar.d = new pa7(i, message2, null, null, null, null, null, false, false, 0L, false, false, true, 0);
        }
        return j1aVar;
    }

    public final int c() {
        TLRPC.Message message;
        pa7 pa7Var = this.d;
        return (pa7Var == null || (message = pa7Var.k) == null) ? this.j : (message.flags & 32768) != 0 ? message.edit_date : message.date;
    }

    public final boolean d() {
        TLRPC.Message message;
        pa7 pa7Var = this.d;
        return (pa7Var == null || (message = pa7Var.k) == null || !(message.action instanceof TLRPC.TL_messageActionHistoryClear)) ? false : true;
    }
}
