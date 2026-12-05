// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uh9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ hvb d;
    public final /* synthetic */ hi9 e;

    public /* synthetic */ uh9(e eVar, Context context, hvb hvbVar, hi9 hi9Var, byte b) {
        this.a = b;
        this.b = eVar;
        this.c = context;
        this.d = hvbVar;
        this.e = hi9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hi9 hi9Var = this.e;
        hvb hvbVar = this.d;
        Context context = this.c;
        e eVar = this.b;
        switch (b) {
            case 0:
                c41.b0(eVar).c(pl.P2(ag6.M0(2131754480, null), -1, 2, new yg1(context, (byte) 11), hvbVar)).j();
                pl.e3(hi9Var);
                break;
            case 1:
                c41.b0(eVar).c(pl.P2(ag6.M0(2131754480, null), -1, 2, new yg1(context, (byte) 9), hvbVar)).j();
                pl.e3(hi9Var);
                break;
            default:
                c41.b0(eVar).c(pl.P2(ag6.M0(2131754480, null), -1, 2, new yg1(context, (byte) 14), hvbVar)).j();
                pl.e3(hi9Var);
                break;
        }
    }
}
