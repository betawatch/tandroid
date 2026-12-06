// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class tn1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gw1 b;
    public final /* synthetic */ o1a c;
    public final /* synthetic */ String d;

    public /* synthetic */ tn1(gw1 gw1Var, o1a o1aVar, String str, byte b) {
        this.a = b;
        this.b = gw1Var;
        this.c = o1aVar;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        o1a o1aVar = this.c;
        gw1 gw1Var = this.b;
        switch (b) {
            case 0:
                o1aVar.dismiss();
                ul.g(str);
                h41.b0(gw1Var).i(fg6.M0(2131746010, null)).j();
                break;
            case 1:
                gw1Var.getClass();
                o1aVar.dismiss();
                ul.g(str);
                h41.b0(gw1Var).i(fg6.M0(2131742794, null)).j();
                break;
            case 2:
                o1aVar.dismiss();
                ul.g("@".concat(str));
                h41.b0(gw1Var).i(fg6.M0(2131743262, null)).j();
                break;
            default:
                o1aVar.dismiss();
                ul.g(str);
                h41.b0(gw1Var).i(fg6.M0(2131752527, null)).j();
                break;
        }
    }
}
