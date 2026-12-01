// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qua implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rua b;
    public final /* synthetic */ int c;

    public /* synthetic */ qua(rua ruaVar, int i, byte b) {
        this.a = b;
        this.b = ruaVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        int i = this.c;
        rua ruaVar = this.b;
        switch (b) {
            case 0:
                ruaVar.post(new qua(ruaVar, i, b2));
                break;
            default:
                if (i == ruaVar.h) {
                    ruaVar.f = false;
                    ruaVar.d = true;
                    ruaVar.b();
                    break;
                }
                break;
        }
    }
}
