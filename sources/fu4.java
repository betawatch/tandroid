// default package

import java.util.Iterator;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class fu4 implements m7, vk9, re, jta {
    public final /* synthetic */ FragmentContextView a;

    public /* synthetic */ fu4(FragmentContextView fragmentContextView) {
        this.a = fragmentContextView;
    }

    @Override // jta
    public final void a(yk6 yk6Var) {
        float[] fArr = FragmentContextView.Z0;
        this.a.k(yk6Var);
    }

    @Override // vk9
    public final void g(wk9 wk9Var) {
        float[] fArr = FragmentContextView.Z0;
        FragmentContextView fragmentContextView = this.a;
        wk9 wk9Var2 = fragmentContextView.X0;
        float f = 1.0f - wk9Var2.a.d.c.a;
        fragmentContextView.d.setAlpha(f);
        fragmentContextView.d.setScaleX(nm.V1(0.7f, 1.0f, f));
        fragmentContextView.d.setScaleY(nm.V1(0.7f, 1.0f, f));
        Iterator it = wk9Var2.iterator();
        while (it.hasNext()) {
            xd6 xd6Var = (xd6) it.next();
            float c = xd6Var.c();
            Object obj = xd6Var.a;
            float V1 = nm.V1(0.7f, 1.0f, c);
            ou4 ou4Var = (ou4) obj;
            zg5 zg5Var = ou4Var.b;
            zg5 zg5Var2 = ou4Var.b;
            zg5Var.setAlpha(xd6Var.c());
            zg5Var2.setScaleX(V1);
            zg5Var2.setScaleY(V1);
        }
    }

    @Override // m7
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

    @Override // re
    public final void u(ze zeVar, int i) {
        FragmentContextView fragmentContextView = this.a;
        float[] fArr = FragmentContextView.Z0;
        e eVar = fragmentContextView.h;
        if (!(eVar instanceof an3)) {
            zk6.f(eVar.getCurrentAccount()).k(fragmentContextView.n.a());
            return;
        }
        for (int i2 = 0; i2 < 4; i2++) {
            Utilities.d.b(new qk6(zk6.f(i2), (byte) 5));
        }
    }

    @Override // vk9
    public final void b() {
    }
}
