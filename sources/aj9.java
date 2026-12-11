// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class aj9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ ewb d;
    public final /* synthetic */ nx9 e;

    public /* synthetic */ aj9(e eVar, Context context, ewb ewbVar, nx9 nx9Var, byte b) {
        this.a = b;
        this.b = eVar;
        this.c = context;
        this.d = ewbVar;
        this.e = nx9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nx9 nx9Var = this.e;
        ewb ewbVar = this.d;
        Context context = this.c;
        e eVar = this.b;
        switch (b) {
            case 0:
                m41.b0(eVar).c(am.Q2(jh6.M0(2131754480, null), -1, 2, new gh1(context, (byte) 11), ewbVar)).j();
                am.f3(nx9Var);
                break;
            case 1:
                m41.b0(eVar).c(am.Q2(jh6.M0(2131754480, null), -1, 2, new gh1(context, (byte) 9), ewbVar)).j();
                am.f3(nx9Var);
                break;
            default:
                m41.b0(eVar).c(am.Q2(jh6.M0(2131754480, null), -1, 2, new gh1(context, (byte) 14), ewbVar)).j();
                am.f3(nx9Var);
                break;
        }
    }
}
