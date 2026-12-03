// default package

import android.content.Context;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class qg9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Runnable b;
    public final /* synthetic */ b41 c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ stb e;

    public /* synthetic */ qg9(Runnable runnable, b41 b41Var, Context context, stb stbVar, byte b) {
        this.a = b;
        this.b = runnable;
        this.c = b41Var;
        this.d = context;
        this.e = stbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        stb stbVar = this.e;
        Context context = this.d;
        b41 b41Var = this.c;
        Runnable runnable = this.b;
        switch (b) {
            case 0:
                runnable.run();
                b41Var.c(ol.O2(pf6.M0(2131754480, null), -1, 2, new yg1(context, (byte) 10), stbVar)).j();
                break;
            case 1:
                runnable.run();
                b41Var.c(ol.O2(pf6.M0(2131754480, null), -1, 2, new yg1(context, (byte) 12), stbVar)).j();
                break;
            default:
                runnable.run();
                b41Var.c(ol.O2(pf6.M0(2131754480, null), -1, 2, new yg1(context, (byte) 13), stbVar)).j();
                break;
        }
    }
}
