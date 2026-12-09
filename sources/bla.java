// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class bla extends dla {
    public final /* synthetic */ byte f;
    public final /* synthetic */ ala g;
    public final /* synthetic */ ela h;

    public /* synthetic */ bla(ela elaVar, ala alaVar, byte b) {
        this.f = b;
        this.h = elaVar;
        this.g = alaVar;
    }

    @Override // dla
    public final void a() {
        byte b = this.f;
        ela elaVar = this.h;
        switch (b) {
            case 0:
                uka ukaVar = elaVar.h;
                float f = ukaVar.i;
                float f2 = ukaVar.j;
                this.d = f;
                this.e = f2;
                break;
            default:
                uka ukaVar2 = elaVar.h;
                float f3 = ukaVar2.d;
                float f4 = ukaVar2.e;
                this.d = f3;
                this.e = f4;
                break;
        }
    }

    @Override // dla
    public final void b(float f, float f2) {
        byte b = this.f;
        ala alaVar = this.g;
        ela elaVar = this.h;
        switch (b) {
            case 0:
                uka ukaVar = elaVar.h;
                ukaVar.i = f;
                ukaVar.j = f2;
                this.d = f;
                this.e = f2;
                alaVar.a();
                break;
            default:
                uka ukaVar2 = elaVar.h;
                ukaVar2.d = f;
                ukaVar2.e = f2;
                this.d = f;
                this.e = f2;
                alaVar.a();
                break;
        }
    }
}
