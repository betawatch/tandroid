// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ox9 {
    public long a;
    public boolean b;
    public int c;
    public z77 d;
    public int e;
    public long f;
    public long g;
    public long h;
    public boolean i;
    public int j;
    public int k;

    public static ox9 a(int i, fac facVar) {
        ox9 ox9Var = new ox9();
        ox9Var.a = z77.Y1(zhf.h(i).e(), facVar);
        ox9Var.b = false;
        ox9Var.c = facVar.id;
        ox9Var.d = new z77(i, facVar, null, null, null, null, null, false, false, 0L, false, false, true, 0);
        return ox9Var;
    }

    public static ox9 b(int i, atc atcVar, ArrayList arrayList) {
        fac facVar;
        ox9 ox9Var = new ox9();
        ox9Var.a = nth.n(atcVar.peer);
        ox9Var.b = atcVar.pinned;
        ox9Var.c = atcVar.top_message;
        ox9Var.f = atcVar.unread_count;
        ox9Var.g = atcVar.read_inbox_max_id;
        ox9Var.h = atcVar.read_outbox_max_id;
        int i2 = 0;
        while (true) {
            if (i2 >= arrayList.size()) {
                facVar = null;
                break;
            }
            facVar = (fac) arrayList.get(i2);
            if (ox9Var.c == facVar.id) {
                break;
            }
            i2++;
        }
        fac facVar2 = facVar;
        if (facVar2 != null) {
            ox9Var.d = new z77(i, facVar2, null, null, null, null, null, false, false, 0L, false, false, true, 0);
        }
        return ox9Var;
    }

    public final int c() {
        fac facVar;
        z77 z77Var = this.d;
        return (z77Var == null || (facVar = z77Var.k) == null) ? this.j : (facVar.flags & 32768) != 0 ? facVar.edit_date : facVar.date;
    }

    public final boolean d() {
        fac facVar;
        z77 z77Var = this.d;
        return (z77Var == null || (facVar = z77Var.k) == null || !(facVar.action instanceof bcc)) ? false : true;
    }
}
