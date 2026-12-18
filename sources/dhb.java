// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class dhb extends h3d {
    public final Context a;
    public final int b;
    public final boolean c;
    public final int d;
    public final f6c e;
    public final long f;
    public en9 g;
    public b95 h;
    public final ArrayList i = new ArrayList();

    public dhb(Context context, int i, boolean z, long j, int i2, f6c f6cVar) {
        this.a = context;
        this.b = i;
        this.c = z;
        this.d = i2;
        this.e = f6cVar;
        this.f = j;
        i();
    }

    @Override // h3d
    public final void b(View view, int i, int i2) {
        en9 en9Var = this.g;
        if (en9Var != null) {
            en9Var.L(view);
        }
    }

    @Override // h3d
    public final View d(int i) {
        chb chbVar = new chb(this.a, this.c, this.f, i, this.b, this.d, this.e);
        if (this.g != null) {
            chbVar.setClipChildren(false);
            chbVar.setClipToPadding(false);
            qsc qscVar = chbVar.a;
            qscVar.setClipToPadding(false);
            qscVar.z1(cm.M(12.0f), cm.M(16.0f), false);
            qscVar.k3.r = false;
            qscVar.setCaptureSectionsDecoratorAllowed(true);
            qscVar.setOverScrollMode(0);
            b95 b95Var = this.h;
            if (b95Var != null) {
                b95Var.b(qscVar);
            }
        }
        return chbVar;
    }

    @Override // h3d
    public final int e() {
        return this.i.size();
    }

    @Override // h3d
    public final CharSequence g(int i) {
        int h = h(i);
        return h != 0 ? h != 1 ? h != 2 ? "" : on6.M0(2131744442, null) : on6.M0(2131744443, null) : on6.M0(2131744444, null);
    }

    @Override // h3d
    public final int h(int i) {
        if (i < 0) {
            return 0;
        }
        ArrayList arrayList = this.i;
        if (i < arrayList.size()) {
            return ((zqc) arrayList.get(i)).A;
        }
        return 0;
    }

    public final void i() {
        ArrayList arrayList = this.i;
        arrayList.clear();
        long j = this.f;
        int i = this.b;
        if (j == 0) {
            afb v = afb.v(i, this.c);
            arrayList.add(zqc.F(0));
            if (v.K(1)) {
                arrayList.add(zqc.F(1));
            }
            if (v.K(2)) {
                arrayList.add(zqc.F(2));
                return;
            }
            return;
        }
        hv0 g = hv0.g(i);
        arrayList.add(zqc.F(0));
        if (!g.k(j).a[1].isEmpty()) {
            arrayList.add(zqc.F(1));
        }
        if (g.k(j).a[2].isEmpty()) {
            return;
        }
        arrayList.add(zqc.F(2));
    }
}
