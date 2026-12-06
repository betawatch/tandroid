// default package

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class kk1 extends kqc {
    public final Activity a;
    public final int b;
    public final int c;
    public final nvb d;
    public final ArrayList e = new ArrayList();
    public final /* synthetic */ lk1 f;

    public kk1(lk1 lk1Var, Activity activity, int i, long j, int i2, nvb nvbVar) {
        this.f = lk1Var;
        this.a = activity;
        this.b = i;
        this.c = i2;
        this.d = nvbVar;
        i();
    }

    @Override // kqc
    public final void b(View view, int i, int i2) {
        this.f.b.L(view);
    }

    @Override // kqc
    public final View d(int i) {
        return new jk1(this.f, this.a, i, this.b, this.c, new ne((Object) this, i, (byte) 13), this.d);
    }

    @Override // kqc
    public final int e() {
        return this.e.size();
    }

    @Override // kqc
    public final CharSequence g(int i) {
        int h = h(i);
        return h != 0 ? h != 1 ? "" : fg6.M0(2131748096, null) : fg6.M0(2131748097, null);
    }

    @Override // kqc
    public final int h(int i) {
        if (i < 0) {
            return 1;
        }
        ArrayList arrayList = this.e;
        if (i < arrayList.size()) {
            return ((yfc) arrayList.get(i)).A;
        }
        return 1;
    }

    public final void i() {
        ArrayList arrayList = this.e;
        arrayList.clear();
        lk1 lk1Var = this.f;
        if (!lk1Var.n.isEmpty()) {
            arrayList.add(yfc.E(1));
        }
        if (lk1Var.r.isEmpty()) {
            return;
        }
        arrayList.add(yfc.E(0));
    }
}
