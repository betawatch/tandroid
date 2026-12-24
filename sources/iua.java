// default package

import android.content.Context;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class iua extends hua {
    public final /* synthetic */ jua H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iua(jua juaVar, Context context, int i) {
        super(juaVar.d, context, i, false);
        this.H = juaVar;
    }

    @Override // hua, gi9
    public final void f() {
        super.f();
        jua juaVar = this.H;
        kua kuaVar = juaVar.d;
        int i = juaVar.a;
        int[] iArr = kua.f2;
        gta Q = kuaVar.Q(i);
        if (Q != null) {
            dsa dsaVar = Q.r;
            rhb rhbVar = this.s;
            dsaVar.e(rhbVar != null && (rhbVar.k() || (kuaVar.f0() && this.s.g() > 0)), true);
        }
    }
}
