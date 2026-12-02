// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l6a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oz b;

    public /* synthetic */ l6a(oz ozVar, byte b) {
        this.a = b;
        this.b = ozVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        oz ozVar = this.b;
        switch (b) {
            case 0:
                ol.F3(((p5a) ozVar.g2).h);
                break;
            default:
                ozVar.requestFocus();
                break;
        }
    }
}
