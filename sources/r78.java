// default package

import org.telegram.ui.m;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class r78 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m b;

    public /* synthetic */ r78(m mVar, byte b) {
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
                pm.J3(mVar.f[0]);
                break;
            case 1:
                if (mVar.h0 != null) {
                    mVar.I0();
                    mVar.h0 = null;
                    break;
                }
                break;
            case 2:
                mVar.p0();
                break;
            default:
                mVar.getMessagesController().h4 = null;
                if (mVar.j1 == 3 && !mVar.isFinishing()) {
                    mVar.j1 = 4;
                    r88 r88Var = mVar.d1;
                    if (r88Var != null) {
                        r88Var.d(4);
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
