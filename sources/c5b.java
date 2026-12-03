// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class c5b extends noc {
    public final Context a;
    public final int b;
    public final boolean c;
    public final int d;
    public final rtb e;
    public final long f;
    public pc9 g;
    public d25 h;
    public final ArrayList i = new ArrayList();

    public c5b(Context context, int i, boolean z, long j, int i2, rtb rtbVar) {
        this.a = context;
        this.b = i;
        this.c = z;
        this.d = i2;
        this.e = rtbVar;
        this.f = j;
        i();
    }

    @Override // noc
    public final void b(View view, int i, int i2) {
        pc9 pc9Var = this.g;
        if (pc9Var != null) {
            pc9Var.K(view);
        }
    }

    @Override // noc
    public final View d(int i) {
        b5b b5bVar = new b5b(this.a, this.c, this.f, i, this.b, this.d, this.e);
        if (this.g != null) {
            b5bVar.setClipChildren(false);
            b5bVar.setClipToPadding(false);
            pfc pfcVar = b5bVar.a;
            pfcVar.setClipToPadding(false);
            pfcVar.z1(ol.M(12.0f), ol.M(16.0f), false);
            pfcVar.g3.r = false;
            pfcVar.setCaptureSectionsDecoratorAllowed(true);
            pfcVar.setOverScrollMode(0);
            d25 d25Var = this.h;
            if (d25Var != null) {
                d25Var.b(pfcVar);
            }
        }
        return b5bVar;
    }

    @Override // noc
    public final int e() {
        return this.i.size();
    }

    @Override // noc
    public final CharSequence g(int i) {
        int h = h(i);
        return h != 0 ? h != 1 ? h != 2 ? "" : of6.M0(2131744561, null) : of6.M0(2131744562, null) : of6.M0(2131744563, null);
    }

    @Override // noc
    public final int h(int i) {
        if (i < 0) {
            return 0;
        }
        ArrayList arrayList = this.i;
        if (i < arrayList.size()) {
            return ((bec) arrayList.get(i)).A;
        }
        return 0;
    }

    public final void i() {
        ArrayList arrayList = this.i;
        arrayList.clear();
        long j = this.f;
        int i = this.b;
        if (j == 0) {
            b3b v = b3b.v(i, this.c);
            arrayList.add(bec.E(0));
            if (v.K(1)) {
                arrayList.add(bec.E(1));
            }
            if (v.K(2)) {
                arrayList.add(bec.E(2));
                return;
            }
            return;
        }
        iu0 g = iu0.g(i);
        arrayList.add(bec.E(0));
        if (!g.k(j).a[1].isEmpty()) {
            arrayList.add(bec.E(1));
        }
        if (g.k(j).a[2].isEmpty()) {
            return;
        }
        arrayList.add(bec.E(2));
    }
}
