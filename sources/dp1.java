// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class dp1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qba b;

    public /* synthetic */ dp1(qba qbaVar, byte b) {
        this.a = b;
        this.b = qbaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qba qbaVar = this.b;
        switch (b) {
            case 0:
                if (!qbaVar.Q) {
                    qbaVar.Q = true;
                    qbaVar.a(new dp1(qbaVar, (byte) 2), false);
                    qbaVar.s.invalidate();
                    break;
                }
                break;
            case 1:
                qbaVar.dismiss();
                break;
            case 2:
                qbaVar.getClass();
                cn.g3(new dp1(qbaVar, (byte) 4));
                break;
            case 3:
                cn.g3(new dp1(qbaVar, (byte) 5));
                break;
            case 4:
                qbaVar.c();
                break;
            default:
                qbaVar.b();
                break;
        }
    }
}
