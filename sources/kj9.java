// default package

import android.content.Context;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kj9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Runnable b;
    public final /* synthetic */ m41 c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ iwb e;

    public /* synthetic */ kj9(Runnable runnable, m41 m41Var, Context context, iwb iwbVar, byte b) {
        this.a = b;
        this.b = runnable;
        this.c = m41Var;
        this.d = context;
        this.e = iwbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        iwb iwbVar = this.e;
        Context context = this.d;
        m41 m41Var = this.c;
        Runnable runnable = this.b;
        switch (b) {
            case 0:
                runnable.run();
                m41Var.c(bm.Q2(kh6.M0(2131754480, null), -1, 2, new ih1(context, (byte) 10), iwbVar)).j();
                break;
            case 1:
                runnable.run();
                m41Var.c(bm.Q2(kh6.M0(2131754480, null), -1, 2, new ih1(context, (byte) 12), iwbVar)).j();
                break;
            default:
                runnable.run();
                m41Var.c(bm.Q2(kh6.M0(2131754480, null), -1, 2, new ih1(context, (byte) 13), iwbVar)).j();
                break;
        }
    }
}
