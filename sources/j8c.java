// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class j8c implements j16, i16 {
    public final /* synthetic */ y8c a;
    public final /* synthetic */ a77 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ j8c(y8c y8cVar, a77 a77Var, long j, int i) {
        this.a = y8cVar;
        this.b = a77Var;
        this.c = j;
        this.d = i;
    }

    @Override // j16
    public final void a(String str) {
        hl.d3(new f8c(this.a, str, this.b, this.c, this.d, (byte) 1));
    }

    @Override // i16
    public final void n(Exception exc) {
        hl.d3(new aa7((Object) this.a, (Object) this.b, this.c, this.d, (byte) 20));
    }
}
