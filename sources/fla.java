// default package

import android.content.Context;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class fla extends sma {
    public final /* synthetic */ yma h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fla(yma ymaVar, Context context) {
        super(ymaVar, context);
        this.h = ymaVar;
    }

    @Override // xa9
    public final void f() {
        super.f();
        yma ymaVar = this.h;
        tla P = ymaVar.P(0);
        if (P == null || P.n.getVisibility() != 0) {
            return;
        }
        ymaVar.L.f();
    }
}
