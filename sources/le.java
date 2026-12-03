// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
