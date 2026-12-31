// default package

import org.telegram.ui.m;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class f88 implements q88 {
    public final /* synthetic */ m a;

    public /* synthetic */ f88(m mVar) {
        this.a = mVar;
    }

    @Override // q88
    public final void G0(fje fjeVar) {
        m mVar = this.a;
        mVar.M0 = fjeVar;
        mVar.P0(fjeVar.info);
    }

    @Override // q88
    public final boolean R(String str, String str2, boolean z, f4c f4cVar, anc ancVar) {
        return false;
    }

    public final void a(Exception exc) {
        m mVar = this.a;
        if (mVar.U0) {
            return;
        }
        mVar.V0(true, false);
        mVar.R0(false);
        if ((exc instanceof e1) || (exc instanceof f1)) {
            sk.t0(rf6.M0(2131746936, null), mVar);
        } else {
            sk.t0(exc.getMessage(), mVar);
        }
    }

    @Override // q88
    public final void Q() {
    }

    @Override // q88
    public final void Y(led ledVar) {
    }
}
