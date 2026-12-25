// default package

import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class h4d implements jn9, kn9 {
    public final /* synthetic */ n4d a;

    public /* synthetic */ h4d(n4d n4dVar) {
        this.a = n4dVar;
    }

    @Override // jn9
    public final boolean G(View view) {
        return false;
    }

    @Override // kn9
    public final boolean d(int i, View view) {
        wwc wwcVar = this.a.b;
        if (wwcVar == null) {
            return false;
        }
        return ((Boolean) wwcVar.i(Integer.valueOf(((l4d) view).a.a), view)).booleanValue();
    }

    @Override // jn9
    public final void f(float f, float f2, int i, View view) {
        n4d n4dVar = this.a;
        m4d m4dVar = n4dVar.H;
        if (m4dVar == null || m4dVar.b()) {
            l4d l4dVar = (l4d) view;
            if (i != n4dVar.J || n4dVar.H == null) {
                wwc wwcVar = n4dVar.p0;
                if (wwcVar == null || !((Boolean) wwcVar.i(Integer.valueOf(l4dVar.a.a), Integer.valueOf(i))).booleanValue()) {
                    n4dVar.f(l4dVar.a.a, i);
                }
            }
        }
    }

    @Override // jn9
    public final void x(View view, float f, float f2) {
    }
}
