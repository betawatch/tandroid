// default package

import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class nl4 {
    public final ym4 a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e = true;
    public boolean f;
    public long g;

    public nl4(ym4 ym4Var) {
        this.a = ym4Var;
    }

    public final void a() {
        if (this.f) {
            boolean z = this.b;
            ym4 ym4Var = this.a;
            if (z || this.c || this.d || !this.e) {
                wm4 wm4Var = ym4Var.b;
                if (wm4Var.e()) {
                    wm4Var.G = true;
                    wm4Var.x.start();
                    wm4Var.D.setEmpty();
                    return;
                }
                return;
            }
            View view = ym4Var.a;
            lm4 lm4Var = ym4Var.l;
            view.removeOnLayoutChangeListener(lm4Var);
            ym4Var.a.addOnLayoutChangeListener(lm4Var);
            ym4Var.c();
            this.g = System.currentTimeMillis();
        }
    }
}
