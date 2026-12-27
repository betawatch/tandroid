// default package

import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class pt4 {
    public final av4 a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e = true;
    public boolean f;
    public long g;

    public pt4(av4 av4Var) {
        this.a = av4Var;
    }

    public final void a() {
        if (this.f) {
            boolean z = this.b;
            av4 av4Var = this.a;
            if (z || this.c || this.d || !this.e) {
                yu4 yu4Var = av4Var.b;
                if (yu4Var.e()) {
                    yu4Var.G = true;
                    yu4Var.x.start();
                    yu4Var.D.setEmpty();
                    return;
                }
                return;
            }
            View view = av4Var.a;
            nu4 nu4Var = av4Var.l;
            view.removeOnLayoutChangeListener(nu4Var);
            av4Var.a.addOnLayoutChangeListener(nu4Var);
            av4Var.c();
            this.g = System.currentTimeMillis();
        }
    }
}
