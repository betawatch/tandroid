// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class fw9 {
    public long a;
    public boolean b;
    public int c;
    public s67 d;
    public int e;
    public long f;
    public long g;
    public long h;
    public boolean i;
    public int j;
    public int k;

    public static fw9 a(int i, TLRPC.Message message) {
        fw9 fw9Var = new fw9();
        fw9Var.a = s67.Q1(aec.h(i).e(), message);
        fw9Var.b = false;
        fw9Var.c = message.id;
        fw9Var.d = new s67(i, message, null, null, null, null, null, false, false, 0L, false, false, true, 0);
        return fw9Var;
    }

    public static fw9 b(int i, TLRPC.savedDialog saveddialog, ArrayList arrayList) {
        TLRPC.Message message;
        fw9 fw9Var = new fw9();
        fw9Var.a = fh3.n(saveddialog.peer);
        fw9Var.b = saveddialog.pinned;
        fw9Var.c = saveddialog.top_message;
        fw9Var.f = saveddialog.unread_count;
        fw9Var.g = saveddialog.read_inbox_max_id;
        fw9Var.h = saveddialog.read_outbox_max_id;
        int i2 = 0;
        while (true) {
            if (i2 >= arrayList.size()) {
                message = null;
                break;
            }
            message = (TLRPC.Message) arrayList.get(i2);
            if (fw9Var.c == message.id) {
                break;
            }
            i2++;
        }
        TLRPC.Message message2 = message;
        if (message2 != null) {
            fw9Var.d = new s67(i, message2, null, null, null, null, null, false, false, 0L, false, false, true, 0);
        }
        return fw9Var;
    }

    public final int c() {
        TLRPC.Message message;
        s67 s67Var = this.d;
        return (s67Var == null || (message = s67Var.k) == null) ? this.j : (message.flags & 32768) != 0 ? message.edit_date : message.date;
    }

    public final boolean d() {
        TLRPC.Message message;
        s67 s67Var = this.d;
        return (s67Var == null || (message = s67Var.k) == null || !(message.action instanceof TLRPC.TL_messageActionHistoryClear)) ? false : true;
    }
}
