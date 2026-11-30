// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mw4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ow4 b;

    public /* synthetic */ mw4(ow4 ow4Var, byte b) {
        this.a = b;
        this.b = ow4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ow4 ow4Var = this.b;
        switch (b) {
            case 0:
                ow4Var.E();
                break;
            default:
                String str = "https://t.me/giftcode/" + ow4Var.h;
                dk3 dk3Var = new dk3(me4.j(3, "onlySelect", "dialogsType", true));
                dk3Var.E2 = new d44(ow4Var, str, (byte) 4);
                ow4Var.e.presentFragment(dk3Var);
                ((pw4) ow4Var).r.dismiss();
                break;
        }
    }
}
