// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class o0a {
    public long a;
    public boolean b;
    public int c;
    public k97 d;
    public int e;
    public long f;
    public long g;
    public long h;
    public boolean i;
    public int j;
    public int k;

    public static o0a a(int i, TLRPC.Message message) {
        o0a o0aVar = new o0a();
        o0aVar.a = k97.R1(uic.h(i).e(), message);
        o0aVar.b = false;
        o0aVar.c = message.id;
        o0aVar.d = new k97(i, message, null, null, null, null, null, false, false, 0L, false, false, true, 0);
        return o0aVar;
    }

    public static o0a b(int i, TLRPC.savedDialog saveddialog, ArrayList arrayList) {
        TLRPC.Message message;
        o0a o0aVar = new o0a();
        o0aVar.a = ai3.n(saveddialog.peer);
        o0aVar.b = saveddialog.pinned;
        o0aVar.c = saveddialog.top_message;
        o0aVar.f = saveddialog.unread_count;
        o0aVar.g = saveddialog.read_inbox_max_id;
        o0aVar.h = saveddialog.read_outbox_max_id;
        int i2 = 0;
        while (true) {
            if (i2 >= arrayList.size()) {
                message = null;
                break;
            }
            message = (TLRPC.Message) arrayList.get(i2);
            if (o0aVar.c == message.id) {
                break;
            }
            i2++;
        }
        TLRPC.Message message2 = message;
        if (message2 != null) {
            o0aVar.d = new k97(i, message2, null, null, null, null, null, false, false, 0L, false, false, true, 0);
        }
        return o0aVar;
    }

    public final int c() {
        TLRPC.Message message;
        k97 k97Var = this.d;
        return (k97Var == null || (message = k97Var.k) == null) ? this.j : (message.flags & 32768) != 0 ? message.edit_date : message.date;
    }

    public final boolean d() {
        TLRPC.Message message;
        k97 k97Var = this.d;
        return (k97Var == null || (message = k97Var.k) == null || !(message.action instanceof TLRPC.TL_messageActionHistoryClear)) ? false : true;
    }
}
