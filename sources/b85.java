// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final /* synthetic */ class b85 implements qic {
    public final /* synthetic */ p85 a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ b61 c;
    public final /* synthetic */ b61 d;
    public final /* synthetic */ t85 e;
    public final /* synthetic */ vo7 f;
    public final /* synthetic */ boolean[] g;
    public final /* synthetic */ stb h;

    public /* synthetic */ b85(p85 p85Var, boolean[] zArr, b61 b61Var, b61 b61Var2, t85 t85Var, vo7 vo7Var, boolean[] zArr2, stb stbVar) {
        this.a = p85Var;
        this.b = zArr;
        this.c = b61Var;
        this.d = b61Var2;
        this.e = t85Var;
        this.f = vo7Var;
        this.g = zArr2;
        this.h = stbVar;
    }

    @Override // qic
    public final void a(Object obj) {
        Boolean bool = (Boolean) obj;
        p85 p85Var = this.a;
        if (p85Var.m || p85Var.n) {
            return;
        }
        boolean booleanValue = bool.booleanValue();
        boolean[] zArr = this.b;
        if (booleanValue || zArr[0]) {
            b61 b61Var = this.c;
            b61Var.setEnabled(false);
            b61 b61Var2 = this.d;
            b61Var2.setEnabled(false);
            (bool.booleanValue() ? b61Var2 : b61Var).setLoading(true);
            this.e.e(p85Var, bool.booleanValue(), new f85(b61Var, b61Var2, this.f, this.g, this.h, p85Var, zArr));
        }
    }
}
