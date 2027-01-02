// default package

import org.telegram.ui.m;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class q58 implements a68 {
    public final /* synthetic */ m a;

    public /* synthetic */ q58(m mVar) {
        this.a = mVar;
    }

    @Override // a68
    public final boolean A(String str, String str2, boolean z, p2c p2cVar, xlc xlcVar) {
        return false;
    }

    @Override // a68
    public final void Z(nje njeVar) {
        m mVar = this.a;
        mVar.M0 = njeVar;
        mVar.P0(njeVar.info);
    }

    public final void a(Exception exc) {
        m mVar = this.a;
        if (mVar.U0) {
            return;
        }
        mVar.V0(true, false);
        mVar.R0(false);
        if ((exc instanceof e1) || (exc instanceof f1)) {
            sk.t0(md6.M0(2131746936, null), mVar);
        } else {
            sk.t0(exc.getMessage(), mVar);
        }
    }

    @Override // a68
    public final void z() {
    }

    @Override // a68
    public final void D(oed oedVar) {
    }
}
