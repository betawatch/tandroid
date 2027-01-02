// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class sff {
    public final int a;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean g;
    public final ArrayList b = new ArrayList();
    public final off f = new off(this, 0);

    public sff(int i) {
        this.a = i;
        if (this.c || this.d) {
            return;
        }
        this.d = true;
        hg7.c0(i).a.b(new off(this, (byte) 2));
    }

    public final void a() {
        this.b.clear();
        d();
        jq7.f(this.a).k(jq7.g3, new Object[0]);
        e();
    }

    public final void b(g5d g5dVar) {
        ArrayList arrayList;
        int i = 0;
        while (true) {
            arrayList = this.b;
            if (i >= arrayList.size()) {
                break;
            }
            rff rffVar = (rff) arrayList.get(i);
            if (rffVar != null && !rffVar.a && rffVar.b == g5dVar.hash) {
                arrayList.remove(i);
                i--;
            }
            i++;
        }
        if (g5dVar.unconfirmed) {
            arrayList.add(new rff(this, g5dVar));
        }
        jq7.f(this.a).k(jq7.g3, new Object[0]);
        e();
        d();
    }

    public final void c(h5d h5dVar) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                arrayList.add(new rff(this, h5dVar));
                jq7.f(this.a).k(jq7.g3, new Object[0]);
                e();
                d();
                return;
            }
            rff rffVar = (rff) arrayList.get(i);
            if (rffVar != null && rffVar.a && rffVar.c == h5dVar.bot_id) {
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
            hg7.c0(this.a).a.b(new off(this, b));
        }
    }

    public final void e() {
        off offVar = this.f;
        pm.r(offVar);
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
            j = Math.min(j, ((rff) obj).a());
        }
        if (j == Long.MAX_VALUE) {
            return;
        }
        pm.i3(offVar, Math.max(0L, j * 1000));
    }

    public final void f(boolean z, ArrayList arrayList, xjf xjfVar) {
        ArrayList arrayList2 = new ArrayList(arrayList);
        boolean[] zArr = new boolean[arrayList2.size()];
        xjf[] xjfVarArr = new xjf[arrayList2.size()];
        for (int i = 0; i < arrayList2.size(); i++) {
            xjfVarArr[i] = new x22(zArr, i, z, (rff) arrayList2.get(i));
        }
        Utilities.C(new fb7((Object) this, (Object) zArr, (Object) arrayList2, z, (Object) xjfVar, (byte) 25), xjfVarArr);
        if (z) {
            HashSet hashSet = new HashSet();
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                hashSet.add(Long.valueOf(((rff) arrayList2.get(i2)).b));
            }
            int i3 = 0;
            while (true) {
                ArrayList arrayList3 = this.b;
                if (i3 >= arrayList3.size()) {
                    break;
                }
                if (hashSet.contains(Long.valueOf(((rff) arrayList3.get(i3)).b))) {
                    arrayList3.remove(i3);
                    i3--;
                }
                i3++;
            }
            if (hashSet.isEmpty()) {
                return;
            }
            d();
            jq7.f(this.a).k(jq7.g3, new Object[0]);
            e();
        }
    }
}
