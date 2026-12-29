// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class fd5 implements gd5 {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ u1g b;

    public fd5(boolean[] zArr, u1g u1gVar) {
        this.a = zArr;
        this.b = u1gVar;
    }

    @Override // gd5
    public final void a() {
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        this.b.a();
    }

    @Override // gd5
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
        u1g u1gVar = this.b;
        u1gVar.b.b(4, null, u1gVar.c);
    }

    public final void d(n5d n5dVar) {
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        u1g u1gVar = this.b;
        z1g.x(u1gVar.a, u1gVar.b, u1gVar.c, n5dVar, u1gVar.d);
    }
}
