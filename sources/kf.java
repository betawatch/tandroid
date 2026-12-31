// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class kf implements te {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yjf b;
    public final /* synthetic */ boolean[] c;

    public /* synthetic */ kf(byte b, yjf yjfVar, boolean[] zArr) {
        this.a = b;
        this.b = yjfVar;
        this.c = zArr;
    }

    @Override // te
    public final void q(bf bfVar, int i) {
        byte b = this.a;
        boolean[] zArr = this.c;
        yjf yjfVar = this.b;
        switch (b) {
            case 0:
                yjfVar.a(Boolean.valueOf(zArr[0]));
                break;
            default:
                yjfVar.a(Boolean.TRUE);
                zArr[0] = true;
                bfVar.dismiss();
                break;
        }
    }
}
