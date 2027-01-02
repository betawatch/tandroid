// default package

import android.content.Context;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class cc9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Runnable b;
    public final /* synthetic */ d41 c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ ave e;

    public /* synthetic */ cc9(Runnable runnable, d41 d41Var, Context context, ave aveVar, byte b) {
        this.a = b;
        this.b = runnable;
        this.c = d41Var;
        this.d = context;
        this.e = aveVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ave aveVar = this.e;
        Context context = this.d;
        d41 d41Var = this.c;
        Runnable runnable = this.b;
        switch (b) {
            case 0:
                runnable.run();
                d41Var.c(pm.S2(md6.M0(2131754480, null), -1, 2, new wg1(context, (byte) 10), aveVar)).j();
                break;
            case 1:
                runnable.run();
                d41Var.c(pm.S2(md6.M0(2131754480, null), -1, 2, new wg1(context, (byte) 12), aveVar)).j();
                break;
            default:
                runnable.run();
                d41Var.c(pm.S2(md6.M0(2131754480, null), -1, 2, new wg1(context, (byte) 13), aveVar)).j();
                break;
        }
    }
}
