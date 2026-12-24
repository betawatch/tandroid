// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.tl.TL_update;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class rlc {
    public final int a;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean g;
    public final ArrayList b = new ArrayList();
    public final nlc f = new nlc(this, 0);

    public rlc(int i) {
        this.a = i;
        if (this.c || this.d) {
            return;
        }
        this.d = true;
        en7.a0(i).a.b(new nlc(this, (byte) 2));
    }

    public final void a() {
        this.b.clear();
        d();
        xw7.f(this.a).k(xw7.g3, new Object[0]);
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
            qlc qlcVar = (qlc) arrayList.get(i);
            if (qlcVar != null && !qlcVar.a && qlcVar.b == tL_updateNewAuthorization.hash) {
                arrayList.remove(i);
                i--;
            }
            i++;
        }
        if (tL_updateNewAuthorization.unconfirmed) {
            arrayList.add(new qlc(this, tL_updateNewAuthorization));
        }
        xw7.f(this.a).k(xw7.g3, new Object[0]);
        e();
        d();
    }

    public final void c(TL_update.TL_updateNewBotConnection tL_updateNewBotConnection) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                arrayList.add(new qlc(this, tL_updateNewBotConnection));
                xw7.f(this.a).k(xw7.g3, new Object[0]);
                e();
                d();
                return;
            }
            qlc qlcVar = (qlc) arrayList.get(i);
            if (qlcVar != null && qlcVar.a && qlcVar.c == tL_updateNewBotConnection.bot_id) {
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
            en7.a0(this.a).a.b(new nlc(this, b));
        }
    }

    public final void e() {
        nlc nlcVar = this.f;
        bm.r(nlcVar);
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
            j = Math.min(j, ((qlc) obj).a());
        }
        if (j == Long.MAX_VALUE) {
            return;
        }
        bm.h3(nlcVar, Math.max(0L, j * 1000));
    }

    public final void f(boolean z, ArrayList arrayList, cqc cqcVar) {
        ArrayList arrayList2 = new ArrayList(arrayList);
        boolean[] zArr = new boolean[arrayList2.size()];
        cqc[] cqcVarArr = new cqc[arrayList2.size()];
        for (int i = 0; i < arrayList2.size(); i++) {
            cqcVarArr[i] = new n42(zArr, i, z, (qlc) arrayList2.get(i));
        }
        Utilities.B(new oi7((Object) this, (Object) zArr, (Object) arrayList2, z, (Object) cqcVar, (byte) 25), cqcVarArr);
        if (z) {
            HashSet hashSet = new HashSet();
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                hashSet.add(Long.valueOf(((qlc) arrayList2.get(i2)).b));
            }
            int i3 = 0;
            while (true) {
                ArrayList arrayList3 = this.b;
                if (i3 >= arrayList3.size()) {
                    break;
                }
                if (hashSet.contains(Long.valueOf(((qlc) arrayList3.get(i3)).b))) {
                    arrayList3.remove(i3);
                    i3--;
                }
                i3++;
            }
            if (hashSet.isEmpty()) {
                return;
            }
            d();
            xw7.f(this.a).k(xw7.g3, new Object[0]);
            e();
        }
    }
}
