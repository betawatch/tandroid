// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ez9 extends eme {
    public final /* synthetic */ iz9 a;

    public ez9(iz9 iz9Var) {
        this.a = iz9Var;
    }

    @Override // eme
    public final boolean a(int i, int i2) {
        iz9 iz9Var = this.a;
        return ((fz9) iz9Var.n.get(i)).equals(iz9Var.r.get(i2));
    }

    @Override // eme
    public final boolean b(int i, int i2) {
        iz9 iz9Var = this.a;
        return ((fz9) iz9Var.n.get(i)).a.h == ((fz9) iz9Var.r.get(i2)).a.h;
    }

    @Override // eme
    public final int c() {
        return this.a.r.size();
    }

    @Override // eme
    public final int d() {
        return this.a.n.size();
    }
}
