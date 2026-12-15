// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n9b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dab b;

    public /* synthetic */ n9b(dab dabVar, byte b) {
        this.a = b;
        this.b = dabVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dab dabVar = this.b;
        switch (b) {
            case 0:
                dabVar.J1 = true;
                dabVar.z0(null);
                bm.g3(new n9b(dabVar, (byte) 1), 240L);
                break;
            case 1:
                dabVar.dismiss();
                break;
            default:
                s9b s9bVar = dabVar.o1;
                s9bVar.G = false;
                s9bVar.invalidate();
                break;
        }
    }
}
