// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class r6b extends dqc {
    public final Context a;
    public final int b;
    public final boolean c;
    public final int d;
    public final hvb e;
    public final long f;
    public wd9 g;
    public n25 h;
    public final ArrayList i = new ArrayList();

    public r6b(Context context, int i, boolean z, long j, int i2, hvb hvbVar) {
        this.a = context;
        this.b = i;
        this.c = z;
        this.d = i2;
        this.e = hvbVar;
        this.f = j;
        i();
    }

    @Override // dqc
    public final void b(View view, int i, int i2) {
        wd9 wd9Var = this.g;
        if (wd9Var != null) {
            wd9Var.K(view);
        }
    }

    @Override // dqc
    public final View d(int i) {
        q6b q6bVar = new q6b(this.a, this.c, this.f, i, this.b, this.d, this.e);
        if (this.g != null) {
            q6bVar.setClipChildren(false);
            q6bVar.setClipToPadding(false);
            fhc fhcVar = q6bVar.a;
            fhcVar.setClipToPadding(false);
            fhcVar.y1(pl.M(12.0f), pl.M(16.0f), false);
            fhcVar.g3.r = false;
            fhcVar.setCaptureSectionsDecoratorAllowed(true);
            fhcVar.setOverScrollMode(0);
            n25 n25Var = this.h;
            if (n25Var != null) {
                n25Var.b(fhcVar);
            }
        }
        return q6bVar;
    }

    @Override // dqc
    public final int e() {
        return this.i.size();
    }

    @Override // dqc
    public final CharSequence g(int i) {
        int h = h(i);
        return h != 0 ? h != 1 ? h != 2 ? "" : ag6.M0(2131744516, null) : ag6.M0(2131744517, null) : ag6.M0(2131744518, null);
    }

    @Override // dqc
    public final int h(int i) {
        if (i < 0) {
            return 0;
        }
        ArrayList arrayList = this.i;
        if (i < arrayList.size()) {
            return ((rfc) arrayList.get(i)).A;
        }
        return 0;
    }

    public final void i() {
        ArrayList arrayList = this.i;
        arrayList.clear();
        long j = this.f;
        int i = this.b;
        if (j == 0) {
            o4b v = o4b.v(i, this.c);
            arrayList.add(rfc.E(0));
            if (v.K(1)) {
                arrayList.add(rfc.E(1));
            }
            if (v.K(2)) {
                arrayList.add(rfc.E(2));
                return;
            }
            return;
        }
        ju0 g = ju0.g(i);
        arrayList.add(rfc.E(0));
        if (!g.k(j).a[1].isEmpty()) {
            arrayList.add(rfc.E(1));
        }
        if (g.k(j).a[2].isEmpty()) {
            return;
        }
        arrayList.add(rfc.E(2));
    }
}
