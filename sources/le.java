// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class le implements md {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qic b;
    public final /* synthetic */ boolean[] c;

    public /* synthetic */ le(byte b, qic qicVar, boolean[] zArr) {
        this.a = b;
        this.b = qicVar;
        this.c = zArr;
    }

    @Override // md
    public final void n(pd pdVar, int i) {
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
                pdVar.dismiss();
                break;
        }
    }
}
