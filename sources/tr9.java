// default package

import android.content.Context;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tr9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Runnable b;
    public final /* synthetic */ w51 c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ bqd e;

    public /* synthetic */ tr9(Runnable runnable, w51 w51Var, Context context, bqd bqdVar, byte b) {
        this.a = b;
        this.b = runnable;
        this.c = w51Var;
        this.d = context;
        this.e = bqdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bqd bqdVar = this.e;
        Context context = this.d;
        w51 w51Var = this.c;
        Runnable runnable = this.b;
        switch (b) {
            case 0:
                runnable.run();
                w51Var.c(an.S2(oo6.M0(2131754480, null), -1, 2, new bj1(context, (byte) 10), bqdVar)).j();
                break;
            case 1:
                runnable.run();
                w51Var.c(an.S2(oo6.M0(2131754480, null), -1, 2, new bj1(context, (byte) 12), bqdVar)).j();
                break;
            default:
                runnable.run();
                w51Var.c(an.S2(oo6.M0(2131754480, null), -1, 2, new bj1(context, (byte) 13), bqdVar)).j();
                break;
        }
    }
}
