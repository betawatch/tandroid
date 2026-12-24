// default package

import android.content.Context;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class em9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Runnable b;
    public final /* synthetic */ j41 c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ k0c e;

    public /* synthetic */ em9(Runnable runnable, j41 j41Var, Context context, k0c k0cVar, byte b) {
        this.a = b;
        this.b = runnable;
        this.c = j41Var;
        this.d = context;
        this.e = k0cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        k0c k0cVar = this.e;
        Context context = this.d;
        j41 j41Var = this.c;
        Runnable runnable = this.b;
        switch (b) {
            case 0:
                runnable.run();
                j41Var.c(bm.R2(wi6.M0(2131754480, null), -1, 2, new gh1(context, (byte) 10), k0cVar)).j();
                break;
            case 1:
                runnable.run();
                j41Var.c(bm.R2(wi6.M0(2131754480, null), -1, 2, new gh1(context, (byte) 12), k0cVar)).j();
                break;
            default:
                runnable.run();
                j41Var.c(bm.R2(wi6.M0(2131754480, null), -1, 2, new gh1(context, (byte) 13), k0cVar)).j();
                break;
        }
    }
}
