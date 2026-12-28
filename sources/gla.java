// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class gla extends ila {
    public final /* synthetic */ byte f;
    public final /* synthetic */ fla g;
    public final /* synthetic */ jla h;

    public /* synthetic */ gla(jla jlaVar, fla flaVar, byte b) {
        this.f = b;
        this.h = jlaVar;
        this.g = flaVar;
    }

    @Override // ila
    public final void a() {
        byte b = this.f;
        jla jlaVar = this.h;
        switch (b) {
            case 0:
                ala alaVar = jlaVar.h;
                float f = alaVar.i;
                float f2 = alaVar.j;
                this.d = f;
                this.e = f2;
                break;
            default:
                ala alaVar2 = jlaVar.h;
                float f3 = alaVar2.d;
                float f4 = alaVar2.e;
                this.d = f3;
                this.e = f4;
                break;
        }
    }

    @Override // ila
    public final void b(float f, float f2) {
        byte b = this.f;
        fla flaVar = this.g;
        jla jlaVar = this.h;
        switch (b) {
            case 0:
                ala alaVar = jlaVar.h;
                alaVar.i = f;
                alaVar.j = f2;
                this.d = f;
                this.e = f2;
                flaVar.a();
                break;
            default:
                ala alaVar2 = jlaVar.h;
                alaVar2.d = f;
                alaVar2.e = f2;
                this.d = f;
                this.e = f2;
                flaVar.a();
                break;
        }
    }
}
