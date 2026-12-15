// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class hma extends jma {
    public final /* synthetic */ byte f;
    public final /* synthetic */ gma g;
    public final /* synthetic */ kma h;

    public /* synthetic */ hma(kma kmaVar, gma gmaVar, byte b) {
        this.f = b;
        this.h = kmaVar;
        this.g = gmaVar;
    }

    @Override // jma
    public final void a() {
        byte b = this.f;
        kma kmaVar = this.h;
        switch (b) {
            case 0:
                bma bmaVar = kmaVar.h;
                float f = bmaVar.i;
                float f2 = bmaVar.j;
                this.d = f;
                this.e = f2;
                break;
            default:
                bma bmaVar2 = kmaVar.h;
                float f3 = bmaVar2.d;
                float f4 = bmaVar2.e;
                this.d = f3;
                this.e = f4;
                break;
        }
    }

    @Override // jma
    public final void b(float f, float f2) {
        byte b = this.f;
        gma gmaVar = this.g;
        kma kmaVar = this.h;
        switch (b) {
            case 0:
                bma bmaVar = kmaVar.h;
                bmaVar.i = f;
                bmaVar.j = f2;
                this.d = f;
                this.e = f2;
                gmaVar.a();
                break;
            default:
                bma bmaVar2 = kmaVar.h;
                bmaVar2.d = f;
                bmaVar2.e = f2;
                this.d = f;
                this.e = f2;
                gmaVar.a();
                break;
        }
    }
}
