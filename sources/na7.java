// default package

import android.content.Context;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class na7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ya7 b;
    public final /* synthetic */ Context c;

    public /* synthetic */ na7(ya7 ya7Var, Context context, byte b) {
        this.a = b;
        this.b = ya7Var;
        this.c = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Context context = this.c;
        ya7 ya7Var = this.b;
        switch (b) {
            case 0:
                ya7Var.d0.a(false);
                am.f3(new na7(ya7Var, context, (byte) 1));
                break;
            default:
                if (am.F1(context)) {
                    new os8(43, ya7Var.d0.G, context).show();
                    break;
                }
                break;
        }
    }
}
