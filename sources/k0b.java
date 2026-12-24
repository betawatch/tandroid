// default package

import android.content.Context;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class k0b extends x1b {
    public final /* synthetic */ a2b K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0b(a2b a2bVar, Context context) {
        super(a2bVar, context, 0, false);
        this.K = a2bVar;
    }

    @Override // x1b, zo9
    public final void f() {
        super.f();
        a2b a2bVar = this.K;
        w0b Q = a2bVar.Q(8);
        if (Q != null) {
            uza uzaVar = Q.r;
            mpb mpbVar = this.s;
            uzaVar.e(mpbVar != null && (mpbVar.k() || (a2bVar.f0() && this.s.g() > 0)), true);
        }
    }
}
