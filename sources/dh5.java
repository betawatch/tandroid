// default package

import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class dh5 implements r28 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ dh5(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object[] objArr) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                c cVar = (c) obj3;
                ah5 ah5Var = (ah5) obj2;
                Runnable[] runnableArr = (Runnable[]) obj;
                if (((int[]) obj4)[0] == 2 && cVar.C() >= ah5Var.c) {
                    runnableArr[0].run();
                    break;
                }
                break;
            default:
                v28 v28Var = (v28) obj3;
                r28[] r28VarArr = (r28[]) obj2;
                Runnable runnable = (Runnable) obj;
                if (((hf5) obj4).d() != null) {
                    v28Var.n(r28VarArr[0], v28.k4);
                    runnable.run();
                    break;
                }
                break;
        }
    }
}
