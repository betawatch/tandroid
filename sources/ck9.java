// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ck9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ rxb d;
    public final /* synthetic */ ty9 e;

    public /* synthetic */ ck9(e eVar, Context context, rxb rxbVar, ty9 ty9Var, byte b) {
        this.a = b;
        this.b = eVar;
        this.c = context;
        this.d = rxbVar;
        this.e = ty9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ty9 ty9Var = this.e;
        rxb rxbVar = this.d;
        Context context = this.c;
        e eVar = this.b;
        switch (b) {
            case 0:
                m41.b0(eVar).c(bm.Q2(fi6.M0(2131754480, null), -1, 2, new jh1(context, (byte) 11), rxbVar)).j();
                bm.f3(ty9Var);
                break;
            case 1:
                m41.b0(eVar).c(bm.Q2(fi6.M0(2131754480, null), -1, 2, new jh1(context, (byte) 9), rxbVar)).j();
                bm.f3(ty9Var);
                break;
            default:
                m41.b0(eVar).c(bm.Q2(fi6.M0(2131754480, null), -1, 2, new jh1(context, (byte) 14), rxbVar)).j();
                bm.f3(ty9Var);
                break;
        }
    }
}
