// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class lfb {
    public final int a;
    public final long b;
    public final boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public final ArrayList g = new ArrayList();
    public final ArrayList h = new ArrayList();
    public boolean i;
    public final /* synthetic */ xfb j;

    public lfb(int i, long j, xfb xfbVar) {
        this.j = xfbVar;
        this.a = i;
        this.b = j;
        this.c = j == t9f.h(i).e();
        d();
    }

    public final boolean a() {
        return (this.c || this.j.h(this.b)) && this.f && this.h.size() < mk7.w1(this.a).r4.H.f();
    }

    public final qfb b(int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i2 >= arrayList.size()) {
                return null;
            }
            qfb qfbVar = (qfb) arrayList.get(i2);
            if (i == qfbVar.a) {
                return qfbVar;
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
            if (i == ((qfb) arrayList.get(i2)).a) {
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
            ede edeVar = new ede();
            edeVar.peer = mk7.w1(i).n1(j);
            ConnectionsManager.getInstance(i).sendRequest(edeVar, new dra(this, (byte) 9));
        } else {
            cn7 c0 = cn7.c0(i);
            c0.a.b(new oj6((Object) c0, j, (Object) new xz8(this, b), (byte) 17));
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
            qfb qfbVar = (qfb) obj;
            hashMap.put(Integer.valueOf(qfbVar.a), qfbVar);
        }
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            Integer num = (Integer) obj2;
            num.intValue();
            qfb qfbVar2 = (qfb) hashMap.get(num);
            if (qfbVar2 != null) {
                arrayList3.add(qfbVar2);
            }
        }
        arrayList2.clear();
        arrayList2.addAll(arrayList3);
    }

    public final void f() {
        qde qdeVar = new qde();
        qdeVar.order = new ArrayList<>();
        int i = this.a;
        qdeVar.peer = mk7.w1(i).n1(this.b);
        qdeVar.order = new ArrayList<>();
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            qdeVar.order.add(Integer.valueOf(((qfb) obj).a));
        }
        ConnectionsManager.getInstance(i).sendRequest(qdeVar, null);
    }

    public final void g(boolean z) {
        int i = this.a;
        cn7 c0 = cn7.c0(i);
        js3 js3Var = c0.a;
        long j = this.b;
        js3Var.b(new im7(c0, j, this.h, (byte) 2));
        if (z) {
            ex7.f(i).k(ex7.p3, Long.valueOf(j), this);
        }
    }
}
