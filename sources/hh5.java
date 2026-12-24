// default package

import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hh5 implements f38 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ hh5(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object[] objArr) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                c cVar = (c) obj3;
                eh5 eh5Var = (eh5) obj2;
                Runnable[] runnableArr = (Runnable[]) obj;
                if (((int[]) obj4)[0] == 2 && cVar.C() >= eh5Var.c) {
                    runnableArr[0].run();
                    break;
                }
                break;
            default:
                j38 j38Var = (j38) obj3;
                f38[] f38VarArr = (f38[]) obj2;
                Runnable runnable = (Runnable) obj;
                if (((lf5) obj4).d() != null) {
                    j38Var.n(f38VarArr[0], j38.k4);
                    runnable.run();
                    break;
                }
                break;
        }
    }
}
