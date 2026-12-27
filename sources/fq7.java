// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class fq7 {
    public final int a;
    public final long b;
    public final ArrayList c = new ArrayList();
    public int d;
    public boolean e;
    public boolean f;

    public fq7(int i, long j) {
        this.a = i;
        this.b = j;
    }

    public final TLRPC.Document a() {
        vh7 vh7Var;
        ArrayList arrayList = this.c;
        if (arrayList.isEmpty() || (vh7Var = (vh7) arrayList.get(0)) == null) {
            return null;
        }
        return vh7Var.I0();
    }

    public final void b() {
        if (this.f || this.e) {
            return;
        }
        this.f = true;
        tjd tjdVar = new tjd();
        int i = this.a;
        tjdVar.id = kq7.w1(i).s1(this.b);
        tjdVar.offset = this.c.size();
        tjdVar.limit = 30;
        ConnectionsManager.getInstance(i).sendRequest(tjdVar, new lk5(this, (byte) 13));
    }

    public final void c(int i, int i2) {
        TLRPC.Document a = a();
        ArrayList arrayList = this.c;
        vh7 vh7Var = (vh7) arrayList.get(i2);
        vh7 vh7Var2 = (vh7) arrayList.get(i);
        arrayList.set(i, vh7Var);
        arrayList.set(i2, vh7Var2);
        if (a() != a) {
            e();
        }
        vh7 vh7Var3 = i2 == 0 ? null : (vh7) arrayList.get(i2 - 1);
        TLRPC.Document I0 = vh7Var2.I0();
        TLRPC.Document I02 = vh7Var3 == null ? null : vh7Var3.I0();
        wtc wtcVar = new wtc();
        if (I0 == null) {
            return;
        }
        TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
        wtcVar.id = tL_inputDocument;
        tL_inputDocument.id = I0.id;
        tL_inputDocument.access_hash = I0.access_hash;
        byte[] bArr = I0.file_reference;
        tL_inputDocument.file_reference = bArr;
        if (bArr == null) {
            tL_inputDocument.file_reference = new byte[0];
        }
        if (I02 != null) {
            TLRPC.TL_inputDocument tL_inputDocument2 = new TLRPC.TL_inputDocument();
            wtcVar.after_id = tL_inputDocument2;
            tL_inputDocument2.id = I02.id;
            tL_inputDocument2.access_hash = I02.access_hash;
            byte[] bArr2 = I02.file_reference;
            tL_inputDocument2.file_reference = bArr2;
            if (bArr2 == null) {
                tL_inputDocument2.file_reference = new byte[0];
            }
        }
        wtcVar.unsave = false;
        ConnectionsManager.getInstance(this.a).sendRequest(wtcVar, null);
    }

    public final vh7 d(TLRPC.Document document) {
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.id = pxa.p();
        int i = this.a;
        kq7 w1 = kq7.w1(i);
        long j = this.b;
        tL_message.peer_id = w1.C1(j);
        tL_message.from_id = kq7.w1(i).C1(j);
        TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
        tL_message.media = tL_messageMediaDocument;
        tL_messageMediaDocument.document = document;
        vh7 vh7Var = new vh7(i, tL_message, false, false);
        vh7Var.L(true);
        return vh7Var;
    }

    public final void e() {
        TLRPC.Document a = a();
        int i = this.a;
        kq7 w1 = kq7.w1(i);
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
        at7.b0(i).q2(c2, false);
        mfe.h(i).u(true);
        e38.f(i).k(e38.c4, Long.valueOf(j));
    }
}
