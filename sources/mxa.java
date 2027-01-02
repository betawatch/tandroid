// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class mxa extends krf {
    public final Context a;
    public final int b;
    public final boolean c;
    public final int d;
    public final ave e;
    public final long f;
    public b89 g;
    public n15 h;
    public final ArrayList i = new ArrayList();

    public mxa(Context context, int i, boolean z, long j, int i2, ave aveVar) {
        this.a = context;
        this.b = i;
        this.c = z;
        this.d = i2;
        this.e = aveVar;
        this.f = j;
        i();
    }

    @Override // krf
    public final void b(View view, int i, int i2) {
        b89 b89Var = this.g;
        if (b89Var != null) {
            b89Var.L(view);
        }
    }

    @Override // krf
    public final View d(int i) {
        lxa lxaVar = new lxa(this.a, this.c, this.f, i, this.b, this.d, this.e);
        if (this.g != null) {
            lxaVar.setClipChildren(false);
            lxaVar.setClipToPadding(false);
            ogf ogfVar = lxaVar.a;
            ogfVar.setClipToPadding(false);
            ogfVar.A1(pm.M(12.0f), pm.M(16.0f), false);
            ogfVar.j3.r = false;
            ogfVar.setCaptureSectionsDecoratorAllowed(true);
            ogfVar.setOverScrollMode(0);
            n15 n15Var = this.h;
            if (n15Var != null) {
                n15Var.b(ogfVar);
            }
        }
        return lxaVar;
    }

    @Override // krf
    public final int e() {
        return this.i.size();
    }

    @Override // krf
    public final CharSequence g(int i) {
        int h = h(i);
        return h != 0 ? h != 1 ? h != 2 ? "" : md6.M0(2131744326, null) : md6.M0(2131744327, null) : md6.M0(2131744328, null);
    }

    @Override // krf
    public final int h(int i) {
        if (i < 0) {
            return 0;
        }
        ArrayList arrayList = this.i;
        if (i < arrayList.size()) {
            return ((zef) arrayList.get(i)).A;
        }
        return 0;
    }

    public final void i() {
        ArrayList arrayList = this.i;
        arrayList.clear();
        long j = this.f;
        int i = this.b;
        if (j == 0) {
            nva v = nva.v(i, this.c);
            arrayList.add(zef.F(0));
            if (v.K(1)) {
                arrayList.add(zef.F(1));
            }
            if (v.K(2)) {
                arrayList.add(zef.F(2));
                return;
            }
            return;
        }
        nu0 g = nu0.g(i);
        arrayList.add(zef.F(0));
        if (!g.k(j).a[1].isEmpty()) {
            arrayList.add(zef.F(1));
        }
        if (g.k(j).a[2].isEmpty()) {
            return;
        }
        arrayList.add(zef.F(2));
    }
}
