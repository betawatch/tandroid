// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class dx9 {
    public long a;
    public boolean b;
    public int c;
    public a77 d;
    public int e;
    public long f;
    public long g;
    public long h;
    public boolean i;
    public int j;
    public int k;

    public static dx9 a(int i, TLRPC.Message message) {
        dx9 dx9Var = new dx9();
        dx9Var.a = a77.Q1(wec.h(i).e(), message);
        dx9Var.b = false;
        dx9Var.c = message.id;
        dx9Var.d = new a77(i, message, null, null, null, null, null, false, false, 0L, false, false, true, 0);
        return dx9Var;
    }

    public static dx9 b(int i, TLRPC.savedDialog saveddialog, ArrayList arrayList) {
        TLRPC.Message message;
        dx9 dx9Var = new dx9();
        dx9Var.a = ig3.n(saveddialog.peer);
        dx9Var.b = saveddialog.pinned;
        dx9Var.c = saveddialog.top_message;
        dx9Var.f = saveddialog.unread_count;
        dx9Var.g = saveddialog.read_inbox_max_id;
        dx9Var.h = saveddialog.read_outbox_max_id;
        int i2 = 0;
        while (true) {
            if (i2 >= arrayList.size()) {
                message = null;
                break;
            }
            message = (TLRPC.Message) arrayList.get(i2);
            if (dx9Var.c == message.id) {
                break;
            }
            i2++;
        }
        TLRPC.Message message2 = message;
        if (message2 != null) {
            dx9Var.d = new a77(i, message2, null, null, null, null, null, false, false, 0L, false, false, true, 0);
        }
        return dx9Var;
    }

    public final int c() {
        TLRPC.Message message;
        a77 a77Var = this.d;
        return (a77Var == null || (message = a77Var.k) == null) ? this.j : (message.flags & 32768) != 0 ? message.edit_date : message.date;
    }

    public final boolean d() {
        TLRPC.Message message;
        a77 a77Var = this.d;
        return (a77Var == null || (message = a77Var.k) == null || !(message.action instanceof TLRPC.TL_messageActionHistoryClear)) ? false : true;
    }
}
