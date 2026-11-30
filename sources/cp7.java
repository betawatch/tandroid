// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class cp7 {
    public float a;
    public float b;
    public pta c;
    public boolean d;
    public boolean e;
    public final /* synthetic */ ep7 f;

    public cp7(ep7 ep7Var, float f, float f2) {
        this.f = ep7Var;
        this.a = f;
        this.b = f2;
    }

    public final void a(float f) {
        this.b = f;
        if (this.c == null) {
            pta ptaVar = new pta(new yl4(this.a));
            this.c = ptaVar;
            ptaVar.m = dp1.j(f, 460.0f, 1.0f);
            this.c.f(0.001f);
            this.c.b(new h10(this, (byte) 8));
            this.c.a(new iw0(this, (byte) 5));
        }
        pta ptaVar2 = this.c;
        if (!ptaVar2.f) {
            float f2 = this.a;
            if (f2 == f) {
                return;
            }
            ptaVar2.b = f2;
            ptaVar2.c = true;
        }
        boolean z = f > this.a;
        this.d = z;
        ptaVar2.c(z ? f + 0.004f : f - 0.004f);
    }

    public final boolean b() {
        pta ptaVar = this.c;
        return ptaVar != null && ptaVar.f;
    }
}
