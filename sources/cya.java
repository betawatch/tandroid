// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cya implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dya b;
    public final /* synthetic */ int c;

    public /* synthetic */ cya(dya dyaVar, int i, byte b) {
        this.a = b;
        this.b = dyaVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        int i = this.c;
        dya dyaVar = this.b;
        switch (b) {
            case 0:
                dyaVar.post(new cya(dyaVar, i, b2));
                break;
            default:
                if (i == dyaVar.h) {
                    dyaVar.f = false;
                    dyaVar.d = true;
                    dyaVar.b();
                    break;
                }
                break;
        }
    }
}
