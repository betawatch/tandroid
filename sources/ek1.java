// default package

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class ek1 extends ooc {
    public final Activity a;
    public final int b;
    public final int c;
    public final stb d;
    public final ArrayList e = new ArrayList();
    public final /* synthetic */ fk1 f;

    public ek1(fk1 fk1Var, Activity activity, int i, long j, int i2, stb stbVar) {
        this.f = fk1Var;
        this.a = activity;
        this.b = i;
        this.c = i2;
        this.d = stbVar;
        i();
    }

    @Override // ooc
    public final void b(View view, int i, int i2) {
        this.f.b.K(view);
    }

    @Override // ooc
    public final View d(int i) {
        return new dk1(this.f, this.a, i, this.b, this.c, new ge((Object) this, i, (byte) 13), this.d);
    }

    @Override // ooc
    public final int e() {
        return this.e.size();
    }

    @Override // ooc
    public final CharSequence g(int i) {
        int h = h(i);
        return h != 0 ? h != 1 ? "" : pf6.M0(2131748095, null) : pf6.M0(2131748096, null);
    }

    @Override // ooc
    public final int h(int i) {
        if (i < 0) {
            return 1;
        }
        ArrayList arrayList = this.e;
        if (i < arrayList.size()) {
            return ((cec) arrayList.get(i)).A;
        }
        return 1;
    }

    public final void i() {
        ArrayList arrayList = this.e;
        arrayList.clear();
        fk1 fk1Var = this.f;
        if (!fk1Var.n.isEmpty()) {
            arrayList.add(cec.E(1));
        }
        if (fk1Var.r.isEmpty()) {
            return;
        }
        arrayList.add(cec.E(0));
    }
}
