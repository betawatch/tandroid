// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class cfc implements td {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lfc b;

    public /* synthetic */ cfc(lfc lfcVar, byte b) {
        this.a = b;
        this.b = lfcVar;
    }

    @Override // td
    public final void r(wd wdVar, int i) {
        byte b = this.a;
        lfc lfcVar = this.b;
        switch (b) {
            case 0:
                lfcVar.finishFragment();
                break;
            case 1:
                lfcVar.G0();
                lfcVar.finishFragment();
                break;
            case 2:
                lfcVar.S = "";
                lfcVar.J0(false);
                break;
            case 3:
                lfcVar.o0();
                break;
            default:
                lfcVar.u0();
                break;
        }
    }
}
