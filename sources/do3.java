// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class do3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ io3 b;
    public final /* synthetic */ String c;

    public /* synthetic */ do3(io3 io3Var, String str, byte b) {
        this.a = b;
        this.b = io3Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        io3 io3Var = this.b;
        switch (b) {
            case 0:
                io3Var.D(str);
                break;
            default:
                io3Var.L = str;
                jn3 jn3Var = new jn3(s6c.F0(s6c.K0(str, null, null)), 0L, null, false);
                jn3Var.e = str;
                jn3Var.f = R.drawable.outline_ai_translate2;
                io3Var.c(jn3Var);
                break;
        }
    }
}
