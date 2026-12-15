// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class kma extends mma {
    public final /* synthetic */ byte f;
    public final /* synthetic */ jma g;
    public final /* synthetic */ nma h;

    public /* synthetic */ kma(nma nmaVar, jma jmaVar, byte b) {
        this.f = b;
        this.h = nmaVar;
        this.g = jmaVar;
    }

    @Override // mma
    public final void a() {
        byte b = this.f;
        nma nmaVar = this.h;
        switch (b) {
            case 0:
                ema emaVar = nmaVar.h;
                float f = emaVar.i;
                float f2 = emaVar.j;
                this.d = f;
                this.e = f2;
                break;
            default:
                ema emaVar2 = nmaVar.h;
                float f3 = emaVar2.d;
                float f4 = emaVar2.e;
                this.d = f3;
                this.e = f4;
                break;
        }
    }

    @Override // mma
    public final void b(float f, float f2) {
        byte b = this.f;
        jma jmaVar = this.g;
        nma nmaVar = this.h;
        switch (b) {
            case 0:
                ema emaVar = nmaVar.h;
                emaVar.i = f;
                emaVar.j = f2;
                this.d = f;
                this.e = f2;
                jmaVar.a();
                break;
            default:
                ema emaVar2 = nmaVar.h;
                emaVar2.d = f;
                emaVar2.e = f2;
                this.d = f;
                this.e = f2;
                jmaVar.a();
                break;
        }
    }
}
