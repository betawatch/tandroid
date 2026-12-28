// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class r1a {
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

    public static r1a a(int i, TLRPC.Message message) {
        r1a r1aVar = new r1a();
        r1aVar.a = xa7.Y1(b6f.h(i).e(), message);
        r1aVar.b = false;
        r1aVar.c = message.id;
        r1aVar.d = new xa7(i, message, null, null, null, null, null, false, false, 0L, false, false, true, 0);
        return r1aVar;
    }

    public static r1a b(int i, zlc zlcVar, ArrayList arrayList) {
        TLRPC.Message message;
        r1a r1aVar = new r1a();
        r1aVar.a = fj3.n(zlcVar.peer);
        r1aVar.b = zlcVar.pinned;
        r1aVar.c = zlcVar.top_message;
        r1aVar.f = zlcVar.unread_count;
        r1aVar.g = zlcVar.read_inbox_max_id;
        r1aVar.h = zlcVar.read_outbox_max_id;
        int i2 = 0;
        while (true) {
            if (i2 >= arrayList.size()) {
                message = null;
                break;
            }
            message = (TLRPC.Message) arrayList.get(i2);
            if (r1aVar.c == message.id) {
                break;
            }
            i2++;
        }
        TLRPC.Message message2 = message;
        if (message2 != null) {
            r1aVar.d = new xa7(i, message2, null, null, null, null, null, false, false, 0L, false, false, true, 0);
        }
        return r1aVar;
    }

    public final int c() {
        TLRPC.Message message;
        xa7 xa7Var = this.d;
        return (xa7Var == null || (message = xa7Var.k) == null) ? this.j : (message.flags & 32768) != 0 ? message.edit_date : message.date;
    }

    public final boolean d() {
        TLRPC.Message message;
        xa7 xa7Var = this.d;
        return (xa7Var == null || (message = xa7Var.k) == null || !(message.action instanceof ycc)) ? false : true;
    }
}
