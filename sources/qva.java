// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class qva extends sva {
    public final /* synthetic */ byte f;
    public final /* synthetic */ pva g;
    public final /* synthetic */ tva h;

    public /* synthetic */ qva(tva tvaVar, pva pvaVar, byte b) {
        this.f = b;
        this.h = tvaVar;
        this.g = pvaVar;
    }

    @Override // sva
    public final void a() {
        byte b = this.f;
        tva tvaVar = this.h;
        switch (b) {
            case 0:
                kva kvaVar = tvaVar.h;
                float f = kvaVar.i;
                float f2 = kvaVar.j;
                this.d = f;
                this.e = f2;
                break;
            default:
                kva kvaVar2 = tvaVar.h;
                float f3 = kvaVar2.d;
                float f4 = kvaVar2.e;
                this.d = f3;
                this.e = f4;
                break;
        }
    }

    @Override // sva
    public final void b(float f, float f2) {
        byte b = this.f;
        pva pvaVar = this.g;
        tva tvaVar = this.h;
        switch (b) {
            case 0:
                kva kvaVar = tvaVar.h;
                kvaVar.i = f;
                kvaVar.j = f2;
                this.d = f;
                this.e = f2;
                pvaVar.a();
                break;
            default:
                kva kvaVar2 = tvaVar.h;
                kvaVar2.d = f;
                kvaVar2.e = f2;
                this.d = f;
                this.e = f2;
                pvaVar.a();
                break;
        }
    }
}
