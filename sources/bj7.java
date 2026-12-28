// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class bj7 {
    public final int a;
    public final long b;
    public final ArrayList c = new ArrayList();
    public int d;
    public boolean e;
    public boolean f;

    public bj7(int i, long j) {
        this.a = i;
        this.b = j;
    }

    public final TLRPC.Document a() {
        xa7 xa7Var;
        ArrayList arrayList = this.c;
        if (arrayList.isEmpty() || (xa7Var = (xa7) arrayList.get(0)) == null) {
            return null;
        }
        return xa7Var.I0();
    }

    public final void b() {
        if (this.f || this.e) {
            return;
        }
        this.f = true;
        pbe pbeVar = new pbe();
        int i = this.a;
        pbeVar.id = gj7.w1(i).s1(this.b);
        pbeVar.offset = this.c.size();
        pbeVar.limit = 30;
        ConnectionsManager.getInstance(i).sendRequest(pbeVar, new wj5(this, (byte) 12));
    }

    public final void c(int i, int i2) {
        TLRPC.Document a = a();
        ArrayList arrayList = this.c;
        xa7 xa7Var = (xa7) arrayList.get(i2);
        xa7 xa7Var2 = (xa7) arrayList.get(i);
        arrayList.set(i, xa7Var);
        arrayList.set(i2, xa7Var2);
        if (a() != a) {
            e();
        }
        xa7 xa7Var3 = i2 == 0 ? null : (xa7) arrayList.get(i2 - 1);
        TLRPC.Document I0 = xa7Var2.I0();
        TLRPC.Document I02 = xa7Var3 == null ? null : xa7Var3.I0();
        bmd bmdVar = new bmd();
        if (I0 == null) {
            return;
        }
        i3c i3cVar = new i3c((byte) 0);
        bmdVar.id = i3cVar;
        i3cVar.id = I0.id;
        i3cVar.access_hash = I0.access_hash;
        byte[] bArr = I0.file_reference;
        i3cVar.file_reference = bArr;
        if (bArr == null) {
            i3cVar.file_reference = new byte[0];
        }
        if (I02 != null) {
            i3c i3cVar2 = new i3c((byte) 0);
            bmdVar.after_id = i3cVar2;
            i3cVar2.id = I02.id;
            i3cVar2.access_hash = I02.access_hash;
            byte[] bArr2 = I02.file_reference;
            i3cVar2.file_reference = bArr2;
            if (bArr2 == null) {
                i3cVar2.file_reference = new byte[0];
            }
        }
        bmdVar.unsave = false;
        ConnectionsManager.getInstance(this.a).sendRequest(bmdVar, null);
    }

    public final xa7 d(TLRPC.Document document) {
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.id = fna.p();
        int i = this.a;
        gj7 w1 = gj7.w1(i);
        long j = this.b;
        tL_message.peer_id = w1.C1(j);
        tL_message.from_id = gj7.w1(i).C1(j);
        TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
        tL_message.media = tL_messageMediaDocument;
        tL_messageMediaDocument.document = document;
        xa7 xa7Var = new xa7(i, tL_message, false, false);
        xa7Var.L(true);
        return xa7Var;
    }

    public final void e() {
        TLRPC.Document a = a();
        int i = this.a;
        gj7 w1 = gj7.w1(i);
        long j = this.b;
        rzc c2 = w1.c2(j);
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
        xl7.b0(i).q2(c2, false);
        b6f.h(i).u(true);
        yv7.f(i).k(yv7.c4, Long.valueOf(j));
    }
}
