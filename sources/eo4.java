// default package

import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class eo4 {
    public final pp4 a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e = true;
    public boolean f;
    public long g;

    public eo4(pp4 pp4Var) {
        this.a = pp4Var;
    }

    public final void a() {
        if (this.f) {
            boolean z = this.b;
            pp4 pp4Var = this.a;
            if (z || this.c || this.d || !this.e) {
                np4 np4Var = pp4Var.b;
                if (np4Var.e()) {
                    np4Var.G = true;
                    np4Var.x.start();
                    np4Var.D.setEmpty();
                    return;
                }
                return;
            }
            View view = pp4Var.a;
            cp4 cp4Var = pp4Var.l;
            view.removeOnLayoutChangeListener(cp4Var);
            pp4Var.a.addOnLayoutChangeListener(cp4Var);
            pp4Var.c();
            this.g = System.currentTimeMillis();
        }
    }
}
