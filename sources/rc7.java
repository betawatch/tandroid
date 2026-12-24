// default package

import android.content.Context;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rc7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bd7 b;
    public final /* synthetic */ Context c;

    public /* synthetic */ rc7(bd7 bd7Var, Context context, byte b) {
        this.a = b;
        this.b = bd7Var;
        this.c = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Context context = this.c;
        bd7 bd7Var = this.b;
        switch (b) {
            case 0:
                bd7Var.d0.a(false);
                bm.g3(new rc7(bd7Var, context, (byte) 1));
                break;
            default:
                if (bm.G1(context)) {
                    new lv8(43, bd7Var.d0.G, context).show();
                    break;
                }
                break;
        }
    }
}
