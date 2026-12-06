// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class gs3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ms3 b;

    public /* synthetic */ gs3(ms3 ms3Var, byte b) {
        this.a = b;
        this.b = ms3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ms3 ms3Var = this.b;
        switch (b) {
            case 0:
                ms3Var.b();
                break;
            case 1:
                ms3Var.e = false;
                js3 js3Var = ms3Var.s;
                if (js3Var != null) {
                    js3Var.a(true);
                    ms3Var.s = null;
                }
                ls3 ls3Var = ms3Var.n;
                if (ls3Var != null) {
                    ls3Var.a();
                }
                ms3Var.c = false;
                ms3Var.d();
                break;
            default:
                if (ms3Var.c && ms3Var.r != null) {
                    ms3Var.n.b(R.raw.error, 3500, fg6.N0("VideoConvertFail"));
                    ms3Var.c = false;
                    ms3Var.d();
                    break;
                }
                break;
        }
    }
}
