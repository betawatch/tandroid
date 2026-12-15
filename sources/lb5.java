// default package

import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class lb5 implements qv7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ lb5(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    @Override // qv7
    public final void didReceivedNotification(int i, int i2, Object[] objArr) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                c cVar = (c) obj3;
                hb5 hb5Var = (hb5) obj2;
                Runnable[] runnableArr = (Runnable[]) obj;
                if (((int[]) obj4)[0] == 2 && cVar.A() >= hb5Var.c) {
                    runnableArr[0].run();
                    break;
                }
                break;
            default:
                uv7 uv7Var = (uv7) obj3;
                qv7[] qv7VarArr = (qv7[]) obj2;
                Runnable runnable = (Runnable) obj;
                if (((o95) obj4).b() != null) {
                    uv7Var.n(qv7VarArr[0], uv7.g4);
                    runnable.run();
                    break;
                }
                break;
        }
    }
}
