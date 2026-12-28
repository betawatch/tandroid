// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class p0b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p b;
    public final /* synthetic */ r61[] c;
    public final /* synthetic */ kgd d;
    public final /* synthetic */ String e;

    public /* synthetic */ p0b(p pVar, r61[] r61VarArr, kgd kgdVar, String str, byte b) {
        this.a = b;
        this.b = pVar;
        this.c = r61VarArr;
        this.d = kgdVar;
        this.e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.e;
        kgd kgdVar = this.d;
        r61[] r61VarArr = this.c;
        p pVar = this.b;
        switch (b) {
            case 0:
                pVar.a(r61VarArr[0], ki6.a0(null, null, 2131749239, ck0.h().e(kgdVar.floor_price, kgdVar.currency), str));
                break;
            default:
                pVar.a(r61VarArr[0], ki6.a0(null, null, 2131749247, ck0.h().e(kgdVar.average_price, kgdVar.currency), str));
                break;
        }
    }
}
