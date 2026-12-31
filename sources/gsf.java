// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public class gsf {
    public static long g;
    public final t8b a;
    public final int b;
    public final long c;
    public int d;
    public boolean e;
    public final tof f = new tof(this, (byte) 2);

    public gsf(int i, long j, t8b t8bVar) {
        this.b = i;
        this.a = t8bVar;
        this.c = j;
    }

    public void a(ArrayList arrayList) {
        qnc x = this.a.x(this.c);
        if (x == null || x.stories == null) {
            return;
        }
        int i = 0;
        while (i < x.stories.size()) {
            i = zo6.h(x.stories.get(i).id, i, 1, arrayList);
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
                tof tofVar = this.f;
                pm.r(tofVar);
                pm.i3(tofVar, currentTimeMillis);
                return;
            }
            if (this.d == 0) {
                mme mmeVar = new mme();
                mmeVar.id = new ArrayList<>();
                a(mmeVar.id);
                if (!mmeVar.id.isEmpty()) {
                    int i = this.b;
                    mmeVar.peer = gg7.w1(i).n1(this.c);
                    this.d = ConnectionsManager.getInstance(i).sendRequest(mmeVar, new boa(this, mmeVar, (byte) 28));
                    return;
                }
            }
            this.d = 0;
            this.e = false;
        }
    }

    public boolean d(ArrayList arrayList, ktd ktdVar) {
        byte b = 0;
        if (ktdVar != null && ktdVar.views != null) {
            long j = this.c;
            t8b t8bVar = this.a;
            qnc x = t8bVar.x(j);
            if (x != null && !x.stories.isEmpty()) {
                for (int i = 0; i < ktdVar.views.size(); i++) {
                    for (int i2 = 0; i2 < x.stories.size(); i2++) {
                        if (x.stories.get(i2).id == ((Integer) arrayList.get(i)).intValue()) {
                            x.stories.get(i2).views = ktdVar.views.get(i);
                        }
                    }
                }
                e9b e9bVar = t8bVar.k;
                e9bVar.b.a.b(new d9b(e9bVar, x, b));
                return true;
            }
        }
        return false;
    }
}
