// default package

import android.os.Trace;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class r07 implements ome {
    public final /* synthetic */ c07 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ u07 c;

    public r07(u07 u07Var, c07 c07Var, int i, long j) {
        this.c = u07Var;
        this.a = c07Var;
        this.b = i;
    }

    @Override // ome
    public final void a(long j) {
        this.c.S0(this.a, this.b, j);
    }

    @Override // ome
    public final void b() {
        Trace.beginSection("dropVideoBuffer");
        this.a.i(this.b);
        Trace.endSection();
        this.c.Y0(0, 1);
    }
}
