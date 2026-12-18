// default package

import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class rs4 {
    public final cu4 a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e = true;
    public boolean f;
    public long g;

    public rs4(cu4 cu4Var) {
        this.a = cu4Var;
    }

    public final void a() {
        if (this.f) {
            boolean z = this.b;
            cu4 cu4Var = this.a;
            if (z || this.c || this.d || !this.e) {
                au4 au4Var = cu4Var.b;
                if (au4Var.e()) {
                    au4Var.G = true;
                    au4Var.x.start();
                    au4Var.D.setEmpty();
                    return;
                }
                return;
            }
            View view = cu4Var.a;
            pt4 pt4Var = cu4Var.l;
            view.removeOnLayoutChangeListener(pt4Var);
            cu4Var.a.addOnLayoutChangeListener(pt4Var);
            cu4Var.c();
            this.g = System.currentTimeMillis();
        }
    }
}
