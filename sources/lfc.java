// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lfc implements ngc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qfc b;

    public /* synthetic */ lfc(qfc qfcVar, byte b) {
        this.a = b;
        this.b = qfcVar;
    }

    @Override // ngc
    public final void a(Object obj) {
        byte b = this.a;
        qfc qfcVar = this.b;
        switch (b) {
            case 0:
                ((Boolean) obj).getClass();
                qfcVar.dismiss();
                break;
            default:
                qfcVar.i2 = (String) obj;
                mqa mqaVar = qfcVar.p2;
                hl.r(mqaVar);
                hl.e3(mqaVar, 350L);
                break;
        }
    }
}
