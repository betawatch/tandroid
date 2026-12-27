// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class fg5 implements qhe {
    public final /* synthetic */ tg5 a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ z71 c;
    public final /* synthetic */ z71 d;
    public final /* synthetic */ wg5 e;
    public final /* synthetic */ uy7 f;
    public final /* synthetic */ boolean[] g;
    public final /* synthetic */ krd h;

    public /* synthetic */ fg5(tg5 tg5Var, boolean[] zArr, z71 z71Var, z71 z71Var2, wg5 wg5Var, uy7 uy7Var, boolean[] zArr2, krd krdVar) {
        this.a = tg5Var;
        this.b = zArr;
        this.c = z71Var;
        this.d = z71Var2;
        this.e = wg5Var;
        this.f = uy7Var;
        this.g = zArr2;
        this.h = krdVar;
    }

    @Override // qhe
    public final void a(Object obj) {
        Boolean bool = (Boolean) obj;
        tg5 tg5Var = this.a;
        if (tg5Var.m || tg5Var.n) {
            return;
        }
        boolean booleanValue = bool.booleanValue();
        boolean[] zArr = this.b;
        if (booleanValue || zArr[0]) {
            z71 z71Var = this.c;
            z71Var.setEnabled(false);
            z71 z71Var2 = this.d;
            z71Var2.setEnabled(false);
            (bool.booleanValue() ? z71Var2 : z71Var).setLoading(true);
            this.e.e(tg5Var, bool.booleanValue(), new jg5(z71Var, z71Var2, this.f, this.g, this.h, tg5Var, zArr));
        }
    }
}
