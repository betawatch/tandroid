// default package

import android.content.Context;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class bj9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Runnable b;
    public final /* synthetic */ m41 c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ ewb e;

    public /* synthetic */ bj9(Runnable runnable, m41 m41Var, Context context, ewb ewbVar, byte b) {
        this.a = b;
        this.b = runnable;
        this.c = m41Var;
        this.d = context;
        this.e = ewbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ewb ewbVar = this.e;
        Context context = this.d;
        m41 m41Var = this.c;
        Runnable runnable = this.b;
        switch (b) {
            case 0:
                runnable.run();
                m41Var.c(am.Q2(jh6.M0(2131754480, null), -1, 2, new gh1(context, (byte) 10), ewbVar)).j();
                break;
            case 1:
                runnable.run();
                m41Var.c(am.Q2(jh6.M0(2131754480, null), -1, 2, new gh1(context, (byte) 12), ewbVar)).j();
                break;
            default:
                runnable.run();
                m41Var.c(am.Q2(jh6.M0(2131754480, null), -1, 2, new gh1(context, (byte) 13), ewbVar)).j();
                break;
        }
    }
}
