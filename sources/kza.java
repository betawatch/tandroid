// default package

import android.content.Context;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class kza extends x0b {
    public final /* synthetic */ a1b K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kza(a1b a1bVar, Context context) {
        super(a1bVar, context, 0, false);
        this.K = a1bVar;
    }

    @Override // x0b, zn9
    public final void f() {
        super.f();
        a1b a1bVar = this.K;
        wza Q = a1bVar.Q(8);
        if (Q != null) {
            uya uyaVar = Q.r;
            nob nobVar = this.s;
            uyaVar.e(nobVar != null && (nobVar.k() || (a1bVar.f0() && this.s.g() > 0)), true);
        }
    }
}
