// default package

import android.text.Editable;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class rk9 implements v42, z12 {
    public final /* synthetic */ zk9 a;
    public final /* synthetic */ s12 b;

    public /* synthetic */ rk9(zk9 zk9Var, s12 s12Var) {
        this.a = zk9Var;
        this.b = s12Var;
    }

    @Override // v42
    public final void c(mfc mfcVar, int i, boolean z, int i2, long j) {
        s12 s12Var = this.b;
        if (mfcVar == null || mfcVar.geo == null) {
            s12Var.V(true);
            return;
        }
        elc elcVar = new elc();
        elcVar.geo = mfcVar.geo;
        elcVar.zoom = 15;
        elcVar.w = 600;
        elcVar.h = 400;
        this.a.T.W1(elcVar);
        s12Var.V(true);
    }

    @Override // z12
    public final void d(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        if (!arrayList.isEmpty()) {
            this.a.T.f2((z77) arrayList.get(0));
        }
        this.b.V(true);
    }
}
