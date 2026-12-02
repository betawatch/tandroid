// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class d5b extends ooc {
    public final Context a;
    public final int b;
    public final boolean c;
    public final int d;
    public final stb e;
    public final long f;
    public qc9 g;
    public e25 h;
    public final ArrayList i = new ArrayList();

    public d5b(Context context, int i, boolean z, long j, int i2, stb stbVar) {
        this.a = context;
        this.b = i;
        this.c = z;
        this.d = i2;
        this.e = stbVar;
        this.f = j;
        i();
    }

    @Override // ooc
    public final void b(View view, int i, int i2) {
        qc9 qc9Var = this.g;
        if (qc9Var != null) {
            qc9Var.K(view);
        }
    }

    @Override // ooc
    public final View d(int i) {
        c5b c5bVar = new c5b(this.a, this.c, this.f, i, this.b, this.d, this.e);
        if (this.g != null) {
            c5bVar.setClipChildren(false);
            c5bVar.setClipToPadding(false);
            qfc qfcVar = c5bVar.a;
            qfcVar.setClipToPadding(false);
            qfcVar.z1(ol.M(12.0f), ol.M(16.0f), false);
            qfcVar.g3.r = false;
            qfcVar.setCaptureSectionsDecoratorAllowed(true);
            qfcVar.setOverScrollMode(0);
            e25 e25Var = this.h;
            if (e25Var != null) {
                e25Var.b(qfcVar);
            }
        }
        return c5bVar;
    }

    @Override // ooc
    public final int e() {
        return this.i.size();
    }

    @Override // ooc
    public final CharSequence g(int i) {
        int h = h(i);
        return h != 0 ? h != 1 ? h != 2 ? "" : pf6.M0(2131744561, null) : pf6.M0(2131744562, null) : pf6.M0(2131744563, null);
    }

    @Override // ooc
    public final int h(int i) {
        if (i < 0) {
            return 0;
        }
        ArrayList arrayList = this.i;
        if (i < arrayList.size()) {
            return ((cec) arrayList.get(i)).A;
        }
        return 0;
    }

    public final void i() {
        ArrayList arrayList = this.i;
        arrayList.clear();
        long j = this.f;
        int i = this.b;
        if (j == 0) {
            c3b v = c3b.v(i, this.c);
            arrayList.add(cec.E(0));
            if (v.K(1)) {
                arrayList.add(cec.E(1));
            }
            if (v.K(2)) {
                arrayList.add(cec.E(2));
                return;
            }
            return;
        }
        iu0 g = iu0.g(i);
        arrayList.add(cec.E(0));
        if (!g.k(j).a[1].isEmpty()) {
            arrayList.add(cec.E(1));
        }
        if (g.k(j).a[2].isEmpty()) {
            return;
        }
        arrayList.add(cec.E(2));
    }
}
