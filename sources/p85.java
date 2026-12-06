// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class p85 implements mkc {
    public final /* synthetic */ d95 a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ g61 c;
    public final /* synthetic */ g61 d;
    public final /* synthetic */ h95 e;
    public final /* synthetic */ mp7 f;
    public final /* synthetic */ boolean[] g;
    public final /* synthetic */ nvb h;

    public /* synthetic */ p85(d95 d95Var, boolean[] zArr, g61 g61Var, g61 g61Var2, h95 h95Var, mp7 mp7Var, boolean[] zArr2, nvb nvbVar) {
        this.a = d95Var;
        this.b = zArr;
        this.c = g61Var;
        this.d = g61Var2;
        this.e = h95Var;
        this.f = mp7Var;
        this.g = zArr2;
        this.h = nvbVar;
    }

    @Override // mkc
    public final void a(Object obj) {
        Boolean bool = (Boolean) obj;
        d95 d95Var = this.a;
        if (d95Var.m || d95Var.n) {
            return;
        }
        boolean booleanValue = bool.booleanValue();
        boolean[] zArr = this.b;
        if (booleanValue || zArr[0]) {
            g61 g61Var = this.c;
            g61Var.setEnabled(false);
            g61 g61Var2 = this.d;
            g61Var2.setEnabled(false);
            (bool.booleanValue() ? g61Var2 : g61Var).setLoading(true);
            this.e.e(d95Var, bool.booleanValue(), new t85(g61Var, g61Var2, this.f, this.g, this.h, d95Var, zArr));
        }
    }
}
