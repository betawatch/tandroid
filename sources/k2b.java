// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class k2b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p b;
    public final /* synthetic */ s61[] c;
    public final /* synthetic */ ejd d;
    public final /* synthetic */ String e;

    public /* synthetic */ k2b(p pVar, s61[] s61VarArr, ejd ejdVar, String str, byte b) {
        this.a = b;
        this.b = pVar;
        this.c = s61VarArr;
        this.d = ejdVar;
        this.e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.e;
        ejd ejdVar = this.d;
        s61[] s61VarArr = this.c;
        p pVar = this.b;
        switch (b) {
            case 0:
                pVar.a(s61VarArr[0], fj6.a0(null, null, 2131749239, ck0.h().e(ejdVar.floor_price, ejdVar.currency), str));
                break;
            default:
                pVar.a(s61VarArr[0], fj6.a0(null, null, 2131749247, ck0.h().e(ejdVar.average_price, ejdVar.currency), str));
                break;
        }
    }
}
