// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class fka extends hka {
    public final /* synthetic */ byte f;
    public final /* synthetic */ eka g;
    public final /* synthetic */ ika h;

    public /* synthetic */ fka(ika ikaVar, eka ekaVar, byte b) {
        this.f = b;
        this.h = ikaVar;
        this.g = ekaVar;
    }

    @Override // hka
    public final void a() {
        byte b = this.f;
        ika ikaVar = this.h;
        switch (b) {
            case 0:
                zja zjaVar = ikaVar.h;
                float f = zjaVar.i;
                float f2 = zjaVar.j;
                this.d = f;
                this.e = f2;
                break;
            default:
                zja zjaVar2 = ikaVar.h;
                float f3 = zjaVar2.d;
                float f4 = zjaVar2.e;
                this.d = f3;
                this.e = f4;
                break;
        }
    }

    @Override // hka
    public final void b(float f, float f2) {
        byte b = this.f;
        eka ekaVar = this.g;
        ika ikaVar = this.h;
        switch (b) {
            case 0:
                zja zjaVar = ikaVar.h;
                zjaVar.i = f;
                zjaVar.j = f2;
                this.d = f;
                this.e = f2;
                ekaVar.a();
                break;
            default:
                zja zjaVar2 = ikaVar.h;
                zjaVar2.d = f;
                zjaVar2.e = f2;
                this.d = f;
                this.e = f2;
                ekaVar.a();
                break;
        }
    }
}
