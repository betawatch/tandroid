// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fk9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ yxb d;
    public final /* synthetic */ ty9 e;

    public /* synthetic */ fk9(e eVar, Context context, yxb yxbVar, ty9 ty9Var, byte b) {
        this.a = b;
        this.b = eVar;
        this.c = context;
        this.d = yxbVar;
        this.e = ty9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ty9 ty9Var = this.e;
        yxb yxbVar = this.d;
        Context context = this.c;
        e eVar = this.b;
        switch (b) {
            case 0:
                m41.b0(eVar).c(bm.Q2(hi6.M0(2131754480, null), -1, 2, new jh1(context, (byte) 11), yxbVar)).j();
                bm.f3(ty9Var);
                break;
            case 1:
                m41.b0(eVar).c(bm.Q2(hi6.M0(2131754480, null), -1, 2, new jh1(context, (byte) 9), yxbVar)).j();
                bm.f3(ty9Var);
                break;
            default:
                m41.b0(eVar).c(bm.Q2(hi6.M0(2131754480, null), -1, 2, new jh1(context, (byte) 14), yxbVar)).j();
                bm.f3(ty9Var);
                break;
        }
    }
}
