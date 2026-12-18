// default package

import android.os.Trace;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class oz6 implements y0d {
    public final /* synthetic */ zy6 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ rz6 c;

    public oz6(rz6 rz6Var, zy6 zy6Var, int i, long j) {
        this.c = rz6Var;
        this.a = zy6Var;
        this.b = i;
    }

    @Override // y0d
    public final void a(long j) {
        this.c.S0(this.a, this.b, j);
    }

    @Override // y0d
    public final void b() {
        Trace.beginSection("dropVideoBuffer");
        this.a.g(this.b);
        Trace.endSection();
        this.c.Y0(0, 1);
    }
}
