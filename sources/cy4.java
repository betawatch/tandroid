// default package

import java.util.Iterator;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cy4 implements o7, ir9, ve, p1b {
    public final /* synthetic */ FragmentContextView a;

    public /* synthetic */ cy4(FragmentContextView fragmentContextView) {
        this.a = fragmentContextView;
    }

    @Override // p1b
    public final void c(iq6 iq6Var) {
        float[] fArr = FragmentContextView.Z0;
        this.a.k(iq6Var);
    }

    @Override // ir9
    public final void g(jr9 jr9Var) {
        float[] fArr = FragmentContextView.Z0;
        FragmentContextView fragmentContextView = this.a;
        jr9 jr9Var2 = fragmentContextView.X0;
        float f = 1.0f - jr9Var2.a.d.c.a;
        fragmentContextView.d.setAlpha(f);
        fragmentContextView.d.setScaleX(an.V1(0.7f, 1.0f, f));
        fragmentContextView.d.setScaleY(an.V1(0.7f, 1.0f, f));
        Iterator it = jr9Var2.iterator();
        while (it.hasNext()) {
            wj6 wj6Var = (wj6) it.next();
            float c = wj6Var.c();
            Object obj = wj6Var.a;
            float V1 = an.V1(0.7f, 1.0f, c);
            my4 my4Var = (my4) obj;
            zl5 zl5Var = my4Var.b;
            zl5 zl5Var2 = my4Var.b;
            zl5Var.setAlpha(wj6Var.c());
            zl5Var2.setScaleX(V1);
            zl5Var2.setScaleY(V1);
        }
    }

    @Override // o7
    public final void l(int i) {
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

    @Override // ve
    public final void o(df dfVar, int i) {
        FragmentContextView fragmentContextView = this.a;
        float[] fArr = FragmentContextView.Z0;
        e eVar = fragmentContextView.h;
        if (!(eVar instanceof yp3)) {
            jq6.f(eVar.getCurrentAccount()).k(fragmentContextView.n.a());
            return;
        }
        for (int i2 = 0; i2 < 4; i2++) {
            Utilities.d.b(new aq6(jq6.f(i2), (byte) 5));
        }
    }

    @Override // ir9
    public final void a() {
    }
}
