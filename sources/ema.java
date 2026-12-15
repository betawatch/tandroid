// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ema extends gma {
    public final /* synthetic */ byte f;
    public final /* synthetic */ dma g;
    public final /* synthetic */ hma h;

    public /* synthetic */ ema(hma hmaVar, dma dmaVar, byte b) {
        this.f = b;
        this.h = hmaVar;
        this.g = dmaVar;
    }

    @Override // gma
    public final void a() {
        byte b = this.f;
        hma hmaVar = this.h;
        switch (b) {
            case 0:
                yla ylaVar = hmaVar.h;
                float f = ylaVar.i;
                float f2 = ylaVar.j;
                this.d = f;
                this.e = f2;
                break;
            default:
                yla ylaVar2 = hmaVar.h;
                float f3 = ylaVar2.d;
                float f4 = ylaVar2.e;
                this.d = f3;
                this.e = f4;
                break;
        }
    }

    @Override // gma
    public final void b(float f, float f2) {
        byte b = this.f;
        dma dmaVar = this.g;
        hma hmaVar = this.h;
        switch (b) {
            case 0:
                yla ylaVar = hmaVar.h;
                ylaVar.i = f;
                ylaVar.j = f2;
                this.d = f;
                this.e = f2;
                dmaVar.a();
                break;
            default:
                yla ylaVar2 = hmaVar.h;
                ylaVar2.d = f;
                ylaVar2.e = f2;
                this.d = f;
                this.e = f2;
                dmaVar.a();
                break;
        }
    }
}
