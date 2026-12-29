// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class m3a {
    public long a;
    public boolean b;
    public int c;
    public dc7 d;
    public int e;
    public long f;
    public long g;
    public long h;
    public boolean i;
    public int j;
    public int k;

    public static m3a a(int i, TLRPC.Message message) {
        m3a m3aVar = new m3a();
        m3aVar.a = dc7.Y1(t9f.h(i).e(), message);
        m3aVar.b = false;
        m3aVar.c = message.id;
        m3aVar.d = new dc7(i, message, null, null, null, null, null, false, false, 0L, false, false, true, 0);
        return m3aVar;
    }

    public static m3a b(int i, roc rocVar, ArrayList arrayList) {
        TLRPC.Message message;
        m3a m3aVar = new m3a();
        m3aVar.a = gj3.n(rocVar.peer);
        m3aVar.b = rocVar.pinned;
        m3aVar.c = rocVar.top_message;
        m3aVar.f = rocVar.unread_count;
        m3aVar.g = rocVar.read_inbox_max_id;
        m3aVar.h = rocVar.read_outbox_max_id;
        int i2 = 0;
        while (true) {
            if (i2 >= arrayList.size()) {
                message = null;
                break;
            }
            message = (TLRPC.Message) arrayList.get(i2);
            if (m3aVar.c == message.id) {
                break;
            }
            i2++;
        }
        TLRPC.Message message2 = message;
        if (message2 != null) {
            m3aVar.d = new dc7(i, message2, null, null, null, null, null, false, false, 0L, false, false, true, 0);
        }
        return m3aVar;
    }

    public final int c() {
        TLRPC.Message message;
        dc7 dc7Var = this.d;
        return (dc7Var == null || (message = dc7Var.k) == null) ? this.j : (message.flags & 32768) != 0 ? message.edit_date : message.date;
    }

    public final boolean d() {
        TLRPC.Message message;
        dc7 dc7Var = this.d;
        return (dc7Var == null || (message = dc7Var.k) == null || !(message.action instanceof qfc)) ? false : true;
    }
}
