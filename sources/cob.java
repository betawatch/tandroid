// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class cob {
    public final int a;
    public final long b;
    public final boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public final ArrayList g = new ArrayList();
    public final ArrayList h = new ArrayList();
    public boolean i;
    public final /* synthetic */ nob j;

    public cob(int i, long j, nob nobVar) {
        this.j = nobVar;
        this.a = i;
        this.b = j;
        this.c = j == aee.h(i).e();
        d();
    }

    public final boolean a() {
        return (this.c || this.j.h(this.b)) && this.f && this.h.size() < wp7.w1(this.a).r4.G.f();
    }

    public final hob b(int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i2 >= arrayList.size()) {
                return null;
            }
            hob hobVar = (hob) arrayList.get(i2);
            if (i == hobVar.a) {
                return hobVar;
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
            if (i == ((hob) arrayList.get(i2)).a) {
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
            zgd zgdVar = new zgd();
            zgdVar.peer = wp7.w1(i).n1(j);
            ConnectionsManager.getInstance(i).sendRequest(zgdVar, new sia(this, (byte) 10));
        } else {
            ms7 b0 = ms7.b0(i);
            b0.a.b(new xo6((Object) b0, j, (Object) new u59(this, b), (byte) 17));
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
            hob hobVar = (hob) obj;
            hashMap.put(Integer.valueOf(hobVar.a), hobVar);
        }
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            Integer num = (Integer) obj2;
            num.intValue();
            hob hobVar2 = (hob) hashMap.get(num);
            if (hobVar2 != null) {
                arrayList3.add(hobVar2);
            }
        }
        arrayList2.clear();
        arrayList2.addAll(arrayList3);
    }

    public final void f() {
        mhd mhdVar = new mhd();
        mhdVar.order = new ArrayList<>();
        int i = this.a;
        mhdVar.peer = wp7.w1(i).n1(this.b);
        mhdVar.order = new ArrayList<>();
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            mhdVar.order.add(Integer.valueOf(((hob) obj).a));
        }
        ConnectionsManager.getInstance(i).sendRequest(mhdVar, null);
    }

    public final void g(boolean z) {
        int i = this.a;
        ms7 b0 = ms7.b0(i);
        iv3 iv3Var = b0.a;
        long j = this.b;
        iv3Var.b(new tr7(b0, j, this.h, (byte) 2));
        if (z) {
            q28.f(i).k(q28.p3, Long.valueOf(j), this);
        }
    }
}
