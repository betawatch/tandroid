// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class a85 implements qic {
    public final /* synthetic */ o85 a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ a61 c;
    public final /* synthetic */ a61 d;
    public final /* synthetic */ s85 e;
    public final /* synthetic */ vo7 f;
    public final /* synthetic */ boolean[] g;
    public final /* synthetic */ stb h;

    public /* synthetic */ a85(o85 o85Var, boolean[] zArr, a61 a61Var, a61 a61Var2, s85 s85Var, vo7 vo7Var, boolean[] zArr2, stb stbVar) {
        this.a = o85Var;
        this.b = zArr;
        this.c = a61Var;
        this.d = a61Var2;
        this.e = s85Var;
        this.f = vo7Var;
        this.g = zArr2;
        this.h = stbVar;
    }

    @Override // qic
    public final void a(Object obj) {
        Boolean bool = (Boolean) obj;
        o85 o85Var = this.a;
        if (o85Var.m || o85Var.n) {
            return;
        }
        boolean booleanValue = bool.booleanValue();
        boolean[] zArr = this.b;
        if (booleanValue || zArr[0]) {
            a61 a61Var = this.c;
            a61Var.setEnabled(false);
            a61 a61Var2 = this.d;
            a61Var2.setEnabled(false);
            (bool.booleanValue() ? a61Var2 : a61Var).setLoading(true);
            this.e.e(o85Var, bool.booleanValue(), new e85(a61Var, a61Var2, this.f, this.g, this.h, o85Var, zArr));
        }
    }
}
