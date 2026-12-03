// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class le implements md {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pic b;
    public final /* synthetic */ boolean[] c;

    public /* synthetic */ le(byte b, pic picVar, boolean[] zArr) {
        this.a = b;
        this.b = picVar;
        this.c = zArr;
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        boolean[] zArr = this.c;
        pic picVar = this.b;
        switch (b) {
            case 0:
                picVar.a(Boolean.valueOf(zArr[0]));
                break;
            default:
                picVar.a(Boolean.TRUE);
                zArr[0] = true;
                pdVar.dismiss();
                break;
        }
    }
}
