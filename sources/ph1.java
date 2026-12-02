// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
