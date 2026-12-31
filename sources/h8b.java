// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class h8b {
    public final int a;
    public final long b;
    public final boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public final ArrayList g = new ArrayList();
    public final ArrayList h = new ArrayList();
    public boolean i;
    public final /* synthetic */ t8b j;

    public h8b(int i, long j, t8b t8bVar) {
        this.j = t8bVar;
        this.a = i;
        this.b = j;
        this.c = j == zhf.h(i).e();
        d();
    }

    public final boolean a() {
        return (this.c || this.j.h(this.b)) && this.f && this.h.size() < gg7.w1(this.a).r4.H.f();
    }

    public final m8b b(int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i2 >= arrayList.size()) {
                return null;
            }
            m8b m8bVar = (m8b) arrayList.get(i2);
            if (i == m8bVar.a) {
                return m8bVar;
            }
            i2++;
        }
    }

    public final int c(int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i2 >= arrayList.size()) {
                return -1;
            }
            if (i == ((m8b) arrayList.get(i2)).a) {
                return i2;
            }
            i2++;
        }
    }

    public final void d() {
        if (this.e || this.f) {
            return;
        }
        byte b = 1;
        this.e = true;
        boolean z = this.d;
        long j = this.b;
        int i = this.a;
        if (z) {
            fme fmeVar = new fme();
            fmeVar.peer = gg7.w1(i).n1(j);
            ConnectionsManager.getInstance(i).sendRequest(fmeVar, new oka(this, (byte) 9));
        } else {
            wi7 c0 = wi7.c0(i);
            c0.a.b(new ag6((Object) c0, j, (Object) new xu8(this, b), (byte) 16));
        }
    }

    public final void e(ArrayList arrayList) {
        HashMap hashMap = new HashMap();
        ArrayList arrayList2 = this.h;
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            m8b m8bVar = (m8b) obj;
            hashMap.put(Integer.valueOf(m8bVar.a), m8bVar);
        }
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            Integer num = (Integer) obj2;
            num.intValue();
            m8b m8bVar2 = (m8b) hashMap.get(num);
            if (m8bVar2 != null) {
                arrayList3.add(m8bVar2);
            }
        }
        arrayList2.clear();
        arrayList2.addAll(arrayList3);
    }

    public final void f() {
        rme rmeVar = new rme();
        rmeVar.order = new ArrayList<>();
        int i = this.a;
        rmeVar.peer = gg7.w1(i).n1(this.b);
        rmeVar.order = new ArrayList<>();
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            rmeVar.order.add(Integer.valueOf(((m8b) obj).a));
        }
        ConnectionsManager.getInstance(i).sendRequest(rmeVar, null);
    }

    public final void g(boolean z) {
        int i = this.a;
        wi7 c0 = wi7.c0(i);
        tq3 tq3Var = c0.a;
        long j = this.b;
        tq3Var.b(new di7(c0, j, this.h, (byte) 2));
        if (z) {
            ws7.f(i).k(ws7.p3, Long.valueOf(j), this);
        }
    }
}
