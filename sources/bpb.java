// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class bpb {
    public final int a;
    public final long b;
    public final boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public final ArrayList g = new ArrayList();
    public final ArrayList h = new ArrayList();
    public boolean i;
    public final /* synthetic */ npb j;

    public bpb(int i, long j, npb npbVar) {
        this.j = npbVar;
        this.a = i;
        this.b = j;
        this.c = j == mfe.h(i).e();
        d();
    }

    public final boolean a() {
        return (this.c || this.j.h(this.b)) && this.f && this.h.size() < kq7.w1(this.a).r4.H.f();
    }

    public final gpb b(int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i2 >= arrayList.size()) {
                return null;
            }
            gpb gpbVar = (gpb) arrayList.get(i2);
            if (i == gpbVar.a) {
                return gpbVar;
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
            if (i == ((gpb) arrayList.get(i2)).a) {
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
            jid jidVar = new jid();
            jidVar.peer = kq7.w1(i).n1(j);
            ConnectionsManager.getInstance(i).sendRequest(jidVar, new sja(this, (byte) 10));
        } else {
            at7 b0 = at7.b0(i);
            b0.a.b(new zo6((Object) b0, j, (Object) new t69(this, b), (byte) 17));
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
            gpb gpbVar = (gpb) obj;
            hashMap.put(Integer.valueOf(gpbVar.a), gpbVar);
        }
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            Integer num = (Integer) obj2;
            num.intValue();
            gpb gpbVar2 = (gpb) hashMap.get(num);
            if (gpbVar2 != null) {
                arrayList3.add(gpbVar2);
            }
        }
        arrayList2.clear();
        arrayList2.addAll(arrayList3);
    }

    public final void f() {
        wid widVar = new wid();
        widVar.order = new ArrayList<>();
        int i = this.a;
        widVar.peer = kq7.w1(i).n1(this.b);
        widVar.order = new ArrayList<>();
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            widVar.order.add(Integer.valueOf(((gpb) obj).a));
        }
        ConnectionsManager.getInstance(i).sendRequest(widVar, null);
    }

    public final void g(boolean z) {
        int i = this.a;
        at7 b0 = at7.b0(i);
        jv3 jv3Var = b0.a;
        long j = this.b;
        jv3Var.b(new hs7(b0, j, this.h, (byte) 2));
        if (z) {
            e38.f(i).k(e38.p3, Long.valueOf(j), this);
        }
    }
}
