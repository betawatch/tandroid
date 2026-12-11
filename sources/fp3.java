// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class fp3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kp3 b;
    public final /* synthetic */ String c;

    public /* synthetic */ fp3(kp3 kp3Var, String str, byte b) {
        this.a = b;
        this.b = kp3Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        kp3 kp3Var = this.b;
        switch (b) {
            case 0:
                kp3Var.D(str);
                break;
            default:
                kp3Var.L = str;
                ho3 ho3Var = new ho3(xbc.A0(xbc.F0(str, null, null, false)), 0L, null, false);
                ho3Var.e = str;
                ho3Var.f = R.drawable.outline_ai_translate2;
                kp3Var.c(ho3Var);
                break;
        }
    }
}
