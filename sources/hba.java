// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class hba {
    public long a;
    public boolean b;
    public int c;
    public vh7 d;
    public int e;
    public long f;
    public long g;
    public long h;
    public boolean i;
    public int j;
    public int k;

    public static hba a(int i, TLRPC.Message message) {
        hba hbaVar = new hba();
        hbaVar.a = vh7.X1(mfe.h(i).e(), message);
        hbaVar.b = false;
        hbaVar.c = message.id;
        hbaVar.d = new vh7(i, message, null, null, null, null, null, false, false, 0L, false, false, true, 0);
        return hbaVar;
    }

    public static hba b(int i, TLRPC.savedDialog saveddialog, ArrayList arrayList) {
        TLRPC.Message message;
        hba hbaVar = new hba();
        hbaVar.a = dm3.n(saveddialog.peer);
        hbaVar.b = saveddialog.pinned;
        hbaVar.c = saveddialog.top_message;
        hbaVar.f = saveddialog.unread_count;
        hbaVar.g = saveddialog.read_inbox_max_id;
        hbaVar.h = saveddialog.read_outbox_max_id;
        int i2 = 0;
        while (true) {
            if (i2 >= arrayList.size()) {
                message = null;
                break;
            }
            message = (TLRPC.Message) arrayList.get(i2);
            if (hbaVar.c == message.id) {
                break;
            }
            i2++;
        }
        TLRPC.Message message2 = message;
        if (message2 != null) {
            hbaVar.d = new vh7(i, message2, null, null, null, null, null, false, false, 0L, false, false, true, 0);
        }
        return hbaVar;
    }

    public final int c() {
        TLRPC.Message message;
        vh7 vh7Var = this.d;
        return (vh7Var == null || (message = vh7Var.k) == null) ? this.j : (message.flags & 32768) != 0 ? message.edit_date : message.date;
    }

    public final boolean d() {
        TLRPC.Message message;
        vh7 vh7Var = this.d;
        return (vh7Var == null || (message = vh7Var.k) == null || !(message.action instanceof TLRPC.TL_messageActionHistoryClear)) ? false : true;
    }
}
