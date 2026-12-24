// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dm9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ k0c d;
    public final /* synthetic */ ay9 e;

    public /* synthetic */ dm9(e eVar, Context context, k0c k0cVar, ay9 ay9Var, byte b) {
        this.a = b;
        this.b = eVar;
        this.c = context;
        this.d = k0cVar;
        this.e = ay9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ay9 ay9Var = this.e;
        k0c k0cVar = this.d;
        Context context = this.c;
        e eVar = this.b;
        switch (b) {
            case 0:
                j41.b0(eVar).c(bm.R2(wi6.M0(2131754480, null), -1, 2, new gh1(context, (byte) 11), k0cVar)).j();
                bm.g3(ay9Var);
                break;
            case 1:
                j41.b0(eVar).c(bm.R2(wi6.M0(2131754480, null), -1, 2, new gh1(context, (byte) 9), k0cVar)).j();
                bm.g3(ay9Var);
                break;
            default:
                j41.b0(eVar).c(bm.R2(wi6.M0(2131754480, null), -1, 2, new gh1(context, (byte) 14), k0cVar)).j();
                bm.g3(ay9Var);
                break;
        }
    }
}
