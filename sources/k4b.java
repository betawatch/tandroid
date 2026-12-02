// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class k4b extends tnc {
    public final Context a;
    public final int b;
    public final boolean c;
    public final int d;
    public final atb e;
    public final long f;
    public zb9 g;
    public j15 h;
    public final ArrayList i = new ArrayList();

    public k4b(Context context, int i, boolean z, long j, int i2, atb atbVar) {
        this.a = context;
        this.b = i;
        this.c = z;
        this.d = i2;
        this.e = atbVar;
        this.f = j;
        i();
    }

    @Override // tnc
    public final void b(View view, int i, int i2) {
        zb9 zb9Var = this.g;
        if (zb9Var != null) {
            zb9Var.L(view);
        }
    }

    @Override // tnc
    public final View d(int i) {
        j4b j4bVar = new j4b(this.a, this.c, this.f, i, this.b, this.d, this.e);
        if (this.g != null) {
            j4bVar.setClipChildren(false);
            j4bVar.setClipToPadding(false);
            vec vecVar = j4bVar.a;
            vecVar.setClipToPadding(false);
            vecVar.y1(gl.M(12.0f), gl.M(16.0f), false);
            vecVar.g3.r = false;
            vecVar.setCaptureSectionsDecoratorAllowed(true);
            vecVar.setOverScrollMode(0);
            j15 j15Var = this.h;
            if (j15Var != null) {
                j15Var.b(vecVar);
            }
        }
        return j4bVar;
    }

    @Override // tnc
    public final int e() {
        return this.i.size();
    }

    @Override // tnc
    public final CharSequence g(int i) {
        int h = h(i);
        return h != 0 ? h != 1 ? h != 2 ? "" : ue6.M0(2131744562, null) : ue6.M0(2131744563, null) : ue6.M0(2131744564, null);
    }

    @Override // tnc
    public final int h(int i) {
        if (i < 0) {
            return 0;
        }
        ArrayList arrayList = this.i;
        if (i < arrayList.size()) {
            return ((hdc) arrayList.get(i)).A;
        }
        return 0;
    }

    public final void i() {
        ArrayList arrayList = this.i;
        arrayList.clear();
        long j = this.f;
        int i = this.b;
        if (j == 0) {
            j2b v = j2b.v(i, this.c);
            arrayList.add(hdc.E(0));
            if (v.K(1)) {
                arrayList.add(hdc.E(1));
            }
            if (v.K(2)) {
                arrayList.add(hdc.E(2));
                return;
            }
            return;
        }
        wt0 g = wt0.g(i);
        arrayList.add(hdc.E(0));
        if (!g.k(j).a[1].isEmpty()) {
            arrayList.add(hdc.E(1));
        }
        if (g.k(j).a[2].isEmpty()) {
            return;
        }
        arrayList.add(hdc.E(2));
    }
}
