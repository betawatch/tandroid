// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class sbe {
    public final int a;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean g;
    public final ArrayList b = new ArrayList();
    public final obe f = new obe(this, 0);

    public sbe(int i) {
        this.a = i;
        if (this.c || this.d) {
            return;
        }
        this.d = true;
        ms7.b0(i).a.b(new obe(this, (byte) 2));
    }

    public final void a() {
        this.b.clear();
        d();
        q28.f(this.a).k(q28.g3, new Object[0]);
        e();
    }

    public final void b(rbc rbcVar) {
        ArrayList arrayList;
        int i = 0;
        while (true) {
            arrayList = this.b;
            if (i >= arrayList.size()) {
                break;
            }
            rbe rbeVar = (rbe) arrayList.get(i);
            if (rbeVar != null && !rbeVar.a && rbeVar.b == rbcVar.hash) {
                arrayList.remove(i);
                i--;
            }
            i++;
        }
        if (rbcVar.unconfirmed) {
            arrayList.add(new rbe(this, rbcVar));
        }
        q28.f(this.a).k(q28.g3, new Object[0]);
        e();
        d();
    }

    public final void c(sbc sbcVar) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                arrayList.add(new rbe(this, sbcVar));
                q28.f(this.a).k(q28.g3, new Object[0]);
                e();
                d();
                return;
            }
            rbe rbeVar = (rbe) arrayList.get(i);
            if (rbeVar != null && rbeVar.a && rbeVar.c == sbcVar.bot_id) {
                arrayList.remove(i);
                i--;
            }
            i++;
        }
    }

    public final void d() {
        if (this.g) {
            return;
        }
        byte b = 1;
        if (this.d) {
            this.e = true;
        } else {
            this.g = true;
            ms7.b0(this.a).a.b(new obe(this, b));
        }
    }

    public final void e() {
        obe obeVar = this.f;
        an.r(obeVar);
        ArrayList arrayList = this.b;
        if (arrayList.isEmpty()) {
            return;
        }
        int size = arrayList.size();
        int i = 0;
        long j = Long.MAX_VALUE;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            j = Math.min(j, ((rbe) obj).a());
        }
        if (j == Long.MAX_VALUE) {
            return;
        }
        an.i3(obeVar, Math.max(0L, j * 1000));
    }

    public final void f(boolean z, ArrayList arrayList, ege egeVar) {
        ArrayList arrayList2 = new ArrayList(arrayList);
        boolean[] zArr = new boolean[arrayList2.size()];
        ege[] egeVarArr = new ege[arrayList2.size()];
        for (int i = 0; i < arrayList2.size(); i++) {
            egeVarArr[i] = new k62(zArr, i, z, (rbe) arrayList2.get(i));
        }
        Utilities.B(new un7((Object) this, (Object) zArr, (Object) arrayList2, z, (Object) egeVar, (byte) 25), egeVarArr);
        if (z) {
            HashSet hashSet = new HashSet();
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                hashSet.add(Long.valueOf(((rbe) arrayList2.get(i2)).b));
            }
            int i3 = 0;
            while (true) {
                ArrayList arrayList3 = this.b;
                if (i3 >= arrayList3.size()) {
                    break;
                }
                if (hashSet.contains(Long.valueOf(((rbe) arrayList3.get(i3)).b))) {
                    arrayList3.remove(i3);
                    i3--;
                }
                i3++;
            }
            if (hashSet.isEmpty()) {
                return;
            }
            d();
            q28.f(this.a).k(q28.g3, new Object[0]);
            e();
        }
    }
}
