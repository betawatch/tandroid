// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final /* synthetic */ class agb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ohb b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ agb(ohb ohbVar, boolean z, byte b) {
        this.a = b;
        this.b = ohbVar;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        ohb ohbVar = this.b;
        switch (b) {
            case 0:
                ohbVar.S = null;
                ohbVar.e = false;
                ohbVar.p(z);
                break;
            case 1:
                ohbVar.d(z);
                break;
            default:
                if (!z) {
                    ohbVar.K0.b(false, false);
                    break;
                }
                break;
        }
    }
}
