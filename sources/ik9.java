// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ik9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ cyb d;
    public final /* synthetic */ wy9 e;

    public /* synthetic */ ik9(e eVar, Context context, cyb cybVar, wy9 wy9Var, byte b) {
        this.a = b;
        this.b = eVar;
        this.c = context;
        this.d = cybVar;
        this.e = wy9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wy9 wy9Var = this.e;
        cyb cybVar = this.d;
        Context context = this.c;
        e eVar = this.b;
        switch (b) {
            case 0:
                m41.b0(eVar).c(bm.Q2(ki6.M0(2131754480, null), -1, 2, new jh1(context, (byte) 11), cybVar)).j();
                bm.f3(wy9Var);
                break;
            case 1:
                m41.b0(eVar).c(bm.Q2(ki6.M0(2131754480, null), -1, 2, new jh1(context, (byte) 9), cybVar)).j();
                bm.f3(wy9Var);
                break;
            default:
                m41.b0(eVar).c(bm.Q2(ki6.M0(2131754480, null), -1, 2, new jh1(context, (byte) 14), cybVar)).j();
                bm.f3(wy9Var);
                break;
        }
    }
}
