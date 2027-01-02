// default package

import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class g85 implements fq7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ g85(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object[] objArr) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                c cVar = (c) obj3;
                d85 d85Var = (d85) obj2;
                Runnable[] runnableArr = (Runnable[]) obj;
                if (((int[]) obj4)[0] == 2 && cVar.C() >= d85Var.c) {
                    runnableArr[0].run();
                    break;
                }
                break;
            default:
                jq7 jq7Var = (jq7) obj3;
                fq7[] fq7VarArr = (fq7[]) obj2;
                Runnable runnable = (Runnable) obj;
                if (((l65) obj4).d() != null) {
                    jq7Var.n(fq7VarArr[0], jq7.k4);
                    runnable.run();
                    break;
                }
                break;
        }
    }
}
