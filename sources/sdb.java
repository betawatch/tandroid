// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class sdb {
    public final int a;
    public final long b;
    public final boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public final ArrayList g = new ArrayList();
    public final ArrayList h = new ArrayList();
    public boolean i;
    public final /* synthetic */ deb j;

    public sdb(int i, long j, deb debVar) {
        this.j = debVar;
        this.a = i;
        this.b = j;
        this.c = j == b6f.h(i).e();
        d();
    }

    public final boolean a() {
        return (this.c || this.j.h(this.b)) && this.f && this.h.size() < gj7.w1(this.a).r4.G.f();
    }

    public final xdb b(int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i2 >= arrayList.size()) {
                return null;
            }
            xdb xdbVar = (xdb) arrayList.get(i2);
            if (i == xdbVar.a) {
                return xdbVar;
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
            if (i == ((xdb) arrayList.get(i2)).a) {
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
            hae haeVar = new hae();
            haeVar.peer = gj7.w1(i).n1(j);
            ConnectionsManager.getInstance(i).sendRequest(haeVar, new kpa(this, (byte) 9));
        } else {
            xl7 b0 = xl7.b0(i);
            b0.a.b(new ti6((Object) b0, j, (Object) new fy8(this, b), (byte) 17));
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
            xdb xdbVar = (xdb) obj;
            hashMap.put(Integer.valueOf(xdbVar.a), xdbVar);
        }
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            Integer num = (Integer) obj2;
            num.intValue();
            xdb xdbVar2 = (xdb) hashMap.get(num);
            if (xdbVar2 != null) {
                arrayList3.add(xdbVar2);
            }
        }
        arrayList2.clear();
        arrayList2.addAll(arrayList3);
    }

    public final void f() {
        tae taeVar = new tae();
        taeVar.order = new ArrayList<>();
        int i = this.a;
        taeVar.peer = gj7.w1(i).n1(this.b);
        taeVar.order = new ArrayList<>();
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            taeVar.order.add(Integer.valueOf(((xdb) obj).a));
        }
        ConnectionsManager.getInstance(i).sendRequest(taeVar, null);
    }

    public final void g(boolean z) {
        int i = this.a;
        xl7 b0 = xl7.b0(i);
        is3 is3Var = b0.a;
        long j = this.b;
        is3Var.b(new dl7(b0, j, this.h, (byte) 2));
        if (z) {
            yv7.f(i).k(yv7.p3, Long.valueOf(j), this);
        }
    }
}
