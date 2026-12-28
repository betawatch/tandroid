// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nj9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ wie d;
    public final /* synthetic */ or9 e;

    public /* synthetic */ nj9(e eVar, Context context, wie wieVar, or9 or9Var, byte b) {
        this.a = b;
        this.b = eVar;
        this.c = context;
        this.d = wieVar;
        this.e = or9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        or9 or9Var = this.e;
        wie wieVar = this.d;
        Context context = this.c;
        e eVar = this.b;
        switch (b) {
            case 0:
                u41.b0(eVar).c(nm.S2(ki6.M0(2131754480, null), -1, 2, new qh1(context, (byte) 11), wieVar)).j();
                nm.h3(or9Var);
                break;
            case 1:
                u41.b0(eVar).c(nm.S2(ki6.M0(2131754480, null), -1, 2, new qh1(context, (byte) 9), wieVar)).j();
                nm.h3(or9Var);
                break;
            default:
                u41.b0(eVar).c(nm.S2(ki6.M0(2131754480, null), -1, 2, new qh1(context, (byte) 14), wieVar)).j();
                nm.h3(or9Var);
                break;
        }
    }
}
