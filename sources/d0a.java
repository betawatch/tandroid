// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class d0a {
    public long a;
    public boolean b;
    public int c;
    public e97 d;
    public int e;
    public long f;
    public long g;
    public long h;
    public boolean i;
    public int j;
    public int k;

    public static d0a a(int i, TLRPC.Message message) {
        d0a d0aVar = new d0a();
        d0aVar.a = e97.R1(nic.h(i).e(), message);
        d0aVar.b = false;
        d0aVar.c = message.id;
        d0aVar.d = new e97(i, message, null, null, null, null, null, false, false, 0L, false, false, true, 0);
        return d0aVar;
    }

    public static d0a b(int i, TLRPC.savedDialog saveddialog, ArrayList arrayList) {
        TLRPC.Message message;
        d0a d0aVar = new d0a();
        d0aVar.a = uh3.n(saveddialog.peer);
        d0aVar.b = saveddialog.pinned;
        d0aVar.c = saveddialog.top_message;
        d0aVar.f = saveddialog.unread_count;
        d0aVar.g = saveddialog.read_inbox_max_id;
        d0aVar.h = saveddialog.read_outbox_max_id;
        int i2 = 0;
        while (true) {
            if (i2 >= arrayList.size()) {
                message = null;
                break;
            }
            message = (TLRPC.Message) arrayList.get(i2);
            if (d0aVar.c == message.id) {
                break;
            }
            i2++;
        }
        TLRPC.Message message2 = message;
        if (message2 != null) {
            d0aVar.d = new e97(i, message2, null, null, null, null, null, false, false, 0L, false, false, true, 0);
        }
        return d0aVar;
    }

    public final int c() {
        TLRPC.Message message;
        e97 e97Var = this.d;
        return (e97Var == null || (message = e97Var.k) == null) ? this.j : (message.flags & 32768) != 0 ? message.edit_date : message.date;
    }

    public final boolean d() {
        TLRPC.Message message;
        e97 e97Var = this.d;
        return (e97Var == null || (message = e97Var.k) == null || !(message.action instanceof TLRPC.TL_messageActionHistoryClear)) ? false : true;
    }
}
