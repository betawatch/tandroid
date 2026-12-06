// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class se implements td {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mkc b;
    public final /* synthetic */ boolean[] c;

    public /* synthetic */ se(byte b, mkc mkcVar, boolean[] zArr) {
        this.a = b;
        this.b = mkcVar;
        this.c = zArr;
    }

    @Override // td
    public final void r(wd wdVar, int i) {
        byte b = this.a;
        boolean[] zArr = this.c;
        mkc mkcVar = this.b;
        switch (b) {
            case 0:
                mkcVar.a(Boolean.valueOf(zArr[0]));
                break;
            default:
                mkcVar.a(Boolean.TRUE);
                zArr[0] = true;
                wdVar.dismiss();
                break;
        }
    }
}
