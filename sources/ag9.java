// default package

import android.content.Context;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ag9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Runnable b;
    public final /* synthetic */ p31 c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ atb e;

    public /* synthetic */ ag9(Runnable runnable, p31 p31Var, Context context, atb atbVar, byte b) {
        this.a = b;
        this.b = runnable;
        this.c = p31Var;
        this.d = context;
        this.e = atbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        atb atbVar = this.e;
        Context context = this.d;
        p31 p31Var = this.c;
        Runnable runnable = this.b;
        switch (b) {
            case 0:
                runnable.run();
                p31Var.c(gl.O2(ue6.M0(2131754480, null), -1, 2, new lg1(context, (byte) 10), atbVar)).j();
                break;
            case 1:
                runnable.run();
                p31Var.c(gl.O2(ue6.M0(2131754480, null), -1, 2, new lg1(context, (byte) 12), atbVar)).j();
                break;
            default:
                runnable.run();
                p31Var.c(gl.O2(ue6.M0(2131754480, null), -1, 2, new lg1(context, (byte) 13), atbVar)).j();
                break;
        }
    }
}
