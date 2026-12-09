// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class izc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jzc b;

    public /* synthetic */ izc(jzc jzcVar, byte b) {
        this.a = b;
        this.b = jzcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jzc jzcVar = this.b;
        switch (b) {
            case 0:
                bm.f3(new izc(jzcVar, (byte) 1));
                break;
            default:
                jzcVar.a();
                break;
        }
    }
}
