// default package

import android.app.Activity;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class d7f {
    public final Activity a;
    public final int b;
    public final wv4 c;
    public final String d;
    public final j8d e;
    public final wie f;
    public final ArrayList g = new ArrayList();
    public final ArrayList h = new ArrayList();
    public final ArrayList i = new ArrayList();
    public final long j;
    public final qzc k;
    public boolean l;
    public y6f m;
    public joe n;
    public u41 o;
    public boolean p;

    public d7f(Activity activity, int i, wv4 wv4Var, String str, j8d j8dVar, wie wieVar) {
        this.a = activity;
        this.b = i;
        this.c = wv4Var;
        this.d = str;
        this.e = j8dVar;
        this.f = wieVar;
        cic cicVar = j8dVar.assigned_to;
        this.j = cicVar == null ? 0L : fj3.n(cicVar);
        gj7 w1 = gj7.w1(i);
        ArrayList arrayList = w1.y;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            yxb yxbVar = (yxb) obj;
            if (fj3.y(yxbVar.id)) {
                b(w1.O0(Long.valueOf(-yxbVar.id)));
            }
        }
        long j = this.j;
        if (j < 0) {
            tub O0 = w1.O0(Long.valueOf(-j));
            if (O0 == null || this.g.contains(O0) || this.h.contains(O0)) {
                return;
            }
            (pe2.V(O0) ? this.g : this.h).add(0, O0);
            return;
        }
        if (j <= 0 || j == b6f.h(i).e()) {
            return;
        }
        qzc b2 = w1.b2(Long.valueOf(this.j));
        if (b2 == null || !b2.bot) {
            this.k = b2;
        } else {
            this.i.add(b2);
        }
    }

    public final void a(ewf ewfVar) {
        ArrayList arrayList = (ArrayList) ewfVar.d;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            b(gj7.w1(this.b).O0(Long.valueOf(((tub) obj).id)));
        }
        ArrayList arrayList2 = (ArrayList) ewfVar.c;
        int size2 = arrayList2.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            qzc qzcVar = (qzc) obj2;
            ArrayList arrayList3 = this.i;
            int size3 = arrayList3.size();
            boolean z = false;
            int i3 = 0;
            while (i3 < size3) {
                Object obj3 = arrayList3.get(i3);
                i3++;
                z |= ((qzc) obj3).id == qzcVar.id;
            }
            if (!z) {
                arrayList3.add(qzcVar);
            }
        }
    }

    public final void b(tub tubVar) {
        if (tubVar == null || !pe2.T(tubVar) || pe2.r0(tubVar) || !pe2.t0(tubVar) || pe2.p0(tubVar)) {
            return;
        }
        if (tubVar.creator || tubVar.admin_rights != null) {
            ArrayList arrayList = pe2.V(tubVar) ? this.g : this.h;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if (((tub) obj).id == tubVar.id) {
                    return;
                }
            }
            arrayList.add(tubVar);
        }
    }
}
