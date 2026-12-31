// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class rga extends tga {
    public final /* synthetic */ byte f;
    public final /* synthetic */ qga g;
    public final /* synthetic */ uga h;

    public /* synthetic */ rga(uga ugaVar, qga qgaVar, byte b) {
        this.f = b;
        this.h = ugaVar;
        this.g = qgaVar;
    }

    @Override // tga
    public final void a() {
        byte b = this.f;
        uga ugaVar = this.h;
        switch (b) {
            case 0:
                kga kgaVar = ugaVar.h;
                float f = kgaVar.i;
                float f2 = kgaVar.j;
                this.d = f;
                this.e = f2;
                break;
            default:
                kga kgaVar2 = ugaVar.h;
                float f3 = kgaVar2.d;
                float f4 = kgaVar2.e;
                this.d = f3;
                this.e = f4;
                break;
        }
    }

    @Override // tga
    public final void b(float f, float f2) {
        byte b = this.f;
        qga qgaVar = this.g;
        uga ugaVar = this.h;
        switch (b) {
            case 0:
                kga kgaVar = ugaVar.h;
                kgaVar.i = f;
                kgaVar.j = f2;
                this.d = f;
                this.e = f2;
                qgaVar.a();
                break;
            default:
                kga kgaVar2 = ugaVar.h;
                kgaVar2.d = f;
                kgaVar2.e = f2;
                this.d = f;
                this.e = f2;
                qgaVar.a();
                break;
        }
    }
}
