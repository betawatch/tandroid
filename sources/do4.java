// default package

import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class do4 {
    public final np4 a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e = true;
    public boolean f;
    public long g;

    public do4(np4 np4Var) {
        this.a = np4Var;
    }

    public final void a() {
        if (this.f) {
            boolean z = this.b;
            np4 np4Var = this.a;
            if (z || this.c || this.d || !this.e) {
                lp4 lp4Var = np4Var.b;
                if (lp4Var.e()) {
                    lp4Var.G = true;
                    lp4Var.x.start();
                    lp4Var.D.setEmpty();
                    return;
                }
                return;
            }
            View view = np4Var.a;
            vl0 vl0Var = np4Var.l;
            view.removeOnLayoutChangeListener(vl0Var);
            np4Var.a.addOnLayoutChangeListener(vl0Var);
            np4Var.c();
            this.g = System.currentTimeMillis();
        }
    }
}
