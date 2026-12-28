// default package

import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class uc5 implements uv7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ uc5(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object[] objArr) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                c cVar = (c) obj3;
                rc5 rc5Var = (rc5) obj2;
                Runnable[] runnableArr = (Runnable[]) obj;
                if (((int[]) obj4)[0] == 2 && cVar.C() >= rc5Var.c) {
                    runnableArr[0].run();
                    break;
                }
                break;
            default:
                yv7 yv7Var = (yv7) obj3;
                uv7[] uv7VarArr = (uv7[]) obj2;
                Runnable runnable = (Runnable) obj;
                if (((za5) obj4).d() != null) {
                    yv7Var.n(uv7VarArr[0], yv7.k4);
                    runnable.run();
                    break;
                }
                break;
        }
    }
}
