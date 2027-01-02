// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public class esf {
    public static long g;
    public final o3b a;
    public final int b;
    public final long c;
    public int d;
    public boolean e;
    public final fpf f = new fpf(this, (byte) 1);

    public esf(int i, long j, o3b o3bVar) {
        this.b = i;
        this.a = o3bVar;
        this.c = j;
    }

    public void a(ArrayList arrayList) {
        nmc x = this.a.x(this.c);
        if (x == null || x.stories == null) {
            return;
        }
        int i = 0;
        while (i < x.stories.size()) {
            i = tm6.i(x.stories.get(i).id, i, 1, arrayList);
        }
    }

    public final void b(boolean z) {
        if (this.e == z) {
            return;
        }
        if (z) {
            this.e = true;
            c();
        } else {
            this.e = false;
            pm.r(this.f);
            ConnectionsManager.getInstance(this.b).cancelRequest(this.d, false);
            this.d = 0;
        }
    }

    public final void c() {
        if (this.e) {
            long currentTimeMillis = 10000 - (System.currentTimeMillis() - g);
            if (currentTimeMillis > 0) {
                fpf fpfVar = this.f;
                pm.r(fpfVar);
                pm.i3(fpfVar, currentTimeMillis);
                return;
            }
            if (this.d == 0) {
                ume umeVar = new ume();
                umeVar.id = new ArrayList<>();
                a(umeVar.id);
                if (!umeVar.id.isEmpty()) {
                    int i = this.b;
                    umeVar.peer = rd7.w1(i).n1(this.c);
                    this.d = ConnectionsManager.getInstance(i).sendRequest(umeVar, new fja(this, umeVar, (byte) 28));
                    return;
                }
            }
            this.d = 0;
            this.e = false;
        }
    }

    public boolean d(ArrayList arrayList, ptd ptdVar) {
        byte b = 0;
        if (ptdVar != null && ptdVar.views != null) {
            long j = this.c;
            o3b o3bVar = this.a;
            nmc x = o3bVar.x(j);
            if (x != null && !x.stories.isEmpty()) {
                for (int i = 0; i < ptdVar.views.size(); i++) {
                    for (int i2 = 0; i2 < x.stories.size(); i2++) {
                        if (x.stories.get(i2).id == ((Integer) arrayList.get(i)).intValue()) {
                            x.stories.get(i2).views = ptdVar.views.get(i);
                        }
                    }
                }
                z3b z3bVar = o3bVar.k;
                z3bVar.b.a.b(new y3b(z3bVar, x, b));
                return true;
            }
        }
        return false;
    }
}
