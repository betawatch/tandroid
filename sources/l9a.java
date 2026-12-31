// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class l9a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hba b;
    public final /* synthetic */ fac c;
    public final /* synthetic */ int d;

    public /* synthetic */ l9a(hba hbaVar, fac facVar, int i, byte b) {
        this.a = b;
        this.b = hbaVar;
        this.c = facVar;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        fac facVar = this.c;
        hba hbaVar = this.b;
        switch (b) {
            case 0:
                facVar.send_state = 2;
                hbaVar.getNotificationCenter().k(23, Integer.valueOf(facVar.id));
                hbaVar.c0(facVar.id);
                hbaVar.h0(facVar.id, i != 0);
                break;
            default:
                facVar.send_state = 0;
                hbaVar.getNotificationCenter().k(20, Integer.valueOf(i));
                break;
        }
    }
}
