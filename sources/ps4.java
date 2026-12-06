// default package

import java.util.Iterator;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ps4 implements o7, wh9, td, mra {
    public final /* synthetic */ FragmentContextView a;

    public /* synthetic */ ps4(FragmentContextView fragmentContextView) {
        this.a = fragmentContextView;
    }

    @Override // mra
    public final void e(yh6 yh6Var) {
        float[] fArr = FragmentContextView.W0;
        this.a.k(yh6Var);
    }

    @Override // o7
    public final void g(int i) {
        float[] fArr = FragmentContextView.W0;
        if (i >= 0) {
            float[] fArr2 = FragmentContextView.W0;
            if (i < 6) {
                MediaController z = MediaController.z();
                FragmentContextView fragmentContextView = this.a;
                float A = z.A(fragmentContextView.W);
                float f = fArr2[i];
                MediaController.z().o0(fragmentContextView.W, f);
                if (A != f) {
                    fragmentContextView.l(A, f, false);
                }
            }
        }
    }

    @Override // wh9
    public final void h(xh9 xh9Var) {
        float[] fArr = FragmentContextView.W0;
        FragmentContextView fragmentContextView = this.a;
        xh9 xh9Var2 = fragmentContextView.U0;
        float f = 1.0f - xh9Var2.a.d.c.a;
        fragmentContextView.d.setAlpha(f);
        fragmentContextView.d.setScaleX(ul.T1(0.7f, 1.0f, f));
        fragmentContextView.d.setScaleY(ul.T1(0.7f, 1.0f, f));
        Iterator it = xh9Var2.iterator();
        while (it.hasNext()) {
            mb6 mb6Var = (mb6) it.next();
            float c = mb6Var.c();
            Object obj = mb6Var.a;
            float T1 = ul.T1(0.7f, 1.0f, c);
            zs4 zs4Var = (zs4) obj;
            fe5 fe5Var = zs4Var.b;
            fe5 fe5Var2 = zs4Var.b;
            fe5Var.setAlpha(mb6Var.c());
            fe5Var2.setScaleX(T1);
            fe5Var2.setScaleY(T1);
        }
    }

    @Override // td
    public final void r(wd wdVar, int i) {
        FragmentContextView fragmentContextView = this.a;
        float[] fArr = FragmentContextView.W0;
        e eVar = fragmentContextView.h;
        if (!(eVar instanceof xl3)) {
            zh6.f(eVar.getCurrentAccount()).k(fragmentContextView.n.a());
            return;
        }
        for (int i2 = 0; i2 < 4; i2++) {
            Utilities.d.b(new qh6(zh6.f(i2), (byte) 5));
        }
    }

    @Override // wh9
    public final void a() {
    }
}
