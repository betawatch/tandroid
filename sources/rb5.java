// default package

import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class rb5 implements tw7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ rb5(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object[] objArr) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                c cVar = (c) obj3;
                ob5 ob5Var = (ob5) obj2;
                Runnable[] runnableArr = (Runnable[]) obj;
                if (((int[]) obj4)[0] == 2 && cVar.C() >= ob5Var.c) {
                    runnableArr[0].run();
                    break;
                }
                break;
            default:
                xw7 xw7Var = (xw7) obj3;
                tw7[] tw7VarArr = (tw7[]) obj2;
                Runnable runnable = (Runnable) obj;
                if (((u95) obj4).d() != null) {
                    xw7Var.n(tw7VarArr[0], xw7.j4);
                    runnable.run();
                    break;
                }
                break;
        }
    }
}
