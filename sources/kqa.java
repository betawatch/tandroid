// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kqa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mqa b;

    public /* synthetic */ kqa(mqa mqaVar, byte b) {
        this.a = b;
        this.b = mqaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        mqa mqaVar = this.b;
        switch (b) {
            case 0:
                mqaVar.post(new kqa(mqaVar, b2));
                break;
            default:
                mqaVar.c0.N0 = true;
                mqaVar.I.clear();
                mqaVar.J.clear();
                mqaVar.K.clear();
                mqaVar.invalidate();
                break;
        }
    }
}
