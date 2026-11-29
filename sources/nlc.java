// default package

import android.content.Context;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class nlc extends wlc {
    public final /* synthetic */ xlc u0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nlc(xlc xlcVar, Context context, boolean z, int i, wqb wqbVar) {
        super(i, wqbVar, context, z);
        this.u0 = xlcVar;
    }

    @Override // wlc
    public final void f(float f, int i, int i2) {
        super.f(f, i, i2);
        this.u0.A(f <= 0.5f ? i : i2, i < i2);
    }
}
