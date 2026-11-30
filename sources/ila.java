// default package

import android.content.Context;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ila extends vma {
    public final /* synthetic */ yma H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ila(yma ymaVar, Context context) {
        super(ymaVar, context, 0, false);
        this.H = ymaVar;
    }

    @Override // vma, xa9
    public final void f() {
        super.f();
        yma ymaVar = this.H;
        tla P = ymaVar.P(8);
        if (P != null && P.n.getVisibility() == 0) {
            ymaVar.g0.f();
        }
        if (P != null) {
            pka pkaVar = P.w;
            s9b s9bVar = this.s;
            pkaVar.e(s9bVar != null && (s9bVar.k() || (ymaVar.d0() && this.s.g() > 0)), true);
        }
    }
}
