// default package

import android.content.Context;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class bna extends ooa {
    public final /* synthetic */ uoa h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bna(uoa uoaVar, Context context) {
        super(uoaVar, context);
        this.h = uoaVar;
    }

    @Override // sc9
    public final void f() {
        super.f();
        uoa uoaVar = this.h;
        pna R = uoaVar.R(0);
        if (R == null || R.n.getVisibility() != 0) {
            return;
        }
        uoaVar.L.f();
    }
}
