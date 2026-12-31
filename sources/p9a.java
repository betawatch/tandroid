// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class p9a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hba b;
    public final /* synthetic */ fac c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ p9a(hba hbaVar, fac facVar, boolean z, byte b) {
        this.a = b;
        this.b = hbaVar;
        this.c = facVar;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        fac facVar = this.c;
        hba hbaVar = this.b;
        switch (b) {
            case 0:
                hbaVar.c0(facVar.id);
                hbaVar.h0(facVar.id, z);
                break;
            case 1:
                hbaVar.c0(facVar.id);
                hbaVar.h0(facVar.id, z);
                break;
            default:
                hbaVar.f0(facVar, z);
                break;
        }
    }
}
