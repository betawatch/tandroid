// default package

import android.content.Context;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bb7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lb7 b;
    public final /* synthetic */ Context c;

    public /* synthetic */ bb7(lb7 lb7Var, Context context, byte b) {
        this.a = b;
        this.b = lb7Var;
        this.c = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Context context = this.c;
        lb7 lb7Var = this.b;
        switch (b) {
            case 0:
                lb7Var.d0.a(false);
                bm.f3(new bb7(lb7Var, context, (byte) 1));
                break;
            default:
                if (bm.F1(context)) {
                    new ys8(43, lb7Var.d0.G, context).show();
                    break;
                }
                break;
        }
    }
}
