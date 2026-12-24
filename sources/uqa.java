// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uqa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kua b;
    public final /* synthetic */ int c;

    public /* synthetic */ uqa(kua kuaVar, int i, byte b) {
        this.a = b;
        this.b = kuaVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        kua kuaVar = this.b;
        switch (b) {
            case 0:
                kuaVar.a1(i, kuaVar.Z0, kuaVar.h1);
                break;
            case 1:
                kuaVar.t1(i, false);
                break;
            case 2:
                kuaVar.u1(i);
                break;
            case 3:
                kuaVar.b1(i, kuaVar.Z0, kuaVar.h1);
                break;
            default:
                kuaVar.u1(i);
                break;
        }
    }
}
