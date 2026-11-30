// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class sga extends uga {
    public final /* synthetic */ byte f;
    public final /* synthetic */ rga g;
    public final /* synthetic */ vga h;

    public /* synthetic */ sga(vga vgaVar, rga rgaVar, byte b) {
        this.f = b;
        this.h = vgaVar;
        this.g = rgaVar;
    }

    @Override // uga
    public final void a() {
        byte b = this.f;
        vga vgaVar = this.h;
        switch (b) {
            case 0:
                mga mgaVar = vgaVar.h;
                float f = mgaVar.i;
                float f2 = mgaVar.j;
                this.d = f;
                this.e = f2;
                break;
            default:
                mga mgaVar2 = vgaVar.h;
                float f3 = mgaVar2.d;
                float f4 = mgaVar2.e;
                this.d = f3;
                this.e = f4;
                break;
        }
    }

    @Override // uga
    public final void b(float f, float f2) {
        byte b = this.f;
        rga rgaVar = this.g;
        vga vgaVar = this.h;
        switch (b) {
            case 0:
                mga mgaVar = vgaVar.h;
                mgaVar.i = f;
                mgaVar.j = f2;
                this.d = f;
                this.e = f2;
                rgaVar.a();
                break;
            default:
                mga mgaVar2 = vgaVar.h;
                mgaVar2.d = f;
                mgaVar2.e = f2;
                this.d = f;
                this.e = f2;
                rgaVar.a();
                break;
        }
    }
}
