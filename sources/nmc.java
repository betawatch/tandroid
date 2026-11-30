// default package

import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nmc implements ga9, ha9 {
    public final /* synthetic */ tmc a;

    public /* synthetic */ nmc(tmc tmcVar) {
        this.a = tmcVar;
    }

    @Override // ha9
    public final boolean d(int i, View view) {
        hgc hgcVar = this.a.b;
        if (hgcVar == null) {
            return false;
        }
        return ((Boolean) hgcVar.g(Integer.valueOf(((rmc) view).a.a), view)).booleanValue();
    }

    @Override // ga9
    public final void h(float f, float f2, int i, View view) {
        tmc tmcVar = this.a;
        smc smcVar = tmcVar.E;
        if (smcVar == null || smcVar.b()) {
            rmc rmcVar = (rmc) view;
            if (i != tmcVar.G || tmcVar.E == null) {
                hgc hgcVar = tmcVar.m0;
                if (hgcVar == null || !((Boolean) hgcVar.g(Integer.valueOf(rmcVar.a.a), Integer.valueOf(i))).booleanValue()) {
                    tmcVar.e(rmcVar.a.a, i);
                }
            }
        }
    }

    @Override // ga9
    public final boolean r(View view) {
        return false;
    }

    @Override // ga9
    public final void m(View view, float f, float f2) {
    }
}
