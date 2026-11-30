// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class e8c implements j16, i16 {
    public final /* synthetic */ y8c a;
    public final /* synthetic */ a77 b;
    public final /* synthetic */ w11 c;
    public final /* synthetic */ jp2 d;

    public /* synthetic */ e8c(y8c y8cVar, a77 a77Var, w11 w11Var, jp2 jp2Var) {
        this.a = y8cVar;
        this.b = a77Var;
        this.c = w11Var;
        this.d = jp2Var;
    }

    @Override // j16
    public final void a(String str) {
        hl.d3(new o0b(this.a, this.b, str, this.c, this.d, (byte) 8));
    }

    @Override // i16
    public final void n(Exception exc) {
        hl.d3(new cwa((Object) this.a, (Object) this.b, (Object) this.c, (Object) this.d, (byte) 17));
    }
}
