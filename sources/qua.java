// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class qua extends sua {
    public final /* synthetic */ byte f;
    public final /* synthetic */ pua g;
    public final /* synthetic */ tua h;

    public /* synthetic */ qua(tua tuaVar, pua puaVar, byte b) {
        this.f = b;
        this.h = tuaVar;
        this.g = puaVar;
    }

    @Override // sua
    public final void a() {
        byte b = this.f;
        tua tuaVar = this.h;
        switch (b) {
            case 0:
                kua kuaVar = tuaVar.h;
                float f = kuaVar.i;
                float f2 = kuaVar.j;
                this.d = f;
                this.e = f2;
                break;
            default:
                kua kuaVar2 = tuaVar.h;
                float f3 = kuaVar2.d;
                float f4 = kuaVar2.e;
                this.d = f3;
                this.e = f4;
                break;
        }
    }

    @Override // sua
    public final void b(float f, float f2) {
        byte b = this.f;
        pua puaVar = this.g;
        tua tuaVar = this.h;
        switch (b) {
            case 0:
                kua kuaVar = tuaVar.h;
                kuaVar.i = f;
                kuaVar.j = f2;
                this.d = f;
                this.e = f2;
                puaVar.a();
                break;
            default:
                kua kuaVar2 = tuaVar.h;
                kuaVar2.d = f;
                kuaVar2.e = f2;
                this.d = f;
                this.e = f2;
                puaVar.a();
                break;
        }
    }
}
