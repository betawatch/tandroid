// default package

import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ooc implements ac9, bc9 {
    public final /* synthetic */ uoc a;

    public /* synthetic */ ooc(uoc uocVar) {
        this.a = uocVar;
    }

    @Override // bc9
    public final boolean c(int i, View view) {
        jic jicVar = this.a.b;
        if (jicVar == null) {
            return false;
        }
        return ((Boolean) jicVar.g(Integer.valueOf(((soc) view).a.a), view)).booleanValue();
    }

    @Override // ac9
    public final boolean f0(View view) {
        return false;
    }

    @Override // ac9
    public final void h(float f, float f2, int i, View view) {
        uoc uocVar = this.a;
        toc tocVar = uocVar.E;
        if (tocVar == null || tocVar.b()) {
            soc socVar = (soc) view;
            if (i != uocVar.G || uocVar.E == null) {
                jic jicVar = uocVar.m0;
                if (jicVar == null || !((Boolean) jicVar.g(Integer.valueOf(socVar.a.a), Integer.valueOf(i))).booleanValue()) {
                    uocVar.e(socVar.a.a, i);
                }
            }
        }
    }

    @Override // ac9
    public final void J(View view, float f, float f2) {
    }
}
