// default package

import android.view.View;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class tn4 {
    public final ep4 a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e = true;
    public boolean f;
    public long g;

    public tn4(ep4 ep4Var) {
        this.a = ep4Var;
    }

    public final void a() {
        if (this.f) {
            boolean z = this.b;
            ep4 ep4Var = this.a;
            if (z || this.c || this.d || !this.e) {
                cp4 cp4Var = ep4Var.b;
                if (cp4Var.e()) {
                    cp4Var.G = true;
                    cp4Var.x.start();
                    cp4Var.D.setEmpty();
                    return;
                }
                return;
            }
            View view = ep4Var.a;
            ul0 ul0Var = ep4Var.l;
            view.removeOnLayoutChangeListener(ul0Var);
            ep4Var.a.addOnLayoutChangeListener(ul0Var);
            ep4Var.c();
            this.g = System.currentTimeMillis();
        }
    }
}
