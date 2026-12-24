// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kk9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ir0 b;
    public final /* synthetic */ yj9 c;

    public /* synthetic */ kk9(ir0 ir0Var, yj9 yj9Var, byte b) {
        this.a = b;
        this.b = ir0Var;
        this.c = yj9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yj9 yj9Var = this.c;
        ir0 ir0Var = this.b;
        switch (b) {
            case 0:
                cn.g3(new kk9(ir0Var, yj9Var, (byte) 1));
                break;
            default:
                ir0Var.removeView(yj9Var);
                break;
        }
    }
}
