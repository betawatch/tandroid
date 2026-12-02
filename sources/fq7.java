// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class fq7 {
    public float a;
    public float b;
    public uua c;
    public boolean d;
    public boolean e;
    public final /* synthetic */ hq7 f;

    public fq7(hq7 hq7Var, float f, float f2) {
        this.f = hq7Var;
        this.a = f;
        this.b = f2;
    }

    public final void a(float f) {
        this.b = f;
        if (this.c == null) {
            uua uuaVar = new uua(new vm4(this.a));
            this.c = uuaVar;
            uuaVar.m = pp1.j(f, 460.0f, 1.0f);
            this.c.f(0.001f);
            this.c.b(new s10(this, (byte) 7));
            this.c.a(new tw0(this, (byte) 6));
        }
        uua uuaVar2 = this.c;
        if (!uuaVar2.f) {
            float f2 = this.a;
            if (f2 == f) {
                return;
            }
            uuaVar2.b = f2;
            uuaVar2.c = true;
        }
        boolean z = f > this.a;
        this.d = z;
        uuaVar2.c(z ? f + 0.004f : f - 0.004f);
    }

    public final boolean b() {
        uua uuaVar = this.c;
        return uuaVar != null && uuaVar.f;
    }
}
