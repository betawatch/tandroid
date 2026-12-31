// default package

import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class hn4 {
    public final so4 a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e = true;
    public boolean f;
    public long g;

    public hn4(so4 so4Var) {
        this.a = so4Var;
    }

    public final void a() {
        if (this.f) {
            boolean z = this.b;
            so4 so4Var = this.a;
            if (z || this.c || this.d || !this.e) {
                qo4 qo4Var = so4Var.b;
                if (qo4Var.e()) {
                    qo4Var.G = true;
                    qo4Var.x.start();
                    qo4Var.D.setEmpty();
                    return;
                }
                return;
            }
            View view = so4Var.a;
            fo4 fo4Var = so4Var.l;
            view.removeOnLayoutChangeListener(fo4Var);
            so4Var.a.addOnLayoutChangeListener(fo4Var);
            so4Var.c();
            this.g = System.currentTimeMillis();
        }
    }
}
