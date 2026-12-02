// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mya implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q0b b;

    public /* synthetic */ mya(q0b q0bVar, byte b) {
        this.a = b;
        this.b = q0bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        q0b q0bVar = this.b;
        switch (b) {
            case 0:
                q0bVar.V1();
                break;
            case 1:
                q0bVar.onBackPressed();
                break;
            default:
                new rh5(q0bVar.getContext()).show();
                break;
        }
    }
}
