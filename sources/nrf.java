// default package

import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class nrf implements gb9, hb9 {
    public final /* synthetic */ trf a;

    public /* synthetic */ nrf(trf trfVar) {
        this.a = trfVar;
    }

    @Override // gb9
    public final void e(float f, float f2, int i, View view) {
        trf trfVar = this.a;
        srf srfVar = trfVar.H;
        if (srfVar == null || srfVar.c()) {
            rrf rrfVar = (rrf) view;
            if (i != trfVar.J || trfVar.H == null) {
                sjf sjfVar = trfVar.p0;
                if (sjfVar == null || !((Boolean) sjfVar.h(Integer.valueOf(rrfVar.a.a), Integer.valueOf(i))).booleanValue()) {
                    trfVar.f(rrfVar.a.a, i);
                }
            }
        }
    }

    @Override // hb9
    public final boolean f(int i, View view) {
        sjf sjfVar = this.a.b;
        if (sjfVar == null) {
            return false;
        }
        return ((Boolean) sjfVar.h(Integer.valueOf(((rrf) view).a.a), view)).booleanValue();
    }

    @Override // gb9
    public final boolean u(View view) {
        return false;
    }

    @Override // gb9
    public final void o(View view, float f, float f2) {
    }
}
