// default package

import android.os.Trace;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class dr6 implements apf {
    public final /* synthetic */ oq6 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ gr6 c;

    public dr6(gr6 gr6Var, oq6 oq6Var, int i, long j) {
        this.c = gr6Var;
        this.a = oq6Var;
        this.b = i;
    }

    @Override // apf
    public final void a(long j) {
        this.c.S0(this.a, this.b, j);
    }

    @Override // apf
    public final void b() {
        Trace.beginSection("dropVideoBuffer");
        this.a.c(this.b);
        Trace.endSection();
        this.c.Y0(0, 1);
    }
}
