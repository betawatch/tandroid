// default package

import android.os.Trace;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class tt6 implements bdf {
    public final /* synthetic */ et6 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ wt6 c;

    public tt6(wt6 wt6Var, et6 et6Var, int i, long j) {
        this.c = wt6Var;
        this.a = et6Var;
        this.b = i;
    }

    @Override // bdf
    public final void a(long j) {
        this.c.S0(this.a, this.b, j);
    }

    @Override // bdf
    public final void b() {
        Trace.beginSection("dropVideoBuffer");
        this.a.f(this.b);
        Trace.endSection();
        this.c.Y0(0, 1);
    }
}
