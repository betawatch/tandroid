// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ci6 implements di6 {
    public final /* synthetic */ ei6 a;
    public final /* synthetic */ gi6 b;

    public ci6(ei6 ei6Var, gi6 gi6Var) {
        this.a = ei6Var;
        this.b = gi6Var;
    }

    @Override // di6
    public final void a(String str) {
        ei6 ei6Var = this.a;
        if (str != null) {
            ei6Var.a(str, true);
            return;
        }
        ei6Var.n = true;
        if (ei6Var.r) {
            nm.r(ei6Var);
        }
        ei6Var.r = false;
        this.b.b(null);
    }

    @Override // di6
    public final void b(String str) {
        this.a.a(str, false);
    }
}
