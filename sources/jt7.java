// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class jt7 {
    public float a;
    public float b;
    public mza c;
    public boolean d;
    public boolean e;
    public boolean f;
    public final /* synthetic */ mt7 g;

    public jt7(mt7 mt7Var, float f, float f2) {
        this.g = mt7Var;
        this.a = f;
        this.b = f2;
    }

    public final void a(float f) {
        this.f = false;
        this.b = f;
        if (this.c == null) {
            mza mzaVar = new mza(new uo4(this.a));
            this.c = mzaVar;
            mzaVar.m = ds1.n(f, 460.0f, 1.0f);
            this.c.f(0.001f);
            this.c.b(new p20(this, (byte) 7));
            this.c.a(new qx0(this, (byte) 6));
        }
        mza mzaVar2 = this.c;
        if (!mzaVar2.f) {
            float f2 = this.a;
            if (f2 == f) {
                return;
            }
            mzaVar2.b = f2;
            mzaVar2.c = true;
        }
        boolean z = f > this.a;
        this.d = z;
        mzaVar2.c(z ? f + 0.004f : f - 0.004f);
    }

    public final boolean b() {
        if (this.f) {
            return true;
        }
        mza mzaVar = this.c;
        return mzaVar != null && mzaVar.f;
    }

    public final void c(float f) {
        this.f = true;
        mza mzaVar = this.c;
        if (mzaVar != null && mzaVar.f) {
            mzaVar.d();
        }
        if (this.a == f) {
            return;
        }
        this.a = f;
        this.g.y1();
    }
}
