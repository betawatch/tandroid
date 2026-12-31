// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class rg2 implements te, wjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vg2 b;

    public /* synthetic */ rg2(vg2 vg2Var, byte b) {
        this.a = b;
        this.b = vg2Var;
    }

    @Override // wjf
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.b.l0((aff) obj, (View) obj2);
    }

    @Override // te
    public final void q(bf bfVar, int i) {
        byte b = this.a;
        vg2 vg2Var = this.b;
        switch (b) {
            case 0:
                vg2Var.m0();
                break;
            case 1:
                vg2Var.finishFragment();
                break;
            default:
                vg2Var.m0();
                break;
        }
    }
}
