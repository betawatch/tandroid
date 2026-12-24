// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fp1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qca b;

    public /* synthetic */ fp1(qca qcaVar, byte b) {
        this.a = b;
        this.b = qcaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qca qcaVar = this.b;
        switch (b) {
            case 0:
                if (!qcaVar.Q) {
                    qcaVar.Q = true;
                    qcaVar.a(new fp1(qcaVar, (byte) 2), false);
                    qcaVar.s.invalidate();
                    break;
                }
                break;
            case 1:
                qcaVar.dismiss();
                break;
            case 2:
                qcaVar.getClass();
                cn.g3(new fp1(qcaVar, (byte) 4));
                break;
            case 3:
                cn.g3(new fp1(qcaVar, (byte) 5));
                break;
            case 4:
                qcaVar.c();
                break;
            default:
                qcaVar.b();
                break;
        }
    }
}
