// default package

import android.content.Context;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hb7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qb7 b;
    public final /* synthetic */ Context c;

    public /* synthetic */ hb7(qb7 qb7Var, Context context, byte b) {
        this.a = b;
        this.b = qb7Var;
        this.c = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Context context = this.c;
        qb7 qb7Var = this.b;
        switch (b) {
            case 0:
                qb7Var.g0.a(false);
                nm.h3(new hb7(qb7Var, context, (byte) 1));
                break;
            default:
                if (nm.G1(context)) {
                    new lt8(43, qb7Var.g0.J, context).show();
                    break;
                }
                break;
        }
    }
}
