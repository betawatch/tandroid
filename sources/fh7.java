// default package

import android.content.Context;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fh7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ph7 b;
    public final /* synthetic */ Context c;

    public /* synthetic */ fh7(ph7 ph7Var, Context context, byte b) {
        this.a = b;
        this.b = ph7Var;
        this.c = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Context context = this.c;
        ph7 ph7Var = this.b;
        switch (b) {
            case 0:
                ph7Var.g0.a(false);
                cm.f3(new fh7(ph7Var, context, (byte) 1));
                break;
            default:
                if (cm.F1(context)) {
                    new m09(43, ph7Var.g0.J, context).show();
                    break;
                }
                break;
        }
    }
}
