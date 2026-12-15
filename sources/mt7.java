// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class mt7 {
    public float a;
    public float b;
    public pza c;
    public boolean d;
    public boolean e;
    public boolean f;
    public final /* synthetic */ pt7 g;

    public mt7(pt7 pt7Var, float f, float f2) {
        this.g = pt7Var;
        this.a = f;
        this.b = f2;
    }

    public final void a(float f) {
        this.f = false;
        this.b = f;
        if (this.c == null) {
            pza pzaVar = new pza(new vo4(this.a));
            this.c = pzaVar;
            pzaVar.m = ds1.n(f, 460.0f, 1.0f);
            this.c.f(0.001f);
            this.c.b(new p20(this, (byte) 7));
            this.c.a(new qx0(this, (byte) 6));
        }
        pza pzaVar2 = this.c;
        if (!pzaVar2.f) {
            float f2 = this.a;
            if (f2 == f) {
                return;
            }
            pzaVar2.b = f2;
            pzaVar2.c = true;
        }
        boolean z = f > this.a;
        this.d = z;
        pzaVar2.c(z ? f + 0.004f : f - 0.004f);
    }

    public final boolean b() {
        if (this.f) {
            return true;
        }
        pza pzaVar = this.c;
        return pzaVar != null && pzaVar.f;
    }

    public final void c(float f) {
        this.f = true;
        pza pzaVar = this.c;
        if (pzaVar != null && pzaVar.f) {
            pzaVar.d();
        }
        if (this.a == f) {
            return;
        }
        this.a = f;
        this.g.y1();
    }
}
