// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class p85 implements q85 {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ h9g b;

    public p85(boolean[] zArr, h9g h9gVar) {
        this.a = zArr;
        this.b = h9gVar;
    }

    @Override // q85
    public final void a() {
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        this.b.a();
    }

    @Override // q85
    public final void b() {
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        this.b.b();
    }

    public final void c() {
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        h9g h9gVar = this.b;
        h9gVar.b.b(4, null, h9gVar.c);
    }

    public final void d(sdd sddVar) {
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        h9g h9gVar = this.b;
        l9g.x(h9gVar.a, h9gVar.b, h9gVar.c, sddVar, h9gVar.d);
    }
}
