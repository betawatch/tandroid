// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gk9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ ayb d;
    public final /* synthetic */ uy9 e;

    public /* synthetic */ gk9(e eVar, Context context, ayb aybVar, uy9 uy9Var, byte b) {
        this.a = b;
        this.b = eVar;
        this.c = context;
        this.d = aybVar;
        this.e = uy9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        uy9 uy9Var = this.e;
        ayb aybVar = this.d;
        Context context = this.c;
        e eVar = this.b;
        switch (b) {
            case 0:
                m41.b0(eVar).c(bm.Q2(ii6.M0(2131754480, null), -1, 2, new jh1(context, (byte) 11), aybVar)).j();
                bm.f3(uy9Var);
                break;
            case 1:
                m41.b0(eVar).c(bm.Q2(ii6.M0(2131754480, null), -1, 2, new jh1(context, (byte) 9), aybVar)).j();
                bm.f3(uy9Var);
                break;
            default:
                m41.b0(eVar).c(bm.Q2(ii6.M0(2131754480, null), -1, 2, new jh1(context, (byte) 14), aybVar)).j();
                bm.f3(uy9Var);
                break;
        }
    }
}
