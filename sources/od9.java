// default package

import android.content.Context;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class od9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xn1 b;
    public final /* synthetic */ e31 c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ f63 e;

    public /* synthetic */ od9(xn1 xn1Var, e31 e31Var, Context context, f63 f63Var, byte b) {
        this.a = b;
        this.b = xn1Var;
        this.c = e31Var;
        this.d = context;
        this.e = f63Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        f63 f63Var = this.e;
        Context context = this.d;
        e31 e31Var = this.c;
        xn1 xn1Var = this.b;
        switch (b) {
            case 0:
                xn1Var.run();
                e31Var.c(gl.O2(sc6.M0(2131754480, null), -1, 2, new zf1(context, (byte) 10), f63Var)).j();
                break;
            case 1:
                xn1Var.run();
                e31Var.c(gl.O2(sc6.M0(2131754480, null), -1, 2, new zf1(context, (byte) 12), f63Var)).j();
                break;
            default:
                xn1Var.run();
                e31Var.c(gl.O2(sc6.M0(2131754480, null), -1, 2, new zf1(context, (byte) 13), f63Var)).j();
                break;
        }
    }
}
