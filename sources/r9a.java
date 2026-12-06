// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class r9a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w9a b;

    public /* synthetic */ r9a(w9a w9aVar, byte b) {
        this.a = b;
        this.b = w9aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        w9a w9aVar = this.b;
        switch (b) {
            case 0:
                w9aVar.Y0(true);
                break;
            case 1:
                w9aVar.d1(true, false);
                break;
            case 2:
                w9aVar.T0();
                break;
            case 3:
                w9aVar.d1(true, false);
                break;
            case 4:
                w9aVar.d1(true, false);
                break;
            case 5:
                w9aVar.d1(true, false);
                break;
            case 6:
                w9aVar.V1.clear();
                w9aVar.W1.clear();
                w9aVar.dismiss();
                break;
            default:
                w9aVar.dismiss();
                break;
        }
    }
}
