// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class tva implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p b;
    public final /* synthetic */ g61[] c;
    public final /* synthetic */ yrd d;
    public final /* synthetic */ String e;

    public /* synthetic */ tva(p pVar, g61[] g61VarArr, yrd yrdVar, String str, byte b) {
        this.a = b;
        this.b = pVar;
        this.c = g61VarArr;
        this.d = yrdVar;
        this.e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.e;
        yrd yrdVar = this.d;
        g61[] g61VarArr = this.c;
        p pVar = this.b;
        switch (b) {
            case 0:
                pVar.a(g61VarArr[0], rf6.a0(null, null, 2131749239, wj0.h().e(yrdVar.floor_price, yrdVar.currency), str));
                break;
            default:
                pVar.a(g61VarArr[0], rf6.a0(null, null, 2131749247, wj0.h().e(yrdVar.average_price, yrdVar.currency), str));
                break;
        }
    }
}
