// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class o7f {
    public final int a;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean g;
    public final ArrayList b = new ArrayList();
    public final k7f f = new k7f(this, 0);

    public o7f(int i) {
        this.a = i;
        if (this.c || this.d) {
            return;
        }
        this.d = true;
        cn7.c0(i).a.b(new k7f(this, (byte) 2));
    }

    public final void a() {
        this.b.clear();
        d();
        ex7.f(this.a).k(ex7.g3, new Object[0]);
        e();
    }

    public final void b(uyc uycVar) {
        ArrayList arrayList;
        int i = 0;
        while (true) {
            arrayList = this.b;
            if (i >= arrayList.size()) {
                break;
            }
            n7f n7fVar = (n7f) arrayList.get(i);
            if (n7fVar != null && !n7fVar.a && n7fVar.b == uycVar.hash) {
                arrayList.remove(i);
                i--;
            }
            i++;
        }
        if (uycVar.unconfirmed) {
            arrayList.add(new n7f(this, uycVar));
        }
        ex7.f(this.a).k(ex7.g3, new Object[0]);
        e();
        d();
    }

    public final void c(vyc vycVar) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                arrayList.add(new n7f(this, vycVar));
                ex7.f(this.a).k(ex7.g3, new Object[0]);
                e();
                d();
                return;
            }
            n7f n7fVar = (n7f) arrayList.get(i);
            if (n7fVar != null && n7fVar.a && n7fVar.c == vycVar.bot_id) {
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
            cn7.c0(this.a).a.b(new k7f(this, b));
        }
    }

    public final void e() {
        k7f k7fVar = this.f;
        nm.r(k7fVar);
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
            j = Math.min(j, ((n7f) obj).a());
        }
        if (j == Long.MAX_VALUE) {
            return;
        }
        nm.i3(k7fVar, Math.max(0L, j * 1000));
    }

    public final void f(boolean z, ArrayList arrayList, ubf ubfVar) {
        ArrayList arrayList2 = new ArrayList(arrayList);
        boolean[] zArr = new boolean[arrayList2.size()];
        ubf[] ubfVarArr = new ubf[arrayList2.size()];
        for (int i = 0; i < arrayList2.size(); i++) {
            ubfVarArr[i] = new o42(zArr, i, z, (n7f) arrayList2.get(i));
        }
        Utilities.C(new li7((Object) this, (Object) zArr, (Object) arrayList2, z, (Object) ubfVar, (byte) 25), ubfVarArr);
        if (z) {
            HashSet hashSet = new HashSet();
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                hashSet.add(Long.valueOf(((n7f) arrayList2.get(i2)).b));
            }
            int i3 = 0;
            while (true) {
                ArrayList arrayList3 = this.b;
                if (i3 >= arrayList3.size()) {
                    break;
                }
                if (hashSet.contains(Long.valueOf(((n7f) arrayList3.get(i3)).b))) {
                    arrayList3.remove(i3);
                    i3--;
                }
                i3++;
            }
            if (hashSet.isEmpty()) {
                return;
            }
            d();
            ex7.f(this.a).k(ex7.g3, new Object[0]);
            e();
        }
    }
}
