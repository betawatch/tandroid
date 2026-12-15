// default package

import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class fb5 implements kv7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ fb5(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    @Override // kv7
    public final void didReceivedNotification(int i, int i2, Object[] objArr) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                c cVar = (c) obj3;
                bb5 bb5Var = (bb5) obj2;
                Runnable[] runnableArr = (Runnable[]) obj;
                if (((int[]) obj4)[0] == 2 && cVar.A() >= bb5Var.c) {
                    runnableArr[0].run();
                    break;
                }
                break;
            default:
                ov7 ov7Var = (ov7) obj3;
                kv7[] kv7VarArr = (kv7[]) obj2;
                Runnable runnable = (Runnable) obj;
                if (((j95) obj4).b() != null) {
                    ov7Var.n(kv7VarArr[0], ov7.g4);
                    runnable.run();
                    break;
                }
                break;
        }
    }
}
