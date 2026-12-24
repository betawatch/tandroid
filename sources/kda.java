// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kda implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pda b;

    public /* synthetic */ kda(pda pdaVar, byte b) {
        this.a = b;
        this.b = pdaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pda pdaVar = this.b;
        switch (b) {
            case 0:
                pdaVar.Z0(true);
                break;
            case 1:
                pdaVar.e1(true, false);
                break;
            case 2:
                pdaVar.U0();
                break;
            case 3:
                pdaVar.e1(true, false);
                break;
            case 4:
                pdaVar.e1(true, false);
                break;
            case 5:
                pdaVar.e1(true, false);
                break;
            case 6:
                pdaVar.V1.clear();
                pdaVar.W1.clear();
                pdaVar.dismiss();
                break;
            default:
                pdaVar.dismiss();
                break;
        }
    }
}
