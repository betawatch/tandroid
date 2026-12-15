// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class i9b extends xsc {
    public final Context a;
    public final int b;
    public final boolean c;
    public final int d;
    public final ayb e;
    public final long f;
    public hg9 g;
    public m45 h;
    public final ArrayList i = new ArrayList();

    public i9b(Context context, int i, boolean z, long j, int i2, ayb aybVar) {
        this.a = context;
        this.b = i;
        this.c = z;
        this.d = i2;
        this.e = aybVar;
        this.f = j;
        i();
    }

    @Override // xsc
    public final void b(View view, int i, int i2) {
        hg9 hg9Var = this.g;
        if (hg9Var != null) {
            hg9Var.L(view);
        }
    }

    @Override // xsc
    public final View d(int i) {
        h9b h9bVar = new h9b(this.a, this.c, this.f, i, this.b, this.d, this.e);
        if (this.g != null) {
            h9bVar.setClipChildren(false);
            h9bVar.setClipToPadding(false);
            yjc yjcVar = h9bVar.a;
            yjcVar.setClipToPadding(false);
            yjcVar.z1(bm.M(12.0f), bm.M(16.0f), false);
            yjcVar.h3.r = false;
            yjcVar.setCaptureSectionsDecoratorAllowed(true);
            yjcVar.setOverScrollMode(0);
            m45 m45Var = this.h;
            if (m45Var != null) {
                m45Var.b(yjcVar);
            }
        }
        return h9bVar;
    }

    @Override // xsc
    public final int e() {
        return this.i.size();
    }

    @Override // xsc
    public final CharSequence g(int i) {
        int h = h(i);
        return h != 0 ? h != 1 ? h != 2 ? "" : ii6.M0(2131744478, null) : ii6.M0(2131744479, null) : ii6.M0(2131744480, null);
    }

    @Override // xsc
    public final int h(int i) {
        if (i < 0) {
            return 0;
        }
        ArrayList arrayList = this.i;
        if (i < arrayList.size()) {
            return ((iic) arrayList.get(i)).A;
        }
        return 0;
    }

    public final void i() {
        ArrayList arrayList = this.i;
        arrayList.clear();
        long j = this.f;
        int i = this.b;
        if (j == 0) {
            e7b v = e7b.v(i, this.c);
            arrayList.add(iic.F(0));
            if (v.K(1)) {
                arrayList.add(iic.F(1));
            }
            if (v.K(2)) {
                arrayList.add(iic.F(2));
                return;
            }
            return;
        }
        tu0 g = tu0.g(i);
        arrayList.add(iic.F(0));
        if (!g.k(j).a[1].isEmpty()) {
            arrayList.add(iic.F(1));
        }
        if (g.k(j).a[2].isEmpty()) {
            return;
        }
        arrayList.add(iic.F(2));
    }
}
