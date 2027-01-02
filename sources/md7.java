// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class md7 {
    public final int a;
    public final long b;
    public final ArrayList c = new ArrayList();
    public int d;
    public boolean e;
    public boolean f;

    public md7(int i, long j) {
        this.a = i;
        this.b = j;
    }

    public final dsb a() {
        n57 n57Var;
        ArrayList arrayList = this.c;
        if (arrayList.isEmpty() || (n57Var = (n57) arrayList.get(0)) == null) {
            return null;
        }
        return n57Var.I0();
    }

    public final void b() {
        if (this.f || this.e) {
            return;
        }
        this.f = true;
        vne vneVar = new vne();
        int i = this.a;
        vneVar.id = rd7.w1(i).s1(this.b);
        vneVar.offset = this.c.size();
        vneVar.limit = 30;
        ConnectionsManager.getInstance(i).sendRequest(vneVar, new df5(this, (byte) 12));
    }

    public final void c(int i, int i2) {
        dsb a = a();
        ArrayList arrayList = this.c;
        n57 n57Var = (n57) arrayList.get(i2);
        n57 n57Var2 = (n57) arrayList.get(i);
        arrayList.set(i, n57Var);
        arrayList.set(i2, n57Var2);
        if (a() != a) {
            e();
        }
        n57 n57Var3 = i2 == 0 ? null : (n57) arrayList.get(i2 - 1);
        dsb I0 = n57Var2.I0();
        dsb I02 = n57Var3 == null ? null : n57Var3.I0();
        dyd dydVar = new dyd();
        if (I0 == null) {
            return;
        }
        izb izbVar = new izb((byte) 0);
        dydVar.id = izbVar;
        izbVar.id = I0.id;
        izbVar.access_hash = I0.access_hash;
        byte[] bArr = I0.file_reference;
        izbVar.file_reference = bArr;
        if (bArr == null) {
            izbVar.file_reference = new byte[0];
        }
        if (I02 != null) {
            izb izbVar2 = new izb((byte) 0);
            dydVar.after_id = izbVar2;
            izbVar2.id = I02.id;
            izbVar2.access_hash = I02.access_hash;
            byte[] bArr2 = I02.file_reference;
            izbVar2.file_reference = bArr2;
            if (bArr2 == null) {
                izbVar2.file_reference = new byte[0];
            }
        }
        dydVar.unsave = false;
        ConnectionsManager.getInstance(this.a).sendRequest(dydVar, null);
    }

    public final n57 d(dsb dsbVar) {
        lgc lgcVar = new lgc();
        lgcVar.id = yda.p();
        int i = this.a;
        rd7 w1 = rd7.w1(i);
        long j = this.b;
        lgcVar.peer_id = w1.C1(j);
        lgcVar.from_id = rd7.w1(i).C1(j);
        kec kecVar = new kec();
        lgcVar.media = kecVar;
        kecVar.document = dsbVar;
        n57 n57Var = new n57(i, lgcVar, false, false);
        n57Var.L(true);
        return n57Var;
    }

    public final void e() {
        dsb a = a();
        int i = this.a;
        rd7 w1 = rd7.w1(i);
        long j = this.b;
        x8d c2 = w1.c2(j);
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
        hg7.c0(i).r2(c2, false);
        yhf.h(i).u(true);
        jq7.f(i).k(jq7.c4, Long.valueOf(j));
    }
}
