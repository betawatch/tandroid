// default package

import android.content.Context;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mb7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wb7 b;
    public final /* synthetic */ Context c;

    public /* synthetic */ mb7(wb7 wb7Var, Context context, byte b) {
        this.a = b;
        this.b = wb7Var;
        this.c = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Context context = this.c;
        wb7 wb7Var = this.b;
        switch (b) {
            case 0:
                wb7Var.d0.a(false);
                bm.f3(new mb7(wb7Var, context, (byte) 1));
                break;
            default:
                if (bm.F1(context)) {
                    new rt8(43, wb7Var.d0.G, context).show();
                    break;
                }
                break;
        }
    }
}
