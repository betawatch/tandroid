// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fr9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ f6c d;
    public final /* synthetic */ ay9 e;

    public /* synthetic */ fr9(e eVar, Context context, f6c f6cVar, ay9 ay9Var, byte b) {
        this.a = b;
        this.b = eVar;
        this.c = context;
        this.d = f6cVar;
        this.e = ay9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ay9 ay9Var = this.e;
        f6c f6cVar = this.d;
        Context context = this.c;
        e eVar = this.b;
        switch (b) {
            case 0:
                d51.b0(eVar).c(cm.Q2(on6.M0(2131754480, null), -1, 2, new di1(context, (byte) 11), f6cVar)).j();
                cm.f3(ay9Var);
                break;
            case 1:
                d51.b0(eVar).c(cm.Q2(on6.M0(2131754480, null), -1, 2, new di1(context, (byte) 9), f6cVar)).j();
                cm.f3(ay9Var);
                break;
            default:
                d51.b0(eVar).c(cm.Q2(on6.M0(2131754480, null), -1, 2, new di1(context, (byte) 14), f6cVar)).j();
                cm.f3(ay9Var);
                break;
        }
    }
}
