// default package

import android.content.Context;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pb7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zb7 b;
    public final /* synthetic */ Context c;

    public /* synthetic */ pb7(zb7 zb7Var, Context context, byte b) {
        this.a = b;
        this.b = zb7Var;
        this.c = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Context context = this.c;
        zb7 zb7Var = this.b;
        switch (b) {
            case 0:
                zb7Var.d0.a(false);
                bm.f3(new pb7(zb7Var, context, (byte) 1));
                break;
            default:
                if (bm.F1(context)) {
                    new ut8(43, zb7Var.d0.G, context).show();
                    break;
                }
                break;
        }
    }
}
