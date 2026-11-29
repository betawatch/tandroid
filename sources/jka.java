// default package

import android.content.Context;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class jka extends wla {
    public final /* synthetic */ zla H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jka(zla zlaVar, Context context) {
        super(zlaVar, context, 0, false);
        this.H = zlaVar;
    }

    @Override // wla, aa9
    public final void f() {
        super.f();
        zla zlaVar = this.H;
        uka P = zlaVar.P(8);
        if (P != null && P.n.getVisibility() == 0) {
            zlaVar.g0.f();
        }
        if (P != null) {
            qja qjaVar = P.w;
            s8b s8bVar = this.s;
            qjaVar.e(s8bVar != null && (s8bVar.k() || (zlaVar.d0() && this.s.g() > 0)), true);
        }
    }
}
