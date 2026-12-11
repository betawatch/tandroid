// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class uka extends wka {
    public final /* synthetic */ byte f;
    public final /* synthetic */ tka g;
    public final /* synthetic */ xka h;

    public /* synthetic */ uka(xka xkaVar, tka tkaVar, byte b) {
        this.f = b;
        this.h = xkaVar;
        this.g = tkaVar;
    }

    @Override // wka
    public final void a() {
        byte b = this.f;
        xka xkaVar = this.h;
        switch (b) {
            case 0:
                oka okaVar = xkaVar.h;
                float f = okaVar.i;
                float f2 = okaVar.j;
                this.d = f;
                this.e = f2;
                break;
            default:
                oka okaVar2 = xkaVar.h;
                float f3 = okaVar2.d;
                float f4 = okaVar2.e;
                this.d = f3;
                this.e = f4;
                break;
        }
    }

    @Override // wka
    public final void b(float f, float f2) {
        byte b = this.f;
        tka tkaVar = this.g;
        xka xkaVar = this.h;
        switch (b) {
            case 0:
                oka okaVar = xkaVar.h;
                okaVar.i = f;
                okaVar.j = f2;
                this.d = f;
                this.e = f2;
                tkaVar.a();
                break;
            default:
                oka okaVar2 = xkaVar.h;
                okaVar2.d = f;
                okaVar2.e = f2;
                this.d = f;
                this.e = f2;
                tkaVar.a();
                break;
        }
    }
}
