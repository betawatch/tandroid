// default package

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class a3b extends g3b {
    public boolean C;
    public boolean D;
    public final String E;
    public int F;
    public final ArrayList G;
    public final ArrayList H;
    public int I;

    public a3b(int i, long j, String str, u2b u2bVar) {
        super(i, j, 4, -1, u2bVar);
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.I = 0;
        this.E = str;
    }

    @Override // g3b
    public final void C(ArrayList arrayList, boolean z) {
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        v1e v1eVar = new v1e();
        v1eVar.order = new ArrayList<>();
        int i = this.c;
        v1eVar.bot = rd7.w1(i).s1(this.d);
        v1eVar.lang_code = this.E;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            Integer num = (Integer) obj;
            n57 f = f(num.intValue());
            if (f != null) {
                v1eVar.order.add(rd7.s5(kdi.a(f.l)));
                arrayList2.add(f);
                arrayList3.add(num);
            }
        }
        ConnectionsManager.getInstance(i).sendRequest(v1eVar, null);
        ArrayList arrayList4 = this.H;
        if (arrayList4.isEmpty()) {
            arrayList4.add(new ArrayList());
        }
        ((ArrayList) arrayList4.get(0)).clear();
        ((ArrayList) arrayList4.get(0)).addAll(arrayList3);
        ArrayList arrayList5 = this.i;
        arrayList5.clear();
        arrayList5.addAll(arrayList2);
    }

    public final void F(ArrayList arrayList) {
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.i;
            if (i >= arrayList2.size()) {
                break;
            }
            n57 n57Var = (n57) arrayList2.get(i);
            int i2 = 0;
            while (true) {
                if (i2 >= arrayList.size()) {
                    break;
                }
                if (rd7.t0(kdi.a(n57Var.l), (fec) arrayList.get(i2))) {
                    arrayList2.remove(i);
                    ArrayList arrayList3 = this.H;
                    if (!arrayList3.isEmpty() && n57Var.j1() < ((ArrayList) arrayList3.get(0)).size()) {
                        ((ArrayList) arrayList3.get(0)).remove(n57Var.j1());
                    }
                    i--;
                } else {
                    i2++;
                }
            }
            i++;
        }
        k1e k1eVar = new k1e();
        int i3 = this.c;
        k1eVar.bot = rd7.w1(i3).s1(this.d);
        k1eVar.lang_code = "";
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            k1eVar.media.add(rd7.s5((fec) arrayList.get(i4)));
        }
        ConnectionsManager.getInstance(i3).sendRequest(k1eVar, null);
        d3b d3bVar = this.q;
        pm.r(d3bVar);
        pm.h3(d3bVar);
    }

    public final void G(c1c c1cVar, nhb nhbVar) {
        ArrayList arrayList;
        n57 n57Var;
        int j1;
        i0d i0dVar;
        int i = 0;
        while (true) {
            arrayList = this.i;
            if (i >= arrayList.size()) {
                n57Var = null;
                i = 0;
                break;
            }
            n57Var = (n57) arrayList.get(i);
            if (c1cVar != null && (i0dVar = n57Var.l) != null && kdi.a(i0dVar) != null) {
                if (!(c1cVar instanceof o1c)) {
                    if ((c1cVar instanceof f1c) && kdi.a(i0dVar).document != null && kdi.a(i0dVar).document.id == ((f1c) c1cVar).id.id) {
                        break;
                    }
                } else if (kdi.a(i0dVar).photo != null && kdi.a(i0dVar).photo.id == ((o1c) c1cVar).id.id) {
                    break;
                }
            }
            i++;
        }
        ArrayList arrayList2 = this.H;
        if (n57Var != null) {
            arrayList.remove(n57Var);
            if (arrayList2.isEmpty()) {
                arrayList2.add(new ArrayList());
            }
            if (i > 0 && i < ((ArrayList) arrayList2.get(0)).size()) {
                ((ArrayList) arrayList2.get(0)).remove(i);
            }
        }
        n57 n57Var2 = new n57(this.c, new z2b(this, this.d, nhbVar));
        a9c a9cVar = n57Var2.k;
        if (n57Var == null) {
            j1 = this.I;
            this.I = j1 + 1;
        } else {
            j1 = n57Var.j1();
        }
        a9cVar.id = j1;
        n57Var2.l.id = j1;
        n57Var2.j = this;
        n57Var2.s0(false);
        if (arrayList2.isEmpty()) {
            arrayList2.add(new ArrayList());
        }
        ((ArrayList) arrayList2.get(0)).add(i, Integer.valueOf(n57Var2.j1()));
        arrayList.add(i, n57Var2);
        d3b d3bVar = this.q;
        pm.r(d3bVar);
        pm.h3(d3bVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean H(Runnable runnable) {
        q1e q1eVar;
        if (this.C || this.D) {
            return false;
        }
        long j = this.d;
        String str = this.E;
        int i = this.c;
        if (str != null) {
            p1e p1eVar = new p1e();
            p1eVar.bot = rd7.w1(i).s1(j);
            p1eVar.lang_code = str;
            q1eVar = p1eVar;
        } else {
            q1e q1eVar2 = new q1e();
            q1eVar2.bot = rd7.w1(i).s1(j);
            q1eVar = q1eVar2;
        }
        this.C = true;
        this.F = ConnectionsManager.getInstance(i).sendRequest(q1eVar, new fja(this, runnable, (byte) 13));
        return true;
    }

    public final void I(nhb nhbVar) {
        n57 n57Var = new n57(this.c, new z2b(this, this.d, nhbVar));
        a9c a9cVar = n57Var.k;
        int i = this.I;
        this.I = i + 1;
        a9cVar.id = i;
        n57Var.l.id = i;
        n57Var.j = this;
        n57Var.s0(false);
        ArrayList arrayList = this.H;
        if (arrayList.isEmpty()) {
            arrayList.add(new ArrayList());
        }
        ((ArrayList) arrayList.get(0)).add(0, Integer.valueOf(n57Var.j1()));
        this.i.add(0, n57Var);
        d3b d3bVar = this.q;
        pm.r(d3bVar);
        pm.h3(d3bVar);
    }

    @Override // g3b
    public final n57 f(int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.i;
            if (i2 >= arrayList.size()) {
                return null;
            }
            if (((n57) arrayList.get(i2)).j1() == i) {
                return (n57) arrayList.get(i2);
            }
            i2++;
        }
    }

    @Override // g3b
    public final int g() {
        return this.i.size();
    }

    @Override // g3b
    public final ArrayList h() {
        return this.H;
    }

    @Override // g3b
    public final int i() {
        return this.i.size();
    }

    @Override // g3b
    public final boolean k() {
        return this.C;
    }

    @Override // g3b
    public final boolean l() {
        return false;
    }

    @Override // g3b
    public final boolean q(int i, List list, boolean z) {
        return H(null);
    }

    @Override // g3b
    public final boolean r(int i) {
        return false;
    }

    @Override // g3b
    public final void j() {
    }

    @Override // g3b
    public final void s() {
    }

    @Override // g3b
    public final void x() {
    }
}
