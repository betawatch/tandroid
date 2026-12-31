// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class fze implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oze b;

    public /* synthetic */ fze(oze ozeVar, byte b) {
        this.a = b;
        this.b = ozeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        oze ozeVar = this.b;
        switch (b) {
            case 0:
                ozeVar.x();
                break;
            case 1:
                mze mzeVar = ozeVar.Q;
                if (mzeVar != null) {
                    long j = mzeVar.a;
                    if (j > 0) {
                        ozeVar.L = j;
                        break;
                    }
                }
                break;
            case 2:
                hze hzeVar = ozeVar.a;
                if (hzeVar != null) {
                    hzeVar.n0();
                    break;
                }
                break;
            default:
                hze hzeVar2 = ozeVar.a;
                if (hzeVar2 != null) {
                    hzeVar2.v();
                    break;
                }
                break;
        }
    }
}
