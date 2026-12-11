// default package

import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class na5 implements nu7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ na5(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object[] objArr) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                c cVar = (c) obj3;
                ka5 ka5Var = (ka5) obj2;
                Runnable[] runnableArr = (Runnable[]) obj;
                if (((int[]) obj4)[0] == 2 && cVar.A() >= ka5Var.c) {
                    runnableArr[0].run();
                    break;
                }
                break;
            default:
                ru7 ru7Var = (ru7) obj3;
                nu7[] nu7VarArr = (nu7[]) obj2;
                Runnable runnable = (Runnable) obj;
                if (((s85) obj4).b() != null) {
                    ru7Var.n(nu7VarArr[0], ru7.g4);
                    runnable.run();
                    break;
                }
                break;
        }
    }
}
