// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class me implements nd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qic b;
    public final /* synthetic */ boolean[] c;

    public /* synthetic */ me(byte b, qic qicVar, boolean[] zArr) {
        this.a = b;
        this.b = qicVar;
        this.c = zArr;
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        boolean[] zArr = this.c;
        qic qicVar = this.b;
        switch (b) {
            case 0:
                qicVar.a(Boolean.valueOf(zArr[0]));
                break;
            default:
                qicVar.a(Boolean.TRUE);
                zArr[0] = true;
                qdVar.dismiss();
                break;
        }
    }
}
