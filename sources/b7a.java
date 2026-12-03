// default package

import android.os.Build;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final /* synthetic */ class b7a implements c25, b25 {
    public final /* synthetic */ c7a a;

    public /* synthetic */ b7a(c7a c7aVar) {
        this.a = c7aVar;
    }

    @Override // c25
    public final int g() {
        return wtb.v0(wtb.d6, this.a.H0);
    }

    @Override // b25
    public final void o(int i) {
        c7a c7aVar = this.a;
        vs3 vs3Var = c7aVar.c2;
        if (Build.VERSION.SDK_INT < 31 || vs3Var == null) {
            return;
        }
        if (a0e.a(i, 4)) {
            vs3Var.h(c7aVar.V0.e());
        }
        vs3Var.e(c7aVar.e2, c7aVar.b.getWidth(), c7aVar.b.getHeight());
    }
}
