// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class uq7 {
    public float a;
    public float b;
    public mva c;
    public boolean d;
    public boolean e;
    public final /* synthetic */ wq7 f;

    public uq7(wq7 wq7Var, float f, float f2) {
        this.f = wq7Var;
        this.a = f;
        this.b = f2;
    }

    public final void a(float f) {
        this.b = f;
        if (this.c == null) {
            mva mvaVar = new mva(new on4(this.a));
            this.c = mvaVar;
            mvaVar.m = cq1.j(f, 460.0f, 1.0f);
            this.c.f(0.001f);
            this.c.b(new f20(this, (byte) 7));
            this.c.a(new fx0(this, (byte) 6));
        }
        mva mvaVar2 = this.c;
        if (!mvaVar2.f) {
            float f2 = this.a;
            if (f2 == f) {
                return;
            }
            mvaVar2.b = f2;
            mvaVar2.c = true;
        }
        boolean z = f > this.a;
        this.d = z;
        mvaVar2.c(z ? f + 0.004f : f - 0.004f);
    }

    public final boolean b() {
        mva mvaVar = this.c;
        return mvaVar != null && mvaVar.f;
    }
}
