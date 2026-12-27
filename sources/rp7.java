// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class rp7 {
    public final int a;
    public final long b;
    public final ArrayList c = new ArrayList();
    public int d;
    public boolean e;
    public boolean f;

    public rp7(int i, long j) {
        this.a = i;
        this.b = j;
    }

    public final TLRPC.Document a() {
        hh7 hh7Var;
        ArrayList arrayList = this.c;
        if (arrayList.isEmpty() || (hh7Var = (hh7) arrayList.get(0)) == null) {
            return null;
        }
        return hh7Var.I0();
    }

    public final void b() {
        if (this.f || this.e) {
            return;
        }
        this.f = true;
        jid jidVar = new jid();
        int i = this.a;
        jidVar.id = wp7.w1(i).s1(this.b);
        jidVar.offset = this.c.size();
        jidVar.limit = 30;
        ConnectionsManager.getInstance(i).sendRequest(jidVar, new jk5(this, (byte) 13));
    }

    public final void c(int i, int i2) {
        TLRPC.Document a = a();
        ArrayList arrayList = this.c;
        hh7 hh7Var = (hh7) arrayList.get(i2);
        hh7 hh7Var2 = (hh7) arrayList.get(i);
        arrayList.set(i, hh7Var);
        arrayList.set(i2, hh7Var2);
        if (a() != a) {
            e();
        }
        hh7 hh7Var3 = i2 == 0 ? null : (hh7) arrayList.get(i2 - 1);
        TLRPC.Document I0 = hh7Var2.I0();
        TLRPC.Document I02 = hh7Var3 == null ? null : hh7Var3.I0();
        osc oscVar = new osc();
        if (I0 == null) {
            return;
        }
        TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
        oscVar.id = tL_inputDocument;
        tL_inputDocument.id = I0.id;
        tL_inputDocument.access_hash = I0.access_hash;
        byte[] bArr = I0.file_reference;
        tL_inputDocument.file_reference = bArr;
        if (bArr == null) {
            tL_inputDocument.file_reference = new byte[0];
        }
        if (I02 != null) {
            TLRPC.TL_inputDocument tL_inputDocument2 = new TLRPC.TL_inputDocument();
            oscVar.after_id = tL_inputDocument2;
            tL_inputDocument2.id = I02.id;
            tL_inputDocument2.access_hash = I02.access_hash;
            byte[] bArr2 = I02.file_reference;
            tL_inputDocument2.file_reference = bArr2;
            if (bArr2 == null) {
                tL_inputDocument2.file_reference = new byte[0];
            }
        }
        oscVar.unsave = false;
        ConnectionsManager.getInstance(this.a).sendRequest(oscVar, null);
    }

    public final hh7 d(TLRPC.Document document) {
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.id = pwa.p();
        int i = this.a;
        wp7 w1 = wp7.w1(i);
        long j = this.b;
        tL_message.peer_id = w1.C1(j);
        tL_message.from_id = wp7.w1(i).C1(j);
        TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
        tL_message.media = tL_messageMediaDocument;
        tL_messageMediaDocument.document = document;
        hh7 hh7Var = new hh7(i, tL_message, false, false);
        hh7Var.L(true);
        return hh7Var;
    }

    public final void e() {
        TLRPC.Document a = a();
        int i = this.a;
        wp7 w1 = wp7.w1(i);
        long j = this.b;
        TLRPC.UserFull c2 = w1.c2(j);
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
        ms7.b0(i).q2(c2, false);
        aee.h(i).u(true);
        q28.f(i).k(q28.c4, Long.valueOf(j));
    }
}
