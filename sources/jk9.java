// default package

import android.content.Context;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jk9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Runnable b;
    public final /* synthetic */ m41 c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ cyb e;

    public /* synthetic */ jk9(Runnable runnable, m41 m41Var, Context context, cyb cybVar, byte b) {
        this.a = b;
        this.b = runnable;
        this.c = m41Var;
        this.d = context;
        this.e = cybVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cyb cybVar = this.e;
        Context context = this.d;
        m41 m41Var = this.c;
        Runnable runnable = this.b;
        switch (b) {
            case 0:
                runnable.run();
                m41Var.c(bm.Q2(ki6.M0(2131754480, null), -1, 2, new jh1(context, (byte) 10), cybVar)).j();
                break;
            case 1:
                runnable.run();
                m41Var.c(bm.Q2(ki6.M0(2131754480, null), -1, 2, new jh1(context, (byte) 12), cybVar)).j();
                break;
            default:
                runnable.run();
                m41Var.c(bm.Q2(ki6.M0(2131754480, null), -1, 2, new jh1(context, (byte) 13), cybVar)).j();
                break;
        }
    }
}
