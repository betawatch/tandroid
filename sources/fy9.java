// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class fy9 {
    public long a;
    public boolean b;
    public int c;
    public a87 d;
    public int e;
    public long f;
    public long g;
    public long h;
    public boolean i;
    public int j;
    public int k;

    public static fy9 a(int i, TLRPC.Message message) {
        fy9 fy9Var = new fy9();
        fy9Var.a = a87.Q1(bgc.h(i).e(), message);
        fy9Var.b = false;
        fy9Var.c = message.id;
        fy9Var.d = new a87(i, message, null, null, null, null, null, false, false, 0L, false, false, true, 0);
        return fy9Var;
    }

    public static fy9 b(int i, TLRPC.savedDialog saveddialog, ArrayList arrayList) {
        TLRPC.Message message;
        fy9 fy9Var = new fy9();
        fy9Var.a = bh3.n(saveddialog.peer);
        fy9Var.b = saveddialog.pinned;
        fy9Var.c = saveddialog.top_message;
        fy9Var.f = saveddialog.unread_count;
        fy9Var.g = saveddialog.read_inbox_max_id;
        fy9Var.h = saveddialog.read_outbox_max_id;
        int i2 = 0;
        while (true) {
            if (i2 >= arrayList.size()) {
                message = null;
                break;
            }
            message = (TLRPC.Message) arrayList.get(i2);
            if (fy9Var.c == message.id) {
                break;
            }
            i2++;
        }
        TLRPC.Message message2 = message;
        if (message2 != null) {
            fy9Var.d = new a87(i, message2, null, null, null, null, null, false, false, 0L, false, false, true, 0);
        }
        return fy9Var;
    }

    public final int c() {
        TLRPC.Message message;
        a87 a87Var = this.d;
        return (a87Var == null || (message = a87Var.k) == null) ? this.j : (message.flags & 32768) != 0 ? message.edit_date : message.date;
    }

    public final boolean d() {
        TLRPC.Message message;
        a87 a87Var = this.d;
        return (a87Var == null || (message = a87Var.k) == null || !(message.action instanceof TLRPC.TL_messageActionHistoryClear)) ? false : true;
    }
}
