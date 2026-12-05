// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class uja extends wja {
    public final /* synthetic */ byte f;
    public final /* synthetic */ tja g;
    public final /* synthetic */ xja h;

    public /* synthetic */ uja(xja xjaVar, tja tjaVar, byte b) {
        this.f = b;
        this.h = xjaVar;
        this.g = tjaVar;
    }

    @Override // wja
    public final void a() {
        byte b = this.f;
        xja xjaVar = this.h;
        switch (b) {
            case 0:
                oja ojaVar = xjaVar.h;
                float f = ojaVar.i;
                float f2 = ojaVar.j;
                this.d = f;
                this.e = f2;
                break;
            default:
                oja ojaVar2 = xjaVar.h;
                float f3 = ojaVar2.d;
                float f4 = ojaVar2.e;
                this.d = f3;
                this.e = f4;
                break;
        }
    }

    @Override // wja
    public final void b(float f, float f2) {
        byte b = this.f;
        tja tjaVar = this.g;
        xja xjaVar = this.h;
        switch (b) {
            case 0:
                oja ojaVar = xjaVar.h;
                ojaVar.i = f;
                ojaVar.j = f2;
                this.d = f;
                this.e = f2;
                tjaVar.a();
                break;
            default:
                oja ojaVar2 = xjaVar.h;
                ojaVar2.d = f;
                ojaVar2.e = f2;
                this.d = f;
                this.e = f2;
                tjaVar.a();
                break;
        }
    }
}
