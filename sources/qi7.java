// default package

import android.content.Context;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qi7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ aj7 b;
    public final /* synthetic */ Context c;

    public /* synthetic */ qi7(aj7 aj7Var, Context context, byte b) {
        this.a = b;
        this.b = aj7Var;
        this.c = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Context context = this.c;
        aj7 aj7Var = this.b;
        switch (b) {
            case 0:
                aj7Var.g0.a(false);
                cn.g3(new qi7(aj7Var, context, (byte) 1));
                break;
            default:
                if (cn.G1(context)) {
                    new z19(43, aj7Var.g0.J, context).show();
                    break;
                }
                break;
        }
    }
}
