// default package

import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class jo4 {
    public final vp4 a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e = true;
    public boolean f;
    public long g;

    public jo4(vp4 vp4Var) {
        this.a = vp4Var;
    }

    public final void a() {
        if (this.f) {
            boolean z = this.b;
            vp4 vp4Var = this.a;
            if (z || this.c || this.d || !this.e) {
                tp4 tp4Var = vp4Var.b;
                if (tp4Var.e()) {
                    tp4Var.G = true;
                    tp4Var.x.start();
                    tp4Var.D.setEmpty();
                    return;
                }
                return;
            }
            View view = vp4Var.a;
            ip4 ip4Var = vp4Var.l;
            view.removeOnLayoutChangeListener(ip4Var);
            vp4Var.a.addOnLayoutChangeListener(ip4Var);
            vp4Var.c();
            this.g = System.currentTimeMillis();
        }
    }
}
