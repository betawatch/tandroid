// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lza implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nza b;
    public final /* synthetic */ int c;

    public /* synthetic */ lza(nza nzaVar, int i, byte b) {
        this.a = b;
        this.b = nzaVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        int i = this.c;
        nza nzaVar = this.b;
        switch (b) {
            case 0:
                nzaVar.post(new lza(nzaVar, i, b2));
                break;
            default:
                if (i == nzaVar.h) {
                    nzaVar.f = false;
                    nzaVar.d = true;
                    nzaVar.b();
                    break;
                }
                break;
        }
    }
}
