// default package

import android.content.Context;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dk9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Runnable b;
    public final /* synthetic */ m41 c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ rxb e;

    public /* synthetic */ dk9(Runnable runnable, m41 m41Var, Context context, rxb rxbVar, byte b) {
        this.a = b;
        this.b = runnable;
        this.c = m41Var;
        this.d = context;
        this.e = rxbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rxb rxbVar = this.e;
        Context context = this.d;
        m41 m41Var = this.c;
        Runnable runnable = this.b;
        switch (b) {
            case 0:
                runnable.run();
                m41Var.c(bm.Q2(fi6.M0(2131754480, null), -1, 2, new jh1(context, (byte) 10), rxbVar)).j();
                break;
            case 1:
                runnable.run();
                m41Var.c(bm.Q2(fi6.M0(2131754480, null), -1, 2, new jh1(context, (byte) 12), rxbVar)).j();
                break;
            default:
                runnable.run();
                m41Var.c(bm.Q2(fi6.M0(2131754480, null), -1, 2, new jh1(context, (byte) 13), rxbVar)).j();
                break;
        }
    }
}
