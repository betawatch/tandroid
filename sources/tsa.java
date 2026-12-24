// default package

import android.content.Context;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class tsa extends hua {
    public final /* synthetic */ kua H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tsa(kua kuaVar, Context context) {
        super(kuaVar, context, 0, false);
        this.H = kuaVar;
    }

    @Override // hua, gi9
    public final void f() {
        super.f();
        kua kuaVar = this.H;
        gta Q = kuaVar.Q(8);
        if (Q != null) {
            dsa dsaVar = Q.r;
            rhb rhbVar = this.s;
            dsaVar.e(rhbVar != null && (rhbVar.k() || (kuaVar.f0() && this.s.g() > 0)), true);
        }
    }
}
