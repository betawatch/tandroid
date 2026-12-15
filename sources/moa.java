// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class moa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ooa b;

    public /* synthetic */ moa(ooa ooaVar, byte b) {
        this.a = b;
        this.b = ooaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        ooa ooaVar = this.b;
        switch (b) {
            case 0:
                ooaVar.post(new moa(ooaVar, b2));
                break;
            default:
                ooaVar.c0.N0 = true;
                ooaVar.I.clear();
                ooaVar.J.clear();
                ooaVar.K.clear();
                ooaVar.invalidate();
                break;
        }
    }
}
