// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class fh5 implements gh5 {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ a6f b;

    public fh5(boolean[] zArr, a6f a6fVar) {
        this.a = zArr;
        this.b = a6fVar;
    }

    @Override // gh5
    public final void a() {
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        this.b.a();
    }

    @Override // gh5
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
        a6f a6fVar = this.b;
        a6fVar.b.b(4, null, a6fVar.c);
    }

    public final void d(ifc ifcVar) {
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        a6f a6fVar = this.b;
        g6f.x(a6fVar.a, a6fVar.b, a6fVar.c, ifcVar, a6fVar.d);
    }
}
