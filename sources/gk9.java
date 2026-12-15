// default package

import android.content.Context;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gk9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Runnable b;
    public final /* synthetic */ m41 c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ yxb e;

    public /* synthetic */ gk9(Runnable runnable, m41 m41Var, Context context, yxb yxbVar, byte b) {
        this.a = b;
        this.b = runnable;
        this.c = m41Var;
        this.d = context;
        this.e = yxbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yxb yxbVar = this.e;
        Context context = this.d;
        m41 m41Var = this.c;
        Runnable runnable = this.b;
        switch (b) {
            case 0:
                runnable.run();
                m41Var.c(bm.Q2(hi6.M0(2131754480, null), -1, 2, new jh1(context, (byte) 10), yxbVar)).j();
                break;
            case 1:
                runnable.run();
                m41Var.c(bm.Q2(hi6.M0(2131754480, null), -1, 2, new jh1(context, (byte) 12), yxbVar)).j();
                break;
            default:
                runnable.run();
                m41Var.c(bm.Q2(hi6.M0(2131754480, null), -1, 2, new jh1(context, (byte) 13), yxbVar)).j();
                break;
        }
    }
}
