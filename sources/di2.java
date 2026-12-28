// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class di2 implements re, b8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hi2 b;

    public /* synthetic */ di2(hi2 hi2Var, byte b) {
        this.a = b;
        this.b = hi2Var;
    }

    @Override // b8f
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.b.m0((d3f) obj, (View) obj2);
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        hi2 hi2Var = this.b;
        switch (b) {
            case 0:
                hi2Var.n0();
                break;
            case 1:
                hi2Var.finishFragment();
                break;
            default:
                hi2Var.n0();
                break;
        }
    }
}
