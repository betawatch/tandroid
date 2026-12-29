// default package

import android.content.Context;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class gl9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Runnable b;
    public final /* synthetic */ v41 c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ ule e;

    public /* synthetic */ gl9(Runnable runnable, v41 v41Var, Context context, ule uleVar, byte b) {
        this.a = b;
        this.b = runnable;
        this.c = v41Var;
        this.d = context;
        this.e = uleVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ule uleVar = this.e;
        Context context = this.d;
        v41 v41Var = this.c;
        Runnable runnable = this.b;
        switch (b) {
            case 0:
                runnable.run();
                v41Var.c(nm.S2(fj6.M0(2131754480, null), -1, 2, new rh1(context, (byte) 10), uleVar)).j();
                break;
            case 1:
                runnable.run();
                v41Var.c(nm.S2(fj6.M0(2131754480, null), -1, 2, new rh1(context, (byte) 12), uleVar)).j();
                break;
            default:
                runnable.run();
                v41Var.c(nm.S2(fj6.M0(2131754480, null), -1, 2, new rh1(context, (byte) 13), uleVar)).j();
                break;
        }
    }
}
