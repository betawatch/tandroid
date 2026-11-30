// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class mfa extends ofa {
    public final /* synthetic */ byte f;
    public final /* synthetic */ lfa g;
    public final /* synthetic */ pfa h;

    public /* synthetic */ mfa(pfa pfaVar, lfa lfaVar, byte b) {
        this.f = b;
        this.h = pfaVar;
        this.g = lfaVar;
    }

    @Override // ofa
    public final void a() {
        byte b = this.f;
        pfa pfaVar = this.h;
        switch (b) {
            case 0:
                gfa gfaVar = pfaVar.h;
                float f = gfaVar.i;
                float f2 = gfaVar.j;
                this.d = f;
                this.e = f2;
                break;
            default:
                gfa gfaVar2 = pfaVar.h;
                float f3 = gfaVar2.d;
                float f4 = gfaVar2.e;
                this.d = f3;
                this.e = f4;
                break;
        }
    }

    @Override // ofa
    public final void b(float f, float f2) {
        byte b = this.f;
        lfa lfaVar = this.g;
        pfa pfaVar = this.h;
        switch (b) {
            case 0:
                gfa gfaVar = pfaVar.h;
                gfaVar.i = f;
                gfaVar.j = f2;
                this.d = f;
                this.e = f2;
                lfaVar.a();
                break;
            default:
                gfa gfaVar2 = pfaVar.h;
                gfaVar2.d = f;
                gfaVar2.e = f2;
                this.d = f;
                this.e = f2;
                lfaVar.a();
                break;
        }
    }
}
