// default package

import android.content.Context;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
