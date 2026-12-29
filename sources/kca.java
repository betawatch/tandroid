// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class kca implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qca b;

    public /* synthetic */ kca(qca qcaVar, byte b) {
        this.a = b;
        this.b = qcaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qca qcaVar = this.b;
        switch (b) {
            case 0:
                qcaVar.Z0(true);
                break;
            case 1:
                qcaVar.e1(true, false);
                break;
            case 2:
                qcaVar.U0();
                break;
            case 3:
                qcaVar.e1(true, false);
                break;
            case 4:
                qcaVar.e1(true, false);
                break;
            case 5:
                qcaVar.e1(true, false);
                break;
            case 6:
                qcaVar.Y1.clear();
                qcaVar.Z1.clear();
                qcaVar.dismiss();
                break;
            default:
                qcaVar.dismiss();
                break;
        }
    }
}
