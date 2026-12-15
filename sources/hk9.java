// default package

import android.content.Context;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hk9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Runnable b;
    public final /* synthetic */ m41 c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ ayb e;

    public /* synthetic */ hk9(Runnable runnable, m41 m41Var, Context context, ayb aybVar, byte b) {
        this.a = b;
        this.b = runnable;
        this.c = m41Var;
        this.d = context;
        this.e = aybVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ayb aybVar = this.e;
        Context context = this.d;
        m41 m41Var = this.c;
        Runnable runnable = this.b;
        switch (b) {
            case 0:
                runnable.run();
                m41Var.c(bm.Q2(ii6.M0(2131754480, null), -1, 2, new jh1(context, (byte) 10), aybVar)).j();
                break;
            case 1:
                runnable.run();
                m41Var.c(bm.Q2(ii6.M0(2131754480, null), -1, 2, new jh1(context, (byte) 12), aybVar)).j();
                break;
            default:
                runnable.run();
                m41Var.c(bm.Q2(ii6.M0(2131754480, null), -1, 2, new jh1(context, (byte) 13), aybVar)).j();
                break;
        }
    }
}
