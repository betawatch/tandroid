// default package

import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hb5 implements nv7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ hb5(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    @Override // nv7
    public final void didReceivedNotification(int i, int i2, Object[] objArr) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                c cVar = (c) obj3;
                db5 db5Var = (db5) obj2;
                Runnable[] runnableArr = (Runnable[]) obj;
                if (((int[]) obj4)[0] == 2 && cVar.A() >= db5Var.c) {
                    runnableArr[0].run();
                    break;
                }
                break;
            default:
                rv7 rv7Var = (rv7) obj3;
                nv7[] nv7VarArr = (nv7[]) obj2;
                Runnable runnable = (Runnable) obj;
                if (((l95) obj4).b() != null) {
                    rv7Var.n(nv7VarArr[0], rv7.g4);
                    runnable.run();
                    break;
                }
                break;
        }
    }
}
