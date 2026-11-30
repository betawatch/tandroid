// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class do7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ go7 b;
    public final /* synthetic */ ww9 c;
    public final /* synthetic */ String d;

    public /* synthetic */ do7(go7 go7Var, ww9 ww9Var, String str, byte b) {
        this.a = b;
        this.b = go7Var;
        this.c = ww9Var;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        ww9 ww9Var = this.c;
        go7 go7Var = this.b;
        switch (b) {
            case 0:
                ww9Var.dismiss();
                gl.g(str);
                e31.b0(go7Var.a).i(sc6.M0(2131742844, null)).j();
                break;
            case 1:
                go7Var.getClass();
                ww9Var.dismiss();
                gl.g("@".concat(str));
                e31.b0(go7Var.a).i(sc6.M0(2131743312, null)).j();
                break;
            case 2:
                ww9Var.dismiss();
                gl.g(str);
                e31.b0(go7Var.a).i(sc6.M0(2131752526, null)).j();
                break;
            default:
                ww9Var.dismiss();
                gl.g(str);
                e31.b0(go7Var.a).i(sc6.M0(2131746054, null)).j();
                break;
        }
    }
}
