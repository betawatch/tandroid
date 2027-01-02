// default package

import org.telegram.ui.m;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class c58 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m b;

    public /* synthetic */ c58(m mVar, byte b) {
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
                    b68 b68Var = mVar.d1;
                    if (b68Var != null) {
                        b68Var.c(4);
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
