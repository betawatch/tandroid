// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class bjb extends r5d {
    public final Context a;
    public final int b;
    public final boolean c;
    public final int d;
    public final h8c e;
    public final long f;
    public xo9 g;
    public ka5 h;
    public final ArrayList i = new ArrayList();

    public bjb(Context context, int i, boolean z, long j, int i2, h8c h8cVar) {
        this.a = context;
        this.b = i;
        this.c = z;
        this.d = i2;
        this.e = h8cVar;
        this.f = j;
        i();
    }

    @Override // r5d
    public final void b(View view, int i, int i2) {
        xo9 xo9Var = this.g;
        if (xo9Var != null) {
            xo9Var.L(view);
        }
    }

    @Override // r5d
    public final View d(int i) {
        ajb ajbVar = new ajb(this.a, this.c, this.f, i, this.b, this.d, this.e);
        if (this.g != null) {
            ajbVar.setClipChildren(false);
            ajbVar.setClipToPadding(false);
            yuc yucVar = ajbVar.a;
            yucVar.setClipToPadding(false);
            yucVar.A1(cn.M(12.0f), cn.M(16.0f), false);
            yucVar.j3.r = false;
            yucVar.setCaptureSectionsDecoratorAllowed(true);
            yucVar.setOverScrollMode(0);
            ka5 ka5Var = this.h;
            if (ka5Var != null) {
                ka5Var.b(yucVar);
            }
        }
        return ajbVar;
    }

    @Override // r5d
    public final int e() {
        return this.i.size();
    }

    @Override // r5d
    public final CharSequence g(int i) {
        int h = h(i);
        return h != 0 ? h != 1 ? h != 2 ? "" : xo6.M0(2131744368, null) : xo6.M0(2131744369, null) : xo6.M0(2131744370, null);
    }

    @Override // r5d
    public final int h(int i) {
        if (i < 0) {
            return 0;
        }
        ArrayList arrayList = this.i;
        if (i < arrayList.size()) {
            return ((htc) arrayList.get(i)).A;
        }
        return 0;
    }

    public final void i() {
        ArrayList arrayList = this.i;
        arrayList.clear();
        long j = this.f;
        int i = this.b;
        if (j == 0) {
            ygb v = ygb.v(i, this.c);
            arrayList.add(htc.F(0));
            if (v.K(1)) {
                arrayList.add(htc.F(1));
            }
            if (v.K(2)) {
                arrayList.add(htc.F(2));
                return;
            }
            return;
        }
        gw0 g = gw0.g(i);
        arrayList.add(htc.F(0));
        if (!g.k(j).a[1].isEmpty()) {
            arrayList.add(htc.F(1));
        }
        if (g.k(j).a[2].isEmpty()) {
            return;
        }
        arrayList.add(htc.F(2));
    }
}
