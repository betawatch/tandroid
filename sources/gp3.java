// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gp3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lp3 b;
    public final /* synthetic */ String c;

    public /* synthetic */ gp3(lp3 lp3Var, String str, byte b) {
        this.a = b;
        this.b = lp3Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        lp3 lp3Var = this.b;
        switch (b) {
            case 0:
                lp3Var.D(str);
                break;
            default:
                lp3Var.L = str;
                io3 io3Var = new io3(dcc.A0(dcc.F0(str, null, null, false)), 0L, null, false);
                io3Var.e = str;
                io3Var.f = R.drawable.outline_ai_translate2;
                lp3Var.c(io3Var);
                break;
        }
    }
}
