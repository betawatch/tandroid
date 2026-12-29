// default package

import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class tp4 {
    public final er4 a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e = true;
    public boolean f;
    public long g;

    public tp4(er4 er4Var) {
        this.a = er4Var;
    }

    public final void a() {
        if (this.f) {
            boolean z = this.b;
            er4 er4Var = this.a;
            if (z || this.c || this.d || !this.e) {
                cr4 cr4Var = er4Var.b;
                if (cr4Var.e()) {
                    cr4Var.G = true;
                    cr4Var.x.start();
                    cr4Var.D.setEmpty();
                    return;
                }
                return;
            }
            View view = er4Var.a;
            rq4 rq4Var = er4Var.l;
            view.removeOnLayoutChangeListener(rq4Var);
            er4Var.a.addOnLayoutChangeListener(rq4Var);
            er4Var.c();
            this.g = System.currentTimeMillis();
        }
    }
}
