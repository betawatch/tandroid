// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class c3b {
    public final int a;
    public final long b;
    public final boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public final ArrayList g = new ArrayList();
    public final ArrayList h = new ArrayList();
    public boolean i;
    public final /* synthetic */ o3b j;

    public c3b(int i, long j, o3b o3bVar) {
        this.j = o3bVar;
        this.a = i;
        this.b = j;
        this.c = j == yhf.h(i).e();
        d();
    }

    public final boolean a() {
        return (this.c || this.j.h(this.b)) && this.f && this.h.size() < rd7.w1(this.a).r4.H.f();
    }

    public final h3b b(int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i2 >= arrayList.size()) {
                return null;
            }
            h3b h3bVar = (h3b) arrayList.get(i2);
            if (i == h3bVar.a) {
                return h3bVar;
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
            if (i == ((h3b) arrayList.get(i2)).a) {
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
            nme nmeVar = new nme();
            nmeVar.peer = rd7.w1(i).n1(j);
            ConnectionsManager.getInstance(i).sendRequest(nmeVar, new xfa(this, (byte) 9));
        } else {
            hg7 c0 = hg7.c0(i);
            c0.a.b(new vd6((Object) c0, j, (Object) new ur8(this, b), (byte) 16));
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
            h3b h3bVar = (h3b) obj;
            hashMap.put(Integer.valueOf(h3bVar.a), h3bVar);
        }
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            Integer num = (Integer) obj2;
            num.intValue();
            h3b h3bVar2 = (h3b) hashMap.get(num);
            if (h3bVar2 != null) {
                arrayList3.add(h3bVar2);
            }
        }
        arrayList2.clear();
        arrayList2.addAll(arrayList3);
    }

    public final void f() {
        zme zmeVar = new zme();
        zmeVar.order = new ArrayList<>();
        int i = this.a;
        zmeVar.peer = rd7.w1(i).n1(this.b);
        zmeVar.order = new ArrayList<>();
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            zmeVar.order.add(Integer.valueOf(((h3b) obj).a));
        }
        ConnectionsManager.getInstance(i).sendRequest(zmeVar, null);
    }

    public final void g(boolean z) {
        int i = this.a;
        hg7 c0 = hg7.c0(i);
        kp3 kp3Var = c0.a;
        long j = this.b;
        kp3Var.b(new of7(c0, j, this.h, (byte) 2));
        if (z) {
            jq7.f(i).k(jq7.p3, Long.valueOf(j), this);
        }
    }
}
