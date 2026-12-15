// default package

import android.content.Context;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ib7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sb7 b;
    public final /* synthetic */ Context c;

    public /* synthetic */ ib7(sb7 sb7Var, Context context, byte b) {
        this.a = b;
        this.b = sb7Var;
        this.c = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Context context = this.c;
        sb7 sb7Var = this.b;
        switch (b) {
            case 0:
                sb7Var.d0.a(false);
                bm.f3(new ib7(sb7Var, context, (byte) 1));
                break;
            default:
                if (bm.F1(context)) {
                    new ot8(43, sb7Var.d0.G, context).show();
                    break;
                }
                break;
        }
    }
}
