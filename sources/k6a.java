// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class k6a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q6a b;

    public /* synthetic */ k6a(q6a q6aVar, byte b) {
        this.a = b;
        this.b = q6aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        q6a q6aVar = this.b;
        switch (b) {
            case 0:
                q6aVar.Z0(true);
                break;
            case 1:
                q6aVar.e1(true, false);
                break;
            case 2:
                q6aVar.U0();
                break;
            case 3:
                q6aVar.e1(true, false);
                break;
            case 4:
                q6aVar.e1(true, false);
                break;
            case 5:
                q6aVar.e1(true, false);
                break;
            case 6:
                q6aVar.Y1.clear();
                q6aVar.Z1.clear();
                q6aVar.dismiss();
                break;
            default:
                q6aVar.dismiss();
                break;
        }
    }
}
