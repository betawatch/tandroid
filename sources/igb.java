// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class igb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ohb b;

    public /* synthetic */ igb(ohb ohbVar, byte b) {
        this.a = b;
        this.b = ohbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ohb ohbVar = this.b;
        switch (b) {
            case 0:
                ohbVar.j0(false);
                ohbVar.f2 = null;
                break;
            case 1:
                ohbVar.j0(false);
                ohbVar.f2 = null;
                break;
            default:
                ohbVar.T();
                break;
        }
    }
}
