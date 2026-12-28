// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class q7b extends lff {
    public final Context a;
    public final int b;
    public final boolean c;
    public final int d;
    public final wie e;
    public final long f;
    public mf9 g;
    public c65 h;
    public final ArrayList i = new ArrayList();

    public q7b(Context context, int i, boolean z, long j, int i2, wie wieVar) {
        this.a = context;
        this.b = i;
        this.c = z;
        this.d = i2;
        this.e = wieVar;
        this.f = j;
        i();
    }

    @Override // lff
    public final void b(View view, int i, int i2) {
        mf9 mf9Var = this.g;
        if (mf9Var != null) {
            mf9Var.L(view);
        }
    }

    @Override // lff
    public final View d(int i) {
        p7b p7bVar = new p7b(this.a, this.c, this.f, i, this.b, this.d, this.e);
        if (this.g != null) {
            p7bVar.setClipChildren(false);
            p7bVar.setClipToPadding(false);
            t4f t4fVar = p7bVar.a;
            t4fVar.setClipToPadding(false);
            t4fVar.A1(nm.M(12.0f), nm.M(16.0f), false);
            t4fVar.j3.r = false;
            t4fVar.setCaptureSectionsDecoratorAllowed(true);
            t4fVar.setOverScrollMode(0);
            c65 c65Var = this.h;
            if (c65Var != null) {
                c65Var.b(t4fVar);
            }
        }
        return p7bVar;
    }

    @Override // lff
    public final int e() {
        return this.i.size();
    }

    @Override // lff
    public final CharSequence g(int i) {
        int h = h(i);
        return h != 0 ? h != 1 ? h != 2 ? "" : ki6.M0(2131744371, null) : ki6.M0(2131744372, null) : ki6.M0(2131744373, null);
    }

    @Override // lff
    public final int h(int i) {
        if (i < 0) {
            return 0;
        }
        ArrayList arrayList = this.i;
        if (i < arrayList.size()) {
            return ((d3f) arrayList.get(i)).A;
        }
        return 0;
    }

    public final void i() {
        ArrayList arrayList = this.i;
        arrayList.clear();
        long j = this.f;
        int i = this.b;
        if (j == 0) {
            o5b v = o5b.v(i, this.c);
            arrayList.add(d3f.F(0));
            if (v.K(1)) {
                arrayList.add(d3f.F(1));
            }
            if (v.K(2)) {
                arrayList.add(d3f.F(2));
                return;
            }
            return;
        }
        bv0 g = bv0.g(i);
        arrayList.add(d3f.F(0));
        if (!g.k(j).a[1].isEmpty()) {
            arrayList.add(d3f.F(1));
        }
        if (g.k(j).a[2].isEmpty()) {
            return;
        }
        arrayList.add(d3f.F(2));
    }
}
