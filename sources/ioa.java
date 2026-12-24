// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class ioa extends koa {
    public final /* synthetic */ byte f;
    public final /* synthetic */ hoa g;
    public final /* synthetic */ loa h;

    public /* synthetic */ ioa(loa loaVar, hoa hoaVar, byte b) {
        this.f = b;
        this.h = loaVar;
        this.g = hoaVar;
    }

    @Override // koa
    public final void a() {
        byte b = this.f;
        loa loaVar = this.h;
        switch (b) {
            case 0:
                coa coaVar = loaVar.h;
                float f = coaVar.i;
                float f2 = coaVar.j;
                this.d = f;
                this.e = f2;
                break;
            default:
                coa coaVar2 = loaVar.h;
                float f3 = coaVar2.d;
                float f4 = coaVar2.e;
                this.d = f3;
                this.e = f4;
                break;
        }
    }

    @Override // koa
    public final void b(float f, float f2) {
        byte b = this.f;
        hoa hoaVar = this.g;
        loa loaVar = this.h;
        switch (b) {
            case 0:
                coa coaVar = loaVar.h;
                coaVar.i = f;
                coaVar.j = f2;
                this.d = f;
                this.e = f2;
                hoaVar.a();
                break;
            default:
                coa coaVar2 = loaVar.h;
                coaVar2.d = f;
                coaVar2.e = f2;
                this.d = f;
                this.e = f2;
                hoaVar.a();
                break;
        }
    }
}
