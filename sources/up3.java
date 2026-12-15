// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class up3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zp3 b;
    public final /* synthetic */ String c;

    public /* synthetic */ up3(zp3 zp3Var, String str, byte b) {
        this.a = b;
        this.b = zp3Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        zp3 zp3Var = this.b;
        switch (b) {
            case 0:
                zp3Var.D(str);
                break;
            default:
                zp3Var.L = str;
                uo3 uo3Var = new uo3(bec.A0(bec.F0(str, null, null, false)), 0L, null, false);
                uo3Var.e = str;
                uo3Var.f = R.drawable.outline_ai_translate2;
                zp3Var.c(uo3Var);
                break;
        }
    }
}
