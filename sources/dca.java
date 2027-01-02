// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class dca extends fca {
    public final /* synthetic */ byte f;
    public final /* synthetic */ cca g;
    public final /* synthetic */ gca h;

    public /* synthetic */ dca(gca gcaVar, cca ccaVar, byte b) {
        this.f = b;
        this.h = gcaVar;
        this.g = ccaVar;
    }

    @Override // fca
    public final void a() {
        byte b = this.f;
        gca gcaVar = this.h;
        switch (b) {
            case 0:
                wba wbaVar = gcaVar.h;
                float f = wbaVar.i;
                float f2 = wbaVar.j;
                this.d = f;
                this.e = f2;
                break;
            default:
                wba wbaVar2 = gcaVar.h;
                float f3 = wbaVar2.d;
                float f4 = wbaVar2.e;
                this.d = f3;
                this.e = f4;
                break;
        }
    }

    @Override // fca
    public final void b(float f, float f2) {
        byte b = this.f;
        cca ccaVar = this.g;
        gca gcaVar = this.h;
        switch (b) {
            case 0:
                wba wbaVar = gcaVar.h;
                wbaVar.i = f;
                wbaVar.j = f2;
                this.d = f;
                this.e = f2;
                ccaVar.a();
                break;
            default:
                wba wbaVar2 = gcaVar.h;
                wbaVar2.d = f;
                wbaVar2.e = f2;
                this.d = f;
                this.e = f2;
                ccaVar.a();
                break;
        }
    }
}
