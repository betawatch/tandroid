// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class gy9 {
    public long a;
    public boolean b;
    public int c;
    public z77 d;
    public int e;
    public long f;
    public long g;
    public long h;
    public boolean i;
    public int j;
    public int k;

    public static gy9 a(int i, TLRPC.Message message) {
        gy9 gy9Var = new gy9();
        gy9Var.a = z77.Q1(dgc.h(i).e(), message);
        gy9Var.b = false;
        gy9Var.c = message.id;
        gy9Var.d = new z77(i, message, null, null, null, null, null, false, false, 0L, false, false, true, 0);
        return gy9Var;
    }

    public static gy9 b(int i, TLRPC.savedDialog saveddialog, ArrayList arrayList) {
        TLRPC.Message message;
        gy9 gy9Var = new gy9();
        gy9Var.a = bh3.n(saveddialog.peer);
        gy9Var.b = saveddialog.pinned;
        gy9Var.c = saveddialog.top_message;
        gy9Var.f = saveddialog.unread_count;
        gy9Var.g = saveddialog.read_inbox_max_id;
        gy9Var.h = saveddialog.read_outbox_max_id;
        int i2 = 0;
        while (true) {
            if (i2 >= arrayList.size()) {
                message = null;
                break;
            }
            message = (TLRPC.Message) arrayList.get(i2);
            if (gy9Var.c == message.id) {
                break;
            }
            i2++;
        }
        TLRPC.Message message2 = message;
        if (message2 != null) {
            gy9Var.d = new z77(i, message2, null, null, null, null, null, false, false, 0L, false, false, true, 0);
        }
        return gy9Var;
    }

    public final int c() {
        TLRPC.Message message;
        z77 z77Var = this.d;
        return (z77Var == null || (message = z77Var.k) == null) ? this.j : (message.flags & 32768) != 0 ? message.edit_date : message.date;
    }

    public final boolean d() {
        TLRPC.Message message;
        z77 z77Var = this.d;
        return (z77Var == null || (message = z77Var.k) == null || !(message.action instanceof TLRPC.TL_messageActionHistoryClear)) ? false : true;
    }
}
