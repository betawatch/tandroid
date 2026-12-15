// default package

import java.util.Collections;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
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
                    bg4.g(e, true);
                    return;
                }
            default:
                mj0Var.q();
                break;
        }
    }
}
