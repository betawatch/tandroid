// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ur8 implements re, b8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vr8 b;

    public /* synthetic */ ur8(vr8 vr8Var, byte b) {
        this.a = b;
        this.b = vr8Var;
    }

    @Override // b8f
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        if (((d3f) obj).d == 1) {
            xfe xfeVar = (xfe) view;
            boolean z = !xfeVar.e.h;
            vr8 vr8Var = this.b;
            vr8Var.n = z;
            xfeVar.setChecked(z);
            vr8Var.d.j3.O(true);
            vr8Var.h0(true);
        }
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        vr8 vr8Var = this.b;
        switch (b) {
            case 0:
                vr8Var.l0();
                break;
            default:
                vr8Var.finishFragment();
                break;
        }
    }
}
