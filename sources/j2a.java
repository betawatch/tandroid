// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class j2a {
    public long a;
    public boolean b;
    public int c;
    public ab7 d;
    public int e;
    public long f;
    public long g;
    public long h;
    public boolean i;
    public int j;
    public int k;

    public static j2a a(int i, TLRPC.Message message) {
        j2a j2aVar = new j2a();
        j2aVar.a = ab7.R1(dlc.h(i).e(), message);
        j2aVar.b = false;
        j2aVar.c = message.id;
        j2aVar.d = new ab7(i, message, null, null, null, null, null, false, false, 0L, false, false, true, 0);
        return j2aVar;
    }

    public static j2a b(int i, TLRPC.savedDialog saveddialog, ArrayList arrayList) {
        TLRPC.Message message;
        j2a j2aVar = new j2a();
        j2aVar.a = si3.n(saveddialog.peer);
        j2aVar.b = saveddialog.pinned;
        j2aVar.c = saveddialog.top_message;
        j2aVar.f = saveddialog.unread_count;
        j2aVar.g = saveddialog.read_inbox_max_id;
        j2aVar.h = saveddialog.read_outbox_max_id;
        int i2 = 0;
        while (true) {
            if (i2 >= arrayList.size()) {
                message = null;
                break;
            }
            message = (TLRPC.Message) arrayList.get(i2);
            if (j2aVar.c == message.id) {
                break;
            }
            i2++;
        }
        TLRPC.Message message2 = message;
        if (message2 != null) {
            j2aVar.d = new ab7(i, message2, null, null, null, null, null, false, false, 0L, false, false, true, 0);
        }
        return j2aVar;
    }

    public final int c() {
        TLRPC.Message message;
        ab7 ab7Var = this.d;
        return (ab7Var == null || (message = ab7Var.k) == null) ? this.j : (message.flags & 32768) != 0 ? message.edit_date : message.date;
    }

    public final boolean d() {
        TLRPC.Message message;
        ab7 ab7Var = this.d;
        return (ab7Var == null || (message = ab7Var.k) == null || !(message.action instanceof TLRPC.TL_messageActionHistoryClear)) ? false : true;
    }
}
