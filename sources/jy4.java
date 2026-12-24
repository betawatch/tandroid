// default package

import java.util.Iterator;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jy4 implements o7, ns9, we, w2b {
    public final /* synthetic */ FragmentContextView a;

    public /* synthetic */ jy4(FragmentContextView fragmentContextView) {
        this.a = fragmentContextView;
    }

    @Override // w2b
    public final void a(rq6 rq6Var) {
        float[] fArr = FragmentContextView.Z0;
        this.a.k(rq6Var);
    }

    @Override // ns9
    public final void e(os9 os9Var) {
        float[] fArr = FragmentContextView.Z0;
        FragmentContextView fragmentContextView = this.a;
        os9 os9Var2 = fragmentContextView.X0;
        float f = 1.0f - os9Var2.a.d.c.a;
        fragmentContextView.d.setAlpha(f);
        fragmentContextView.d.setScaleX(cn.V1(0.7f, 1.0f, f));
        fragmentContextView.d.setScaleY(cn.V1(0.7f, 1.0f, f));
        Iterator it = os9Var2.iterator();
        while (it.hasNext()) {
            ek6 ek6Var = (ek6) it.next();
            float c = ek6Var.c();
            Object obj = ek6Var.a;
            float V1 = cn.V1(0.7f, 1.0f, c);
            ty4 ty4Var = (ty4) obj;
            km5 km5Var = ty4Var.b;
            km5 km5Var2 = ty4Var.b;
            km5Var.setAlpha(ek6Var.c());
            km5Var2.setScaleX(V1);
            km5Var2.setScaleY(V1);
        }
    }

    @Override // o7
    public final void h(int i) {
        float[] fArr = FragmentContextView.Z0;
        if (i >= 0) {
            float[] fArr2 = FragmentContextView.Z0;
            if (i < 6) {
                MediaController x = MediaController.x();
                FragmentContextView fragmentContextView = this.a;
                float y = x.y(fragmentContextView.c0);
                float f = fArr2[i];
                MediaController.x().k0(fragmentContextView.c0, f);
                if (y != f) {
                    fragmentContextView.l(y, f, false);
                }
            }
        }
    }

    @Override // we
    public final void y(ef efVar, int i) {
        FragmentContextView fragmentContextView = this.a;
        float[] fArr = FragmentContextView.Z0;
        e eVar = fragmentContextView.h;
        if (!(eVar instanceof gq3)) {
            sq6.f(eVar.getCurrentAccount()).k(fragmentContextView.n.a());
            return;
        }
        for (int i2 = 0; i2 < 4; i2++) {
            Utilities.d.b(new jq6(sq6.f(i2), (byte) 5));
        }
    }

    @Override // ns9
    public final void c() {
    }
}
