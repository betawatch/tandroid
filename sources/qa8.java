// default package

import org.telegram.ui.m;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qa8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m b;

    public /* synthetic */ qa8(m mVar, byte b) {
        this.a = b;
        this.b = mVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        m mVar = this.b;
        switch (b) {
            case 0:
                mVar.f[0].requestFocus();
                nm.J3(mVar.f[0]);
                break;
            case 1:
                if (mVar.h0 != null) {
                    mVar.I0();
                    mVar.h0 = null;
                    break;
                }
                break;
            case 2:
                mVar.q0();
                break;
            default:
                mVar.getMessagesController().h4 = null;
                if (mVar.j1 == 3 && !mVar.isFinishing()) {
                    mVar.j1 = 4;
                    mb8 mb8Var = mVar.d1;
                    if (mb8Var != null) {
                        mb8Var.d(4);
                    }
                    mVar.finishFragment();
                    break;
                } else if (mVar.j1 == 1 && !mVar.isFinishing()) {
                    mVar.finishFragment();
                    break;
                }
                break;
        }
    }
}
