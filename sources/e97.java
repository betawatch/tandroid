// default package

import android.content.Context;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e97 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o97 b;
    public final /* synthetic */ Context c;

    public /* synthetic */ e97(o97 o97Var, Context context, byte b) {
        this.a = b;
        this.b = o97Var;
        this.c = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Context context = this.c;
        o97 o97Var = this.b;
        switch (b) {
            case 0:
                o97Var.d0.a(false);
                ol.d3(new e97(o97Var, context, (byte) 1));
                break;
            default:
                if (ol.D1(context)) {
                    new cq8(43, o97Var.d0.G, context).show();
                    break;
                }
                break;
        }
    }
}
