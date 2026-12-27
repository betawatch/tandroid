// default package

import java.util.Iterator;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dy4 implements o7, hs9, ve, o2b {
    public final /* synthetic */ FragmentContextView a;

    public /* synthetic */ dy4(FragmentContextView fragmentContextView) {
        this.a = fragmentContextView;
    }

    @Override // o2b
    public final void c(kq6 kq6Var) {
        float[] fArr = FragmentContextView.Z0;
        this.a.k(kq6Var);
    }

    @Override // hs9
    public final void g(is9 is9Var) {
        float[] fArr = FragmentContextView.Z0;
        FragmentContextView fragmentContextView = this.a;
        is9 is9Var2 = fragmentContextView.X0;
        float f = 1.0f - is9Var2.a.d.c.a;
        fragmentContextView.d.setAlpha(f);
        fragmentContextView.d.setScaleX(an.V1(0.7f, 1.0f, f));
        fragmentContextView.d.setScaleY(an.V1(0.7f, 1.0f, f));
        Iterator it = is9Var2.iterator();
        while (it.hasNext()) {
            yj6 yj6Var = (yj6) it.next();
            float c = yj6Var.c();
            Object obj = yj6Var.a;
            float V1 = an.V1(0.7f, 1.0f, c);
            ny4 ny4Var = (ny4) obj;
            bm5 bm5Var = ny4Var.b;
            bm5 bm5Var2 = ny4Var.b;
            bm5Var.setAlpha(yj6Var.c());
            bm5Var2.setScaleX(V1);
            bm5Var2.setScaleY(V1);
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
        if (!(eVar instanceof zp3)) {
            lq6.f(eVar.getCurrentAccount()).k(fragmentContextView.n.a());
            return;
        }
        for (int i2 = 0; i2 < 4; i2++) {
            Utilities.d.b(new cq6(lq6.f(i2), (byte) 5));
        }
    }

    @Override // hs9
    public final void a() {
    }
}
