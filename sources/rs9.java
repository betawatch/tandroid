// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rs9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ krd d;
    public final /* synthetic */ wy9 e;

    public /* synthetic */ rs9(e eVar, Context context, krd krdVar, wy9 wy9Var, byte b) {
        this.a = b;
        this.b = eVar;
        this.c = context;
        this.d = krdVar;
        this.e = wy9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wy9 wy9Var = this.e;
        krd krdVar = this.d;
        Context context = this.c;
        e eVar = this.b;
        switch (b) {
            case 0:
                x51.b0(eVar).c(an.S2(qo6.M0(2131754480, null), -1, 2, new cj1(context, (byte) 11), krdVar)).j();
                an.h3(wy9Var);
                break;
            case 1:
                x51.b0(eVar).c(an.S2(qo6.M0(2131754480, null), -1, 2, new cj1(context, (byte) 9), krdVar)).j();
                an.h3(wy9Var);
                break;
            default:
                x51.b0(eVar).c(an.S2(qo6.M0(2131754480, null), -1, 2, new cj1(context, (byte) 14), krdVar)).j();
                an.h3(wy9Var);
                break;
        }
    }
}
