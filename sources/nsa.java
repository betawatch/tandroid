// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nsa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ osa b;
    public final /* synthetic */ int c;

    public /* synthetic */ nsa(osa osaVar, int i, byte b) {
        this.a = b;
        this.b = osaVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        int i = this.c;
        osa osaVar = this.b;
        switch (b) {
            case 0:
                osaVar.post(new nsa(osaVar, i, b2));
                break;
            default:
                if (i == osaVar.h) {
                    osaVar.f = false;
                    osaVar.d = true;
                    osaVar.b();
                    break;
                }
                break;
        }
    }
}
