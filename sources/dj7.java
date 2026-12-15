// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class dj7 {
    public final int a;
    public final long b;
    public final ArrayList c = new ArrayList();
    public int d;
    public boolean e;
    public boolean f;

    public dj7(int i, long j) {
        this.a = i;
        this.b = j;
    }

    public final TLRPC.Document a() {
        xa7 xa7Var;
        ArrayList arrayList = this.c;
        if (arrayList.isEmpty() || (xa7Var = (xa7) arrayList.get(0)) == null) {
            return null;
        }
        return xa7Var.F0();
    }

    public final void b() {
        if (this.f || this.e) {
            return;
        }
        this.f = true;
        TLRPC.TL_getSavedMusic tL_getSavedMusic = new TLRPC.TL_getSavedMusic();
        int i = this.a;
        tL_getSavedMusic.id = ij7.s1(i).o1(this.b);
        tL_getSavedMusic.offset = this.c.size();
        tL_getSavedMusic.limit = 30;
        ConnectionsManager.getInstance(i).sendRequest(tL_getSavedMusic, new p75(this, (byte) 15));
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
        TLRPC.Document F0 = xa7Var2.F0();
        TLRPC.Document F02 = xa7Var3 == null ? null : xa7Var3.F0();
        TLRPC.TL_account_saveMusic tL_account_saveMusic = new TLRPC.TL_account_saveMusic();
        if (F0 == null) {
            return;
        }
        TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
        tL_account_saveMusic.id = tL_inputDocument;
        tL_inputDocument.id = F0.id;
        tL_inputDocument.access_hash = F0.access_hash;
        byte[] bArr = F0.file_reference;
        tL_inputDocument.file_reference = bArr;
        if (bArr == null) {
            tL_inputDocument.file_reference = new byte[0];
        }
        if (F02 != null) {
            tL_account_saveMusic.flags |= 2;
            TLRPC.TL_inputDocument tL_inputDocument2 = new TLRPC.TL_inputDocument();
            tL_account_saveMusic.after_id = tL_inputDocument2;
            tL_inputDocument2.id = F02.id;
            tL_inputDocument2.access_hash = F02.access_hash;
            byte[] bArr2 = F02.file_reference;
            tL_inputDocument2.file_reference = bArr2;
            if (bArr2 == null) {
                tL_inputDocument2.file_reference = new byte[0];
            }
        }
        tL_account_saveMusic.unsave = false;
        ConnectionsManager.getInstance(this.a).sendRequest(tL_account_saveMusic, null);
    }

    public final xa7 d(TLRPC.Document document) {
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.id = doa.p();
        int i = this.a;
        ij7 s1 = ij7.s1(i);
        long j = this.b;
        tL_message.peer_id = s1.y1(j);
        tL_message.from_id = ij7.s1(i).y1(j);
        TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
        tL_message.media = tL_messageMediaDocument;
        tL_messageMediaDocument.document = document;
        xa7 xa7Var = new xa7(i, tL_message, false, false);
        xa7Var.K(true);
        return xa7Var;
    }

    public final void e() {
        TLRPC.Document a = a();
        int i = this.a;
        ij7 s1 = ij7.s1(i);
        long j = this.b;
        TLRPC.UserFull Y1 = s1.Y1(j);
        if (Y1 == null) {
            return;
        }
        int i2 = Y1.flags2;
        if (a == null) {
            Y1.flags2 = i2 & (-2097153);
            Y1.saved_music = null;
        } else {
            Y1.flags2 = i2 | TLObject.FLAG_21;
            Y1.saved_music = a;
        }
        wl7.a0(i).o2(Y1, false);
        wkc.h(i).u(true);
        ov7.f(i).k(ov7.Z3, Long.valueOf(j));
    }
}
