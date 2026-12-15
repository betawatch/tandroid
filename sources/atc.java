// default package

import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class atc implements vf9, wf9 {
    public final /* synthetic */ gtc a;

    public /* synthetic */ atc(gtc gtcVar) {
        this.a = gtcVar;
    }

    @Override // wf9
    public final boolean c(int i, View view) {
        wmc wmcVar = this.a.b;
        if (wmcVar == null) {
            return false;
        }
        return ((Boolean) wmcVar.f(Integer.valueOf(((etc) view).a.a), view)).booleanValue();
    }

    @Override // vf9
    public final void g(float f, float f2, int i, View view) {
        gtc gtcVar = this.a;
        ftc ftcVar = gtcVar.E;
        if (ftcVar == null || ftcVar.b()) {
            etc etcVar = (etc) view;
            if (i != gtcVar.G || gtcVar.E == null) {
                wmc wmcVar = gtcVar.m0;
                if (wmcVar == null || !((Boolean) wmcVar.f(Integer.valueOf(etcVar.a.a), Integer.valueOf(i))).booleanValue()) {
                    gtcVar.f(etcVar.a.a, i);
                }
            }
        }
    }

    @Override // vf9
    public final boolean z(View view) {
        return false;
    }

    @Override // vf9
    public final void l(View view, float f, float f2) {
    }
}
