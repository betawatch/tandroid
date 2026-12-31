// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class bg7 {
    public final int a;
    public final long b;
    public final ArrayList c = new ArrayList();
    public int d;
    public boolean e;
    public boolean f;

    public bg7(int i, long j) {
        this.a = i;
        this.b = j;
    }

    public final TLRPC.Document a() {
        z77 z77Var;
        ArrayList arrayList = this.c;
        if (arrayList.isEmpty() || (z77Var = (z77) arrayList.get(0)) == null) {
            return null;
        }
        return z77Var.I0();
    }

    public final void b() {
        if (this.f || this.e) {
            return;
        }
        this.f = true;
        nne nneVar = new nne();
        int i = this.a;
        nneVar.id = gg7.w1(i).s1(this.b);
        nneVar.offset = this.c.size();
        nneVar.limit = 30;
        ConnectionsManager.getInstance(i).sendRequest(nneVar, new zg5(this, (byte) 12));
    }

    public final void c(int i, int i2) {
        TLRPC.Document a = a();
        ArrayList arrayList = this.c;
        z77 z77Var = (z77) arrayList.get(i2);
        z77 z77Var2 = (z77) arrayList.get(i);
        arrayList.set(i, z77Var);
        arrayList.set(i2, z77Var2);
        if (a() != a) {
            e();
        }
        z77 z77Var3 = i2 == 0 ? null : (z77) arrayList.get(i2 - 1);
        TLRPC.Document I0 = z77Var2.I0();
        TLRPC.Document I02 = z77Var3 == null ? null : z77Var3.I0();
        yxd yxdVar = new yxd();
        if (I0 == null) {
            return;
        }
        d1c d1cVar = new d1c((byte) 0);
        yxdVar.id = d1cVar;
        d1cVar.id = I0.id;
        d1cVar.access_hash = I0.access_hash;
        byte[] bArr = I0.file_reference;
        d1cVar.file_reference = bArr;
        if (bArr == null) {
            d1cVar.file_reference = new byte[0];
        }
        if (I02 != null) {
            d1c d1cVar2 = new d1c((byte) 0);
            yxdVar.after_id = d1cVar2;
            d1cVar2.id = I02.id;
            d1cVar2.access_hash = I02.access_hash;
            byte[] bArr2 = I02.file_reference;
            d1cVar2.file_reference = bArr2;
            if (bArr2 == null) {
                d1cVar2.file_reference = new byte[0];
            }
        }
        yxdVar.unsave = false;
        ConnectionsManager.getInstance(this.a).sendRequest(yxdVar, null);
    }

    public final z77 d(TLRPC.Document document) {
        thc thcVar = new thc();
        thcVar.id = oia.p();
        int i = this.a;
        gg7 w1 = gg7.w1(i);
        long j = this.b;
        thcVar.peer_id = w1.C1(j);
        thcVar.from_id = gg7.w1(i).C1(j);
        rfc rfcVar = new rfc();
        thcVar.media = rfcVar;
        rfcVar.document = document;
        z77 z77Var = new z77(i, thcVar, false, false);
        z77Var.L(true);
        return z77Var;
    }

    public final void e() {
        TLRPC.Document a = a();
        int i = this.a;
        gg7 w1 = gg7.w1(i);
        long j = this.b;
        t8d c2 = w1.c2(j);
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
        wi7.c0(i).r2(c2, false);
        zhf.h(i).u(true);
        ws7.f(i).k(ws7.c4, Long.valueOf(j));
    }
}
