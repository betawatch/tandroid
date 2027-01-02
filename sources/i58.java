// default package

import org.telegram.tgnet.TLObject;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.m;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class i58 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m b;
    public final /* synthetic */ bvb c;
    public final /* synthetic */ TLObject d;

    public /* synthetic */ i58(m mVar, bvb bvbVar, TLObject tLObject, byte b) {
        this.a = b;
        this.b = mVar;
        this.c = bvbVar;
        this.d = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.d;
        bvb bvbVar = this.c;
        m mVar = this.b;
        switch (b) {
            case 0:
                mVar.i0 = false;
                if (bvbVar == null) {
                    oed oedVar = (oed) tLObject;
                    mVar.e0 = oedVar;
                    byte b2 = 1;
                    if (!TwoStepVerificationActivity.h0(oedVar, false)) {
                        sk.u0(mVar.getParentActivity(), md6.M0(2131743171, null), true);
                        break;
                    } else {
                        mqd mqdVar = mVar.G0;
                        if (mqdVar != null && mVar.e0.has_password) {
                            mqdVar.password_missing = false;
                            mqdVar.can_save_credentials = true;
                            mVar.Y0();
                        }
                        TwoStepVerificationActivity.l0(mVar.e0);
                        m mVar2 = mVar.j0;
                        if (mVar2 != null) {
                            mVar2.Q0(mVar.e0);
                        }
                        if (!mVar.e0.has_password && mVar.h0 == null) {
                            c58 c58Var = new c58(mVar, b2);
                            mVar.h0 = c58Var;
                            pm.i3(c58Var, 5000L);
                            break;
                        }
                    }
                }
                break;
            default:
                mVar.E0(bvbVar, tLObject);
                break;
        }
    }
}
