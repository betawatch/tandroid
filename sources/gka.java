// default package

import android.content.Context;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class gka extends tla {
    public final /* synthetic */ zla h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gka(zla zlaVar, Context context) {
        super(zlaVar, context);
        this.h = zlaVar;
    }

    @Override // aa9
    public final void f() {
        super.f();
        zla zlaVar = this.h;
        uka P = zlaVar.P(0);
        if (P == null || P.n.getVisibility() != 0) {
            return;
        }
        zlaVar.L.f();
    }
}
