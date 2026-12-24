// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ng5 implements kyc {
    public final /* synthetic */ bh5 a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ f81 c;
    public final /* synthetic */ f81 d;
    public final /* synthetic */ fh5 e;
    public final /* synthetic */ xy7 f;
    public final /* synthetic */ boolean[] g;
    public final /* synthetic */ h8c h;

    public /* synthetic */ ng5(bh5 bh5Var, boolean[] zArr, f81 f81Var, f81 f81Var2, fh5 fh5Var, xy7 xy7Var, boolean[] zArr2, h8c h8cVar) {
        this.a = bh5Var;
        this.b = zArr;
        this.c = f81Var;
        this.d = f81Var2;
        this.e = fh5Var;
        this.f = xy7Var;
        this.g = zArr2;
        this.h = h8cVar;
    }

    @Override // kyc
    public final void a(Object obj) {
        Boolean bool = (Boolean) obj;
        bh5 bh5Var = this.a;
        if (bh5Var.m || bh5Var.n) {
            return;
        }
        boolean booleanValue = bool.booleanValue();
        boolean[] zArr = this.b;
        if (booleanValue || zArr[0]) {
            f81 f81Var = this.c;
            f81Var.setEnabled(false);
            f81 f81Var2 = this.d;
            f81Var2.setEnabled(false);
            (bool.booleanValue() ? f81Var2 : f81Var).setLoading(true);
            this.e.e(bh5Var, bool.booleanValue(), new rg5(f81Var, f81Var2, this.f, this.g, this.h, bh5Var, zArr));
        }
    }
}
