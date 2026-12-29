// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class hk7 {
    public final int a;
    public final long b;
    public final ArrayList c = new ArrayList();
    public int d;
    public boolean e;
    public boolean f;

    public hk7(int i, long j) {
        this.a = i;
        this.b = j;
    }

    public final TLRPC.Document a() {
        dc7 dc7Var;
        ArrayList arrayList = this.c;
        if (arrayList.isEmpty() || (dc7Var = (dc7) arrayList.get(0)) == null) {
            return null;
        }
        return dc7Var.I0();
    }

    public final void b() {
        if (this.f || this.e) {
            return;
        }
        this.f = true;
        mee meeVar = new mee();
        int i = this.a;
        meeVar.id = mk7.w1(i).s1(this.b);
        meeVar.offset = this.c.size();
        meeVar.limit = 30;
        ConnectionsManager.getInstance(i).sendRequest(meeVar, new yj5(this, (byte) 12));
    }

    public final void c(int i, int i2) {
        TLRPC.Document a = a();
        ArrayList arrayList = this.c;
        dc7 dc7Var = (dc7) arrayList.get(i2);
        dc7 dc7Var2 = (dc7) arrayList.get(i);
        arrayList.set(i, dc7Var);
        arrayList.set(i2, dc7Var2);
        if (a() != a) {
            e();
        }
        dc7 dc7Var3 = i2 == 0 ? null : (dc7) arrayList.get(i2 - 1);
        TLRPC.Document I0 = dc7Var2.I0();
        TLRPC.Document I02 = dc7Var3 == null ? null : dc7Var3.I0();
        wod wodVar = new wod();
        if (I0 == null) {
            return;
        }
        z5c z5cVar = new z5c((byte) 0);
        wodVar.id = z5cVar;
        z5cVar.id = I0.id;
        z5cVar.access_hash = I0.access_hash;
        byte[] bArr = I0.file_reference;
        z5cVar.file_reference = bArr;
        if (bArr == null) {
            z5cVar.file_reference = new byte[0];
        }
        if (I02 != null) {
            z5c z5cVar2 = new z5c((byte) 0);
            wodVar.after_id = z5cVar2;
            z5cVar2.id = I02.id;
            z5cVar2.access_hash = I02.access_hash;
            byte[] bArr2 = I02.file_reference;
            z5cVar2.file_reference = bArr2;
            if (bArr2 == null) {
                z5cVar2.file_reference = new byte[0];
            }
        }
        wodVar.unsave = false;
        ConnectionsManager.getInstance(this.a).sendRequest(wodVar, null);
    }

    public final dc7 d(TLRPC.Document document) {
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.id = apa.p();
        int i = this.a;
        mk7 w1 = mk7.w1(i);
        long j = this.b;
        tL_message.peer_id = w1.C1(j);
        tL_message.from_id = mk7.w1(i).C1(j);
        TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
        tL_message.media = tL_messageMediaDocument;
        tL_messageMediaDocument.document = document;
        dc7 dc7Var = new dc7(i, tL_message, false, false);
        dc7Var.L(true);
        return dc7Var;
    }

    public final void e() {
        TLRPC.Document a = a();
        int i = this.a;
        mk7 w1 = mk7.w1(i);
        long j = this.b;
        l2d c2 = w1.c2(j);
        if (c2 == null) {
            return;
        }
        int i2 = c2.flags2;
        if (a == null) {
            c2.flags2 = i2 & (-2097153);
            c2.saved_music = null;
        } else {
            c2.flags2 = i2 | TLObject.FLAG_21;
            c2.saved_music = a;
        }
        cn7.c0(i).r2(c2, false);
        t9f.h(i).u(true);
        ex7.f(i).k(ex7.c4, Long.valueOf(j));
    }
}
