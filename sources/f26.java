// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f26 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h26 b;
    public final /* synthetic */ ai8 c;

    public /* synthetic */ f26(h26 h26Var, ai8 ai8Var, byte b) {
        this.a = b;
        this.b = h26Var;
        this.c = ai8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ai8 ai8Var = this.c;
        h26 h26Var = this.b;
        switch (b) {
            case 0:
                an.h3(new f26(h26Var, ai8Var, (byte) 1));
                break;
            default:
                h26Var.i = ai8Var.a;
                break;
        }
    }
}
