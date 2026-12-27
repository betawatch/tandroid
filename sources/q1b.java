// default package

import android.content.Context;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class q1b extends p1b {
    public final /* synthetic */ r1b K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q1b(r1b r1bVar, Context context, int i) {
        super(r1bVar.d, context, i, false);
        this.K = r1bVar;
    }

    @Override // p1b, to9
    public final void f() {
        super.f();
        r1b r1bVar = this.K;
        s1b s1bVar = r1bVar.d;
        int i = r1bVar.a;
        int[] iArr = s1b.i2;
        o0b Q = s1bVar.Q(i);
        if (Q != null) {
            lza lzaVar = Q.r;
            fpb fpbVar = this.s;
            lzaVar.e(fpbVar != null && (fpbVar.k() || (s1bVar.f0() && this.s.g() > 0)), true);
        }
    }
}
