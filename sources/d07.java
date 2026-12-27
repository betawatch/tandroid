// default package

import android.os.Trace;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class d07 implements zke {
    public final /* synthetic */ oz6 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ g07 c;

    public d07(g07 g07Var, oz6 oz6Var, int i, long j) {
        this.c = g07Var;
        this.a = oz6Var;
        this.b = i;
    }

    @Override // zke
    public final void a(long j) {
        this.c.S0(this.a, this.b, j);
    }

    @Override // zke
    public final void b() {
        Trace.beginSection("dropVideoBuffer");
        this.a.i(this.b);
        Trace.endSection();
        this.c.Y0(0, 1);
    }
}
