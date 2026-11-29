// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class f2b extends plc {
    public final Context a;
    public final int b;
    public final boolean c;
    public final int d;
    public final wqb e;
    public final long f;
    public y99 g;
    public o05 h;
    public final ArrayList i = new ArrayList();

    public f2b(Context context, int i, boolean z, long j, int i2, wqb wqbVar) {
        this.a = context;
        this.b = i;
        this.c = z;
        this.d = i2;
        this.e = wqbVar;
        this.f = j;
        i();
    }

    @Override // plc
    public final void b(View view, int i, int i2) {
        y99 y99Var = this.g;
        if (y99Var != null) {
            y99Var.M(view);
        }
    }

    @Override // plc
    public final View d(int i) {
        e2b e2bVar = new e2b(this.a, this.c, this.f, i, this.b, this.d, this.e);
        if (this.g != null) {
            e2bVar.setClipChildren(false);
            e2bVar.setClipToPadding(false);
            scc sccVar = e2bVar.a;
            sccVar.setClipToPadding(false);
            sccVar.u1(hm.L(12.0f), hm.L(16.0f), false);
            sccVar.g3.r = false;
            sccVar.setCaptureSectionsDecoratorAllowed(true);
            sccVar.setOverScrollMode(0);
            o05 o05Var = this.h;
            if (o05Var != null) {
                o05Var.b(sccVar);
            }
        }
        return e2bVar;
    }

    @Override // plc
    public final int e() {
        return this.i.size();
    }

    @Override // plc
    public final CharSequence g(int i) {
        int h = h(i);
        return h != 0 ? h != 1 ? h != 2 ? "" : nd6.M0(2131744543, null) : nd6.M0(2131744544, null) : nd6.M0(2131744545, null);
    }

    @Override // plc
    public final int h(int i) {
        if (i < 0) {
            return 0;
        }
        ArrayList arrayList = this.i;
        if (i < arrayList.size()) {
            return ((ebc) arrayList.get(i)).A;
        }
        return 0;
    }

    public final void i() {
        ArrayList arrayList = this.i;
        arrayList.clear();
        long j = this.f;
        int i = this.b;
        if (j == 0) {
            e0b v = e0b.v(i, this.c);
            arrayList.add(ebc.D(0));
            if (v.K(1)) {
                arrayList.add(ebc.D(1));
            }
            if (v.K(2)) {
                arrayList.add(ebc.D(2));
                return;
            }
            return;
        }
        ku0 g = ku0.g(i);
        arrayList.add(ebc.D(0));
        if (!g.k(j).a[1].isEmpty()) {
            arrayList.add(ebc.D(1));
        }
        if (g.k(j).a[2].isEmpty()) {
            return;
        }
        arrayList.add(ebc.D(2));
    }
}
