// default package

import android.content.Context;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pg9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Runnable b;
    public final /* synthetic */ b41 c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ rtb e;

    public /* synthetic */ pg9(Runnable runnable, b41 b41Var, Context context, rtb rtbVar, byte b) {
        this.a = b;
        this.b = runnable;
        this.c = b41Var;
        this.d = context;
        this.e = rtbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rtb rtbVar = this.e;
        Context context = this.d;
        b41 b41Var = this.c;
        Runnable runnable = this.b;
        switch (b) {
            case 0:
                runnable.run();
                b41Var.c(ol.O2(of6.M0(2131754480, null), -1, 2, new yg1(context, (byte) 10), rtbVar)).j();
                break;
            case 1:
                runnable.run();
                b41Var.c(ol.O2(of6.M0(2131754480, null), -1, 2, new yg1(context, (byte) 12), rtbVar)).j();
                break;
            default:
                runnable.run();
                b41Var.c(ol.O2(of6.M0(2131754480, null), -1, 2, new yg1(context, (byte) 13), rtbVar)).j();
                break;
        }
    }
}
