// default package

import android.os.Trace;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class k07 implements x1d {
    public final /* synthetic */ vz6 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ n07 c;

    public k07(n07 n07Var, vz6 vz6Var, int i, long j) {
        this.c = n07Var;
        this.a = vz6Var;
        this.b = i;
    }

    @Override // x1d
    public final void a(long j) {
        this.c.S0(this.a, this.b, j);
    }

    @Override // x1d
    public final void b() {
        Trace.beginSection("dropVideoBuffer");
        this.a.f(this.b);
        Trace.endSection();
        this.c.Y0(0, 1);
    }
}
