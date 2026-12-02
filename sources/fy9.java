// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final /* synthetic */ class fy9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hy9 b;

    public /* synthetic */ fy9(hy9 hy9Var, byte b) {
        this.a = b;
        this.b = hy9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hy9 hy9Var = this.b;
        switch (b) {
            case 0:
                hy9Var.o = false;
                hy9Var.l = false;
                break;
            case 1:
                hy9Var.o = false;
                break;
            case 2:
                hy9Var.k();
                break;
            case 3:
                hy9Var.g(false);
                break;
            default:
                if (!hy9Var.o) {
                    hy9Var.o = true;
                    ArrayList arrayList = new ArrayList(hy9Var.j);
                    vi7 a0 = vi7.a0(hy9Var.a);
                    a0.a.c(new sr9((Object) hy9Var, (Object) a0, (Object) arrayList, (byte) 7));
                    break;
                }
                break;
        }
    }
}
