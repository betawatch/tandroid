// default package

import android.content.Context;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ss9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Runnable b;
    public final /* synthetic */ x51 c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ krd e;

    public /* synthetic */ ss9(Runnable runnable, x51 x51Var, Context context, krd krdVar, byte b) {
        this.a = b;
        this.b = runnable;
        this.c = x51Var;
        this.d = context;
        this.e = krdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        krd krdVar = this.e;
        Context context = this.d;
        x51 x51Var = this.c;
        Runnable runnable = this.b;
        switch (b) {
            case 0:
                runnable.run();
                x51Var.c(an.S2(qo6.M0(2131754480, null), -1, 2, new cj1(context, (byte) 10), krdVar)).j();
                break;
            case 1:
                runnable.run();
                x51Var.c(an.S2(qo6.M0(2131754480, null), -1, 2, new cj1(context, (byte) 12), krdVar)).j();
                break;
            default:
                runnable.run();
                x51Var.c(an.S2(qo6.M0(2131754480, null), -1, 2, new cj1(context, (byte) 13), krdVar)).j();
                break;
        }
    }
}
