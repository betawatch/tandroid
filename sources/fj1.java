// default package

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class fj1 extends elc {
    public final Activity a;
    public final int b;
    public final int c;
    public final kqb d;
    public final ArrayList e = new ArrayList();
    public final /* synthetic */ gj1 f;

    public fj1(gj1 gj1Var, Activity activity, int i, long j, int i2, kqb kqbVar) {
        this.f = gj1Var;
        this.a = activity;
        this.b = i;
        this.c = i2;
        this.d = kqbVar;
        i();
    }

    @Override // elc
    public final void b(View view, int i, int i2) {
        this.f.b.M(view);
    }

    @Override // elc
    public final View d(int i) {
        return new ej1(this.f, this.a, i, this.b, this.c, new yd((Object) this, i, (byte) 13), this.d);
    }

    @Override // elc
    public final int e() {
        return this.e.size();
    }

    @Override // elc
    public final CharSequence g(int i) {
        int h = h(i);
        return h != 0 ? h != 1 ? "" : sc6.M0(2131748098, null) : sc6.M0(2131748099, null);
    }

    @Override // elc
    public final int h(int i) {
        if (i < 0) {
            return 1;
        }
        ArrayList arrayList = this.e;
        if (i < arrayList.size()) {
            return ((tac) arrayList.get(i)).A;
        }
        return 1;
    }

    public final void i() {
        ArrayList arrayList = this.e;
        arrayList.clear();
        gj1 gj1Var = this.f;
        if (!gj1Var.n.isEmpty()) {
            arrayList.add(tac.D(1));
        }
        if (gj1Var.r.isEmpty()) {
            return;
        }
        arrayList.add(tac.D(0));
    }
}
