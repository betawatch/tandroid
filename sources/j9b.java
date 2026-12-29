// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class j9b extends ijf {
    public final Context a;
    public final int b;
    public final boolean c;
    public final int d;
    public final ule e;
    public final long f;
    public eh9 g;
    public d65 h;
    public final ArrayList i = new ArrayList();

    public j9b(Context context, int i, boolean z, long j, int i2, ule uleVar) {
        this.a = context;
        this.b = i;
        this.c = z;
        this.d = i2;
        this.e = uleVar;
        this.f = j;
        i();
    }

    @Override // ijf
    public final void b(View view, int i, int i2) {
        eh9 eh9Var = this.g;
        if (eh9Var != null) {
            eh9Var.L(view);
        }
    }

    @Override // ijf
    public final View d(int i) {
        i9b i9bVar = new i9b(this.a, this.c, this.f, i, this.b, this.d, this.e);
        if (this.g != null) {
            i9bVar.setClipChildren(false);
            i9bVar.setClipToPadding(false);
            l8f l8fVar = i9bVar.a;
            l8fVar.setClipToPadding(false);
            l8fVar.A1(nm.M(12.0f), nm.M(16.0f), false);
            l8fVar.j3.r = false;
            l8fVar.setCaptureSectionsDecoratorAllowed(true);
            l8fVar.setOverScrollMode(0);
            d65 d65Var = this.h;
            if (d65Var != null) {
                d65Var.b(l8fVar);
            }
        }
        return i9bVar;
    }

    @Override // ijf
    public final int e() {
        return this.i.size();
    }

    @Override // ijf
    public final CharSequence g(int i) {
        int h = h(i);
        return h != 0 ? h != 1 ? h != 2 ? "" : fj6.M0(2131744338, null) : fj6.M0(2131744339, null) : fj6.M0(2131744340, null);
    }

    @Override // ijf
    public final int h(int i) {
        if (i < 0) {
            return 0;
        }
        ArrayList arrayList = this.i;
        if (i < arrayList.size()) {
            return ((v6f) arrayList.get(i)).A;
        }
        return 0;
    }

    public final void i() {
        ArrayList arrayList = this.i;
        arrayList.clear();
        long j = this.f;
        int i = this.b;
        if (j == 0) {
            h7b v = h7b.v(i, this.c);
            arrayList.add(v6f.F(0));
            if (v.K(1)) {
                arrayList.add(v6f.F(1));
            }
            if (v.K(2)) {
                arrayList.add(v6f.F(2));
                return;
            }
            return;
        }
        bv0 g = bv0.g(i);
        arrayList.add(v6f.F(0));
        if (!g.k(j).a[1].isEmpty()) {
            arrayList.add(v6f.F(1));
        }
        if (g.k(j).a[2].isEmpty()) {
            return;
        }
        arrayList.add(v6f.F(2));
    }
}
