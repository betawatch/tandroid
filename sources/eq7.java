// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class eq7 {
    public float a;
    public float b;
    public tua c;
    public boolean d;
    public boolean e;
    public final /* synthetic */ gq7 f;

    public eq7(gq7 gq7Var, float f, float f2) {
        this.f = gq7Var;
        this.a = f;
        this.b = f2;
    }

    public final void a(float f) {
        this.b = f;
        if (this.c == null) {
            tua tuaVar = new tua(new wm4(this.a));
            this.c = tuaVar;
            tuaVar.m = pp1.j(f, 460.0f, 1.0f);
            this.c.f(0.001f);
            this.c.b(new s10(this, (byte) 7));
            this.c.a(new tw0(this, (byte) 6));
        }
        tua tuaVar2 = this.c;
        if (!tuaVar2.f) {
            float f2 = this.a;
            if (f2 == f) {
                return;
            }
            tuaVar2.b = f2;
            tuaVar2.c = true;
        }
        boolean z = f > this.a;
        this.d = z;
        tuaVar2.c(z ? f + 0.004f : f - 0.004f);
    }

    public final boolean b() {
        tua tuaVar = this.c;
        return tuaVar != null && tuaVar.f;
    }
}
