// default package

import android.content.Context;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nb7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xb7 b;
    public final /* synthetic */ Context c;

    public /* synthetic */ nb7(xb7 xb7Var, Context context, byte b) {
        this.a = b;
        this.b = xb7Var;
        this.c = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Context context = this.c;
        xb7 xb7Var = this.b;
        switch (b) {
            case 0:
                xb7Var.d0.a(false);
                bm.f3(new nb7(xb7Var, context, (byte) 1));
                break;
            default:
                if (bm.F1(context)) {
                    new st8(43, xb7Var.d0.G, context).show();
                    break;
                }
                break;
        }
    }
}
