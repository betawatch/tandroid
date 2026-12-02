// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ph1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ki1 b;

    public /* synthetic */ ph1(ki1 ki1Var, byte b) {
        this.a = b;
        this.b = ki1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ki1 ki1Var = this.b;
        switch (b) {
            case 0:
                ki1Var.getClass();
                et2.u(null, 2131752217, p31.b0(ki1Var), R.raw.done, 36);
                break;
            default:
                ki1Var.Y0();
                break;
        }
    }
}
