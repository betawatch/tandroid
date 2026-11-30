// default package

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class fj1 extends mmc {
    public final Activity a;
    public final int b;
    public final int c;
    public final trb d;
    public final ArrayList e = new ArrayList();
    public final /* synthetic */ gj1 f;

    public fj1(gj1 gj1Var, Activity activity, int i, long j, int i2, trb trbVar) {
        this.f = gj1Var;
        this.a = activity;
        this.b = i;
        this.c = i2;
        this.d = trbVar;
        i();
    }

    @Override // mmc
    public final void b(View view, int i, int i2) {
        this.f.b.M(view);
    }

    @Override // mmc
    public final View d(int i) {
        return new ej1(this.f, this.a, i, this.b, this.c, new zd((Object) this, i, (byte) 13), this.d);
    }

    @Override // mmc
    public final int e() {
        return this.e.size();
    }

    @Override // mmc
    public final CharSequence g(int i) {
        int h = h(i);
        return h != 0 ? h != 1 ? "" : xd6.M0(2131748098, null) : xd6.M0(2131748099, null);
    }

    @Override // mmc
    public final int h(int i) {
        if (i < 0) {
            return 1;
        }
        ArrayList arrayList = this.e;
        if (i < arrayList.size()) {
            return ((acc) arrayList.get(i)).A;
        }
        return 1;
    }

    public final void i() {
        ArrayList arrayList = this.e;
        arrayList.clear();
        gj1 gj1Var = this.f;
        if (!gj1Var.n.isEmpty()) {
            arrayList.add(acc.D(1));
        }
        if (gj1Var.r.isEmpty()) {
            return;
        }
        arrayList.add(acc.D(0));
    }
}
