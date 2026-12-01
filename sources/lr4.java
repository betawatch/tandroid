// default package

import java.util.Iterator;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lr4 implements m7, pf9, ed, cpa {
    public final /* synthetic */ FragmentContextView a;

    public /* synthetic */ lr4(FragmentContextView fragmentContextView) {
        this.a = fragmentContextView;
    }

    @Override // cpa
    public final void a(og6 og6Var) {
        float[] fArr = FragmentContextView.W0;
        this.a.k(og6Var);
    }

    @Override // pf9
    public final void e(qf9 qf9Var) {
        float[] fArr = FragmentContextView.W0;
        FragmentContextView fragmentContextView = this.a;
        qf9 qf9Var2 = fragmentContextView.U0;
        float f = 1.0f - qf9Var2.a.d.c.a;
        fragmentContextView.d.setAlpha(f);
        fragmentContextView.d.setScaleX(gl.S1(0.7f, 1.0f, f));
        fragmentContextView.d.setScaleY(gl.S1(0.7f, 1.0f, f));
        Iterator it = qf9Var2.iterator();
        while (it.hasNext()) {
            ca6 ca6Var = (ca6) it.next();
            float c = ca6Var.c();
            Object obj = ca6Var.a;
            float S1 = gl.S1(0.7f, 1.0f, c);
            vr4 vr4Var = (vr4) obj;
            wc5 wc5Var = vr4Var.b;
            wc5 wc5Var2 = vr4Var.b;
            wc5Var.setAlpha(ca6Var.c());
            wc5Var2.setScaleX(S1);
            wc5Var2.setScaleY(S1);
        }
    }

    @Override // m7
    public final void m(int i) {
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

    @Override // ed
    public final void r(hd hdVar, int i) {
        FragmentContextView fragmentContextView = this.a;
        float[] fArr = FragmentContextView.W0;
        e eVar = fragmentContextView.h;
        if (!(eVar instanceof yk3)) {
            pg6.f(eVar.getCurrentAccount()).k(fragmentContextView.n.a());
            return;
        }
        for (int i2 = 0; i2 < 4; i2++) {
            Utilities.d.c(new gg6(pg6.f(i2), (byte) 5));
        }
    }

    @Override // pf9
    public final void d() {
    }
}
