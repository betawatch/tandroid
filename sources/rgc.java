// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.tl.TL_update;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class rgc {
    public final int a;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean g;
    public final ArrayList b = new ArrayList();
    public final ngc f = new ngc(this, 0);

    public rgc(int i) {
        this.a = i;
        if (this.c || this.d) {
            return;
        }
        this.d = true;
        gk7.a0(i).a.b(new ngc(this, (byte) 2));
    }

    public final void a() {
        this.b.clear();
        d();
        yt7.f(this.a).k(yt7.g3, new Object[0]);
        e();
    }

    public final void b(TL_update.TL_updateNewAuthorization tL_updateNewAuthorization) {
        ArrayList arrayList;
        int i = 0;
        while (true) {
            arrayList = this.b;
            if (i >= arrayList.size()) {
                break;
            }
            qgc qgcVar = (qgc) arrayList.get(i);
            if (qgcVar != null && !qgcVar.a && qgcVar.b == tL_updateNewAuthorization.hash) {
                arrayList.remove(i);
                i--;
            }
            i++;
        }
        if (tL_updateNewAuthorization.unconfirmed) {
            arrayList.add(new qgc(this, tL_updateNewAuthorization));
        }
        yt7.f(this.a).k(yt7.g3, new Object[0]);
        e();
        d();
    }

    public final void c(TL_update.TL_updateNewBotConnection tL_updateNewBotConnection) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                arrayList.add(new qgc(this, tL_updateNewBotConnection));
                yt7.f(this.a).k(yt7.g3, new Object[0]);
                e();
                d();
                return;
            }
            qgc qgcVar = (qgc) arrayList.get(i);
            if (qgcVar != null && qgcVar.a && qgcVar.c == tL_updateNewBotConnection.bot_id) {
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
            gk7.a0(this.a).a.b(new ngc(this, b));
        }
    }

    public final void e() {
        ngc ngcVar = this.f;
        ul.r(ngcVar);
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
            j = Math.min(j, ((qgc) obj).a());
        }
        if (j == Long.MAX_VALUE) {
            return;
        }
        ul.f3(ngcVar, Math.max(0L, j * 1000));
    }

    public final void f(boolean z, ArrayList arrayList, mkc mkcVar) {
        ArrayList arrayList2 = new ArrayList(arrayList);
        boolean[] zArr = new boolean[arrayList2.size()];
        mkc[] mkcVarArr = new mkc[arrayList2.size()];
        for (int i = 0; i < arrayList2.size(); i++) {
            mkcVarArr[i] = new t42(zArr, i, z, (qgc) arrayList2.get(i));
        }
        Utilities.B(new pf7((Object) this, (Object) zArr, (Object) arrayList2, z, (Object) mkcVar, (byte) 24), mkcVarArr);
        if (z) {
            HashSet hashSet = new HashSet();
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                hashSet.add(Long.valueOf(((qgc) arrayList2.get(i2)).b));
            }
            int i3 = 0;
            while (true) {
                ArrayList arrayList3 = this.b;
                if (i3 >= arrayList3.size()) {
                    break;
                }
                if (hashSet.contains(Long.valueOf(((qgc) arrayList3.get(i3)).b))) {
                    arrayList3.remove(i3);
                    i3--;
                }
                i3++;
            }
            if (hashSet.isEmpty()) {
                return;
            }
            d();
            yt7.f(this.a).k(yt7.g3, new Object[0]);
            e();
        }
    }
}
