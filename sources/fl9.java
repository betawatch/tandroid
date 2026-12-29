// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class fl9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ ule d;
    public final /* synthetic */ po9 e;

    public /* synthetic */ fl9(e eVar, Context context, ule uleVar, po9 po9Var, byte b) {
        this.a = b;
        this.b = eVar;
        this.c = context;
        this.d = uleVar;
        this.e = po9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        po9 po9Var = this.e;
        ule uleVar = this.d;
        Context context = this.c;
        e eVar = this.b;
        switch (b) {
            case 0:
                v41.b0(eVar).c(nm.S2(fj6.M0(2131754480, null), -1, 2, new rh1(context, (byte) 11), uleVar)).j();
                nm.h3(po9Var);
                break;
            case 1:
                v41.b0(eVar).c(nm.S2(fj6.M0(2131754480, null), -1, 2, new rh1(context, (byte) 9), uleVar)).j();
                nm.h3(po9Var);
                break;
            default:
                v41.b0(eVar).c(nm.S2(fj6.M0(2131754480, null), -1, 2, new rh1(context, (byte) 14), uleVar)).j();
                nm.h3(po9Var);
                break;
        }
    }
}
