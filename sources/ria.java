// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ria implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tia b;

    public /* synthetic */ ria(tia tiaVar, byte b) {
        this.a = b;
        this.b = tiaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        tia tiaVar = this.b;
        switch (b) {
            case 0:
                tiaVar.post(new ria(tiaVar, b2));
                break;
            default:
                tiaVar.f0.N0 = true;
                tiaVar.L.clear();
                tiaVar.M.clear();
                tiaVar.N.clear();
                tiaVar.invalidate();
                break;
        }
    }
}
