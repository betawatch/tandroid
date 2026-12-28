// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ni1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jj1 b;

    public /* synthetic */ ni1(jj1 jj1Var, byte b) {
        this.a = b;
        this.b = jj1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jj1 jj1Var = this.b;
        switch (b) {
            case 0:
                jj1Var.getClass();
                du2.v(null, 2131752184, u41.b0(jj1Var), R.raw.done, 36);
                break;
            default:
                jj1Var.g1();
                break;
        }
    }
}
