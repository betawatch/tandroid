// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.m;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class nc8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ TLObject d;

    public /* synthetic */ nc8(m mVar, TLRPC.TL_error tL_error, TLObject tLObject, byte b) {
        this.a = b;
        this.b = mVar;
        this.c = tL_error;
        this.d = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.d;
        TLRPC.TL_error tL_error = this.c;
        m mVar = this.b;
        switch (b) {
            case 0:
                mVar.i0 = false;
                if (tL_error == null) {
                    j6d j6dVar = (j6d) tLObject;
                    mVar.e0 = j6dVar;
                    byte b2 = 1;
                    if (!TwoStepVerificationActivity.j0(j6dVar, false)) {
                        qk.u0(mVar.getParentActivity(), fj6.M0(2131743235, null), true);
                        break;
                    } else {
                        shd shdVar = mVar.G0;
                        if (shdVar != null && mVar.e0.has_password) {
                            shdVar.password_missing = false;
                            shdVar.can_save_credentials = true;
                            mVar.Y0();
                        }
                        TwoStepVerificationActivity.n0(mVar.e0);
                        m mVar2 = mVar.j0;
                        if (mVar2 != null) {
                            mVar2.Q0(mVar.e0);
                        }
                        if (!mVar.e0.has_password && mVar.h0 == null) {
                            ic8 ic8Var = new ic8(mVar, b2);
                            mVar.h0 = ic8Var;
                            nm.i3(ic8Var, 5000L);
                            break;
                        }
                    }
                }
                break;
            default:
                mVar.E0(tLObject, tL_error);
                break;
        }
    }
}
