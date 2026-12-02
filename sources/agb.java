// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
