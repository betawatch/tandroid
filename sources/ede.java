// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ede {
    public final int a;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean g;
    public final ArrayList b = new ArrayList();
    public final ade f = new ade(this, 0);

    public ede(int i) {
        this.a = i;
        if (this.c || this.d) {
            return;
        }
        this.d = true;
        at7.b0(i).a.b(new ade(this, (byte) 2));
    }

    public final void a() {
        this.b.clear();
        d();
        e38.f(this.a).k(e38.g3, new Object[0]);
        e();
    }

    public final void b(zcc zccVar) {
        ArrayList arrayList;
        int i = 0;
        while (true) {
            arrayList = this.b;
            if (i >= arrayList.size()) {
                break;
            }
            dde ddeVar = (dde) arrayList.get(i);
            if (ddeVar != null && !ddeVar.a && ddeVar.b == zccVar.hash) {
                arrayList.remove(i);
                i--;
            }
            i++;
        }
        if (zccVar.unconfirmed) {
            arrayList.add(new dde(this, zccVar));
        }
        e38.f(this.a).k(e38.g3, new Object[0]);
        e();
        d();
    }

    public final void c(adc adcVar) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                arrayList.add(new dde(this, adcVar));
                e38.f(this.a).k(e38.g3, new Object[0]);
                e();
                d();
                return;
            }
            dde ddeVar = (dde) arrayList.get(i);
            if (ddeVar != null && ddeVar.a && ddeVar.c == adcVar.bot_id) {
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
            at7.b0(this.a).a.b(new ade(this, b));
        }
    }

    public final void e() {
        ade adeVar = this.f;
        an.r(adeVar);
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
            j = Math.min(j, ((dde) obj).a());
        }
        if (j == Long.MAX_VALUE) {
            return;
        }
        an.i3(adeVar, Math.max(0L, j * 1000));
    }

    public final void f(boolean z, ArrayList arrayList, qhe qheVar) {
        ArrayList arrayList2 = new ArrayList(arrayList);
        boolean[] zArr = new boolean[arrayList2.size()];
        qhe[] qheVarArr = new qhe[arrayList2.size()];
        for (int i = 0; i < arrayList2.size(); i++) {
            qheVarArr[i] = new l62(zArr, i, z, (dde) arrayList2.get(i));
        }
        Utilities.B(new io7((Object) this, (Object) zArr, (Object) arrayList2, z, (Object) qheVar, (byte) 25), qheVarArr);
        if (z) {
            HashSet hashSet = new HashSet();
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                hashSet.add(Long.valueOf(((dde) arrayList2.get(i2)).b));
            }
            int i3 = 0;
            while (true) {
                ArrayList arrayList3 = this.b;
                if (i3 >= arrayList3.size()) {
                    break;
                }
                if (hashSet.contains(Long.valueOf(((dde) arrayList3.get(i3)).b))) {
                    arrayList3.remove(i3);
                    i3--;
                }
                i3++;
            }
            if (hashSet.isEmpty()) {
                return;
            }
            d();
            e38.f(this.a).k(e38.g3, new Object[0]);
            e();
        }
    }
}
