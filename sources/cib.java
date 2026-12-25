// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class cib extends g4d {
    public final Context a;
    public final int b;
    public final boolean c;
    public final int d;
    public final z6c e;
    public final long f;
    public xn9 g;
    public ia5 h;
    public final ArrayList i = new ArrayList();

    public cib(Context context, int i, boolean z, long j, int i2, z6c z6cVar) {
        this.a = context;
        this.b = i;
        this.c = z;
        this.d = i2;
        this.e = z6cVar;
        this.f = j;
        i();
    }

    @Override // g4d
    public final void b(View view, int i, int i2) {
        xn9 xn9Var = this.g;
        if (xn9Var != null) {
            xn9Var.L(view);
        }
    }

    @Override // g4d
    public final View d(int i) {
        bib bibVar = new bib(this.a, this.c, this.f, i, this.b, this.d, this.e);
        if (this.g != null) {
            bibVar.setClipChildren(false);
            bibVar.setClipToPadding(false);
            ptc ptcVar = bibVar.a;
            ptcVar.setClipToPadding(false);
            ptcVar.A1(cn.M(12.0f), cn.M(16.0f), false);
            ptcVar.j3.r = false;
            ptcVar.setCaptureSectionsDecoratorAllowed(true);
            ptcVar.setOverScrollMode(0);
            ia5 ia5Var = this.h;
            if (ia5Var != null) {
                ia5Var.b(ptcVar);
            }
        }
        return bibVar;
    }

    @Override // g4d
    public final int e() {
        return this.i.size();
    }

    @Override // g4d
    public final CharSequence g(int i) {
        int h = h(i);
        return h != 0 ? h != 1 ? h != 2 ? "" : uo6.M0(2131744371, null) : uo6.M0(2131744372, null) : uo6.M0(2131744373, null);
    }

    @Override // g4d
    public final int h(int i) {
        if (i < 0) {
            return 0;
        }
        ArrayList arrayList = this.i;
        if (i < arrayList.size()) {
            return ((yrc) arrayList.get(i)).A;
        }
        return 0;
    }

    public final void i() {
        ArrayList arrayList = this.i;
        arrayList.clear();
        long j = this.f;
        int i = this.b;
        if (j == 0) {
            zfb v = zfb.v(i, this.c);
            arrayList.add(yrc.F(0));
            if (v.K(1)) {
                arrayList.add(yrc.F(1));
            }
            if (v.K(2)) {
                arrayList.add(yrc.F(2));
                return;
            }
            return;
        }
        fw0 g = fw0.g(i);
        arrayList.add(yrc.F(0));
        if (!g.k(j).a[1].isEmpty()) {
            arrayList.add(yrc.F(1));
        }
        if (g.k(j).a[2].isEmpty()) {
            return;
        }
        arrayList.add(yrc.F(2));
    }
}
