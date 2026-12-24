// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_account_saveMusic;
import org.telegram.tlgen.TLMethod_users_getSavedMusic;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class kq7 {
    public final int a;
    public final long b;
    public final ArrayList c = new ArrayList();
    public int d;
    public boolean e;
    public boolean f;

    public kq7(int i, long j) {
        this.a = i;
        this.b = j;
    }

    public final TLRPC.Document a() {
        fi7 fi7Var;
        ArrayList arrayList = this.c;
        if (arrayList.isEmpty() || (fi7Var = (fi7) arrayList.get(0)) == null) {
            return null;
        }
        return fi7Var.I0();
    }

    public final void b() {
        if (this.f || this.e) {
            return;
        }
        this.f = true;
        TLMethod_users_getSavedMusic tLMethod_users_getSavedMusic = new TLMethod_users_getSavedMusic();
        int i = this.a;
        tLMethod_users_getSavedMusic.id = pq7.v1(i).r1(this.b);
        tLMethod_users_getSavedMusic.offset = this.c.size();
        tLMethod_users_getSavedMusic.limit = 30;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_users_getSavedMusic, new uk5(this, (byte) 13));
    }

    public final void c(int i, int i2) {
        TLRPC.Document a = a();
        ArrayList arrayList = this.c;
        fi7 fi7Var = (fi7) arrayList.get(i2);
        fi7 fi7Var2 = (fi7) arrayList.get(i);
        arrayList.set(i, fi7Var);
        arrayList.set(i2, fi7Var2);
        if (a() != a) {
            e();
        }
        fi7 fi7Var3 = i2 == 0 ? null : (fi7) arrayList.get(i2 - 1);
        TLRPC.Document I0 = fi7Var2.I0();
        TLRPC.Document I02 = fi7Var3 == null ? null : fi7Var3.I0();
        TLMethod_account_saveMusic tLMethod_account_saveMusic = new TLMethod_account_saveMusic();
        if (I0 == null) {
            return;
        }
        TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
        tLMethod_account_saveMusic.id = tL_inputDocument;
        tL_inputDocument.id = I0.id;
        tL_inputDocument.access_hash = I0.access_hash;
        byte[] bArr = I0.file_reference;
        tL_inputDocument.file_reference = bArr;
        if (bArr == null) {
            tL_inputDocument.file_reference = new byte[0];
        }
        if (I02 != null) {
            TLRPC.TL_inputDocument tL_inputDocument2 = new TLRPC.TL_inputDocument();
            tLMethod_account_saveMusic.after_id = tL_inputDocument2;
            tL_inputDocument2.id = I02.id;
            tL_inputDocument2.access_hash = I02.access_hash;
            byte[] bArr2 = I02.file_reference;
            tL_inputDocument2.file_reference = bArr2;
            if (bArr2 == null) {
                tL_inputDocument2.file_reference = new byte[0];
            }
        }
        tLMethod_account_saveMusic.unsave = false;
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_account_saveMusic, null);
    }

    public final fi7 d(TLRPC.Document document) {
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.id = yxa.p();
        int i = this.a;
        pq7 v1 = pq7.v1(i);
        long j = this.b;
        tL_message.peer_id = v1.B1(j);
        tL_message.from_id = pq7.v1(i).B1(j);
        TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
        tL_message.media = tL_messageMediaDocument;
        tL_messageMediaDocument.document = document;
        fi7 fi7Var = new fi7(i, tL_message, false, false);
        fi7Var.L(true);
        return fi7Var;
    }

    public final void e() {
        TLRPC.Document a = a();
        int i = this.a;
        pq7 v1 = pq7.v1(i);
        long j = this.b;
        TLRPC.UserFull b2 = v1.b2(j);
        if (b2 == null) {
            return;
        }
        int i2 = b2.flags2;
        if (a == null) {
            b2.flags2 = i2 & (-2097153);
            b2.saved_music = null;
        } else {
            b2.flags2 = i2 | TLObject.FLAG_21;
            b2.saved_music = a;
        }
        et7.a0(i).p2(b2, false);
        hwc.h(i).u(true);
        j38.f(i).k(j38.c4, Long.valueOf(j));
    }
}
