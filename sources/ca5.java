// default package

import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class ca5 implements ss7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ca5(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object[] objArr) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                c cVar = (c) obj3;
                z95 z95Var = (z95) obj2;
                Runnable[] runnableArr = (Runnable[]) obj;
                if (((int[]) obj4)[0] == 2 && cVar.C() >= z95Var.c) {
                    runnableArr[0].run();
                    break;
                }
                break;
            default:
                ws7 ws7Var = (ws7) obj3;
                ss7[] ss7VarArr = (ss7[]) obj2;
                Runnable runnable = (Runnable) obj;
                if (((h85) obj4).d() != null) {
                    ws7Var.n(ss7VarArr[0], ws7.k4);
                    runnable.run();
                    break;
                }
                break;
        }
    }
}
