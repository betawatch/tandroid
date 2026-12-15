// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class m2a {
    public long a;
    public boolean b;
    public int c;
    public db7 d;
    public int e;
    public long f;
    public long g;
    public long h;
    public boolean i;
    public int j;
    public int k;

    public static m2a a(int i, TLRPC.Message message) {
        m2a m2aVar = new m2a();
        m2aVar.a = db7.R1(ilc.h(i).e(), message);
        m2aVar.b = false;
        m2aVar.c = message.id;
        m2aVar.d = new db7(i, message, null, null, null, null, null, false, false, 0L, false, false, true, 0);
        return m2aVar;
    }

    public static m2a b(int i, TLRPC.savedDialog saveddialog, ArrayList arrayList) {
        TLRPC.Message message;
        m2a m2aVar = new m2a();
        m2aVar.a = si3.n(saveddialog.peer);
        m2aVar.b = saveddialog.pinned;
        m2aVar.c = saveddialog.top_message;
        m2aVar.f = saveddialog.unread_count;
        m2aVar.g = saveddialog.read_inbox_max_id;
        m2aVar.h = saveddialog.read_outbox_max_id;
        int i2 = 0;
        while (true) {
            if (i2 >= arrayList.size()) {
                message = null;
                break;
            }
            message = (TLRPC.Message) arrayList.get(i2);
            if (m2aVar.c == message.id) {
                break;
            }
            i2++;
        }
        TLRPC.Message message2 = message;
        if (message2 != null) {
            m2aVar.d = new db7(i, message2, null, null, null, null, null, false, false, 0L, false, false, true, 0);
        }
        return m2aVar;
    }

    public final int c() {
        TLRPC.Message message;
        db7 db7Var = this.d;
        return (db7Var == null || (message = db7Var.k) == null) ? this.j : (message.flags & 32768) != 0 ? message.edit_date : message.date;
    }

    public final boolean d() {
        TLRPC.Message message;
        db7 db7Var = this.d;
        return (db7Var == null || (message = db7Var.k) == null || !(message.action instanceof TLRPC.TL_messageActionHistoryClear)) ? false : true;
    }
}
