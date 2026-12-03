// default package

import android.content.Context;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class ana extends ooa {
    public final /* synthetic */ uoa h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ana(uoa uoaVar, Context context) {
        super(uoaVar, context);
        this.h = uoaVar;
    }

    @Override // sc9
    public final void f() {
        super.f();
        uoa uoaVar = this.h;
        ona P = uoaVar.P(0);
        if (P == null || P.n.getVisibility() != 0) {
            return;
        }
        uoaVar.L.f();
    }
}
