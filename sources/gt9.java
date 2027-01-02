// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class gt9 {
    public long a;
    public boolean b;
    public int c;
    public n57 d;
    public int e;
    public long f;
    public long g;
    public long h;
    public boolean i;
    public int j;
    public int k;

    public static gt9 a(int i, a9c a9cVar) {
        gt9 gt9Var = new gt9();
        gt9Var.a = n57.Y1(yhf.h(i).e(), a9cVar);
        gt9Var.b = false;
        gt9Var.c = a9cVar.id;
        gt9Var.d = new n57(i, a9cVar, null, null, null, null, null, false, false, 0L, false, false, true, 0);
        return gt9Var;
    }

    public static gt9 b(int i, xsc xscVar, ArrayList arrayList) {
        a9c a9cVar;
        gt9 gt9Var = new gt9();
        gt9Var.a = pth.n(xscVar.peer);
        gt9Var.c = xscVar.top_message;
        if (xscVar instanceof zsc) {
            gt9Var.b = ((zsc) xscVar).pinned;
        } else if (xscVar instanceof ysc) {
            ysc yscVar = (ysc) xscVar;
            gt9Var.f = yscVar.unread_count;
            gt9Var.g = yscVar.read_inbox_max_id;
            gt9Var.h = yscVar.read_outbox_max_id;
        }
        int i2 = 0;
        while (true) {
            if (i2 >= arrayList.size()) {
                a9cVar = null;
                break;
            }
            a9cVar = (a9c) arrayList.get(i2);
            if (gt9Var.c == a9cVar.id) {
                break;
            }
            i2++;
        }
        a9c a9cVar2 = a9cVar;
        if (a9cVar2 != null) {
            gt9Var.d = new n57(i, a9cVar2, null, null, null, null, null, false, false, 0L, false, false, true, 0);
        }
        return gt9Var;
    }

    public final int c() {
        a9c a9cVar;
        n57 n57Var = this.d;
        return (n57Var == null || (a9cVar = n57Var.k) == null) ? this.j : (a9cVar.flags & 32768) != 0 ? a9cVar.edit_date : a9cVar.date;
    }

    public final boolean d() {
        a9c a9cVar;
        n57 n57Var = this.d;
        return (n57Var == null || (a9cVar = n57Var.k) == null || !(a9cVar.action instanceof vac)) ? false : true;
    }
}
