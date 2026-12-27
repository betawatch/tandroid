// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ki2 implements iud {
    public final /* synthetic */ byte a;
    public final /* synthetic */ li2 b;

    public /* synthetic */ ki2(li2 li2Var, byte b) {
        this.a = b;
        this.b = li2Var;
    }

    @Override // iud
    public final void a(TLRPC.WallPaper wallPaper) {
        byte b = this.a;
        li2 li2Var = this.b;
        switch (b) {
            case 0:
                ti2 ti2Var = li2Var.a;
                ti2Var.Q1.d();
                ti2Var.dismiss();
                break;
            default:
                ti2 ti2Var2 = li2Var.a;
                ti2Var2.Q1.d();
                ti2Var2.dismiss();
                break;
        }
    }
}
