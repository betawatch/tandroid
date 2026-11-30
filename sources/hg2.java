// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hg2 implements pk6, by9 {
    public final /* synthetic */ jg2 a;

    public /* synthetic */ hg2(jg2 jg2Var) {
        this.a = jg2Var;
    }

    @Override // by9
    public final boolean C1(int i) {
        return true;
    }

    @Override // by9
    public final ej6 D0() {
        return null;
    }

    @Override // by9
    public final ej6 Z0() {
        return null;
    }

    @Override // pk6
    public final boolean a(qk6 qk6Var, boolean z) {
        int intValue = ((Integer) qk6Var.getTag()).intValue();
        jg2 jg2Var = this.a;
        TLObject E = jg2Var.E(intValue);
        if (!(E instanceof TLRPC.ChannelParticipant)) {
            return false;
        }
        return jg2Var.E.g0((TLRPC.ChannelParticipant) E, !z, qk6Var);
    }

    @Override // by9
    public final void p(int i) {
        jg2 jg2Var = this.a;
        kg2 kg2Var = jg2Var.E;
        if (jg2Var.h.e()) {
            return;
        }
        int i2 = jg2Var.r;
        jg2Var.f();
        if (jg2Var.r > i2) {
            kg2Var.B0(i2);
        }
        if (jg2Var.s || jg2Var.r != 0 || i == 0) {
            return;
        }
        kg2Var.b.e(false, true);
    }

    @Override // by9
    public final void X1(ArrayList arrayList) {
    }
}
