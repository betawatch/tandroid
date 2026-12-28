// default package

import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class sp4 {
    public final dr4 a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e = true;
    public boolean f;
    public long g;

    public sp4(dr4 dr4Var) {
        this.a = dr4Var;
    }

    public final void a() {
        if (this.f) {
            boolean z = this.b;
            dr4 dr4Var = this.a;
            if (z || this.c || this.d || !this.e) {
                br4 br4Var = dr4Var.b;
                if (br4Var.e()) {
                    br4Var.G = true;
                    br4Var.x.start();
                    br4Var.D.setEmpty();
                    return;
                }
                return;
            }
            View view = dr4Var.a;
            qq4 qq4Var = dr4Var.l;
            view.removeOnLayoutChangeListener(qq4Var);
            dr4Var.a.addOnLayoutChangeListener(qq4Var);
            dr4Var.c();
            this.g = System.currentTimeMillis();
        }
    }
}
