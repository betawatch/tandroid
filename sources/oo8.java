// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class oo8 implements te, wjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qo8 b;

    public /* synthetic */ oo8(qo8 qo8Var, byte b) {
        this.a = b;
        this.b = qo8Var;
    }

    @Override // wjf
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        if (((aff) obj).d == 1) {
            vre vreVar = (vre) view;
            boolean z = !vreVar.e.h;
            qo8 qo8Var = this.b;
            qo8Var.n = z;
            vreVar.setChecked(z);
            qo8Var.d.j3.O(true);
            qo8Var.e0(true);
        }
    }

    @Override // te
    public final void q(bf bfVar, int i) {
        byte b = this.a;
        qo8 qo8Var = this.b;
        switch (b) {
            case 0:
                qo8Var.k0();
                break;
            default:
                qo8Var.finishFragment();
                break;
        }
    }
}
