// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.tl.TL_update;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class src {
    public final int a;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean g;
    public final ArrayList b = new ArrayList();
    public final orc f = new orc(this, 0);

    public src(int i) {
        this.a = i;
        if (this.c || this.d) {
            return;
        }
        this.d = true;
        sr7.a0(i).a.b(new orc(this, (byte) 2));
    }

    public final void a() {
        this.b.clear();
        d();
        v18.f(this.a).k(v18.g3, new Object[0]);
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
            rrc rrcVar = (rrc) arrayList.get(i);
            if (rrcVar != null && !rrcVar.a && rrcVar.b == tL_updateNewAuthorization.hash) {
                arrayList.remove(i);
                i--;
            }
            i++;
        }
        if (tL_updateNewAuthorization.unconfirmed) {
            arrayList.add(new rrc(this, tL_updateNewAuthorization));
        }
        v18.f(this.a).k(v18.g3, new Object[0]);
        e();
        d();
    }

    public final void c(TL_update.TL_updateNewBotConnection tL_updateNewBotConnection) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                arrayList.add(new rrc(this, tL_updateNewBotConnection));
                v18.f(this.a).k(v18.g3, new Object[0]);
                e();
                d();
                return;
            }
            rrc rrcVar = (rrc) arrayList.get(i);
            if (rrcVar != null && rrcVar.a && rrcVar.c == tL_updateNewBotConnection.bot_id) {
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
            sr7.a0(this.a).a.b(new orc(this, b));
        }
    }

    public final void e() {
        orc orcVar = this.f;
        cm.r(orcVar);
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
            j = Math.min(j, ((rrc) obj).a());
        }
        if (j == Long.MAX_VALUE) {
            return;
        }
        cm.g3(orcVar, Math.max(0L, j * 1000));
    }

    public final void f(boolean z, ArrayList arrayList, yvc yvcVar) {
        ArrayList arrayList2 = new ArrayList(arrayList);
        boolean[] zArr = new boolean[arrayList2.size()];
        yvc[] yvcVarArr = new yvc[arrayList2.size()];
        for (int i = 0; i < arrayList2.size(); i++) {
            yvcVarArr[i] = new v52(zArr, i, z, (rrc) arrayList2.get(i));
        }
        Utilities.B(new bn7((Object) this, (Object) zArr, (Object) arrayList2, z, (Object) yvcVar, (byte) 24), yvcVarArr);
        if (z) {
            HashSet hashSet = new HashSet();
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                hashSet.add(Long.valueOf(((rrc) arrayList2.get(i2)).b));
            }
            int i3 = 0;
            while (true) {
                ArrayList arrayList3 = this.b;
                if (i3 >= arrayList3.size()) {
                    break;
                }
                if (hashSet.contains(Long.valueOf(((rrc) arrayList3.get(i3)).b))) {
                    arrayList3.remove(i3);
                    i3--;
                }
                i3++;
            }
            if (hashSet.isEmpty()) {
                return;
            }
            d();
            v18.f(this.a).k(v18.g3, new Object[0]);
            e();
        }
    }
}
