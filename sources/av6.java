// default package

import android.os.Trace;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class av6 implements xgf {
    public final /* synthetic */ lu6 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ dv6 c;

    public av6(dv6 dv6Var, lu6 lu6Var, int i, long j) {
        this.c = dv6Var;
        this.a = lu6Var;
        this.b = i;
    }

    @Override // xgf
    public final void a(long j) {
        this.c.S0(this.a, this.b, j);
    }

    @Override // xgf
    public final void b() {
        Trace.beginSection("dropVideoBuffer");
        this.a.f(this.b);
        Trace.endSection();
        this.c.Y0(0, 1);
    }
}
