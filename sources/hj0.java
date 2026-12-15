// default package

import java.util.Collections;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class hj0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mj0 b;

    public /* synthetic */ hj0(mj0 mj0Var, byte b) {
        this.a = b;
        this.b = mj0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mj0 mj0Var = this.b;
        switch (b) {
            case 0:
                mj0Var.getClass();
                try {
                    mj0Var.o(Collections.singletonList(mj0.k), new ij0(mj0Var, (byte) 0));
                    break;
                } catch (Exception e) {
                    cg4.g(e, true);
                    return;
                }
            default:
                mj0Var.q();
                break;
        }
    }
}
