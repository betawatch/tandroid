// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class pba {
    public long a;
    public boolean b;
    public int c;
    public fi7 d;
    public int e;
    public long f;
    public long g;
    public long h;
    public boolean i;
    public int j;
    public int k;

    public static pba a(int i, TLRPC.Message message) {
        pba pbaVar = new pba();
        pbaVar.a = fi7.X1(hwc.h(i).e(), message);
        pbaVar.b = false;
        pbaVar.c = message.id;
        pbaVar.d = new fi7(i, message, null, null, null, null, null, false, false, 0L, false, false, true, 0);
        return pbaVar;
    }

    public static pba b(int i, TLRPC.savedDialog saveddialog, ArrayList arrayList) {
        TLRPC.Message message;
        pba pbaVar = new pba();
        pbaVar.a = km3.n(saveddialog.peer);
        pbaVar.b = saveddialog.pinned;
        pbaVar.c = saveddialog.top_message;
        pbaVar.f = saveddialog.unread_count;
        pbaVar.g = saveddialog.read_inbox_max_id;
        pbaVar.h = saveddialog.read_outbox_max_id;
        int i2 = 0;
        while (true) {
            if (i2 >= arrayList.size()) {
                message = null;
                break;
            }
            message = (TLRPC.Message) arrayList.get(i2);
            if (pbaVar.c == message.id) {
                break;
            }
            i2++;
        }
        TLRPC.Message message2 = message;
        if (message2 != null) {
            pbaVar.d = new fi7(i, message2, null, null, null, null, null, false, false, 0L, false, false, true, 0);
        }
        return pbaVar;
    }

    public final int c() {
        TLRPC.Message message;
        fi7 fi7Var = this.d;
        return (fi7Var == null || (message = fi7Var.k) == null) ? this.j : (message.flags & 32768) != 0 ? message.edit_date : message.date;
    }

    public final boolean d() {
        TLRPC.Message message;
        fi7 fi7Var = this.d;
        return (fi7Var == null || (message = fi7Var.k) == null || !(message.action instanceof TLRPC.TL_messageActionHistoryClear)) ? false : true;
    }
}
