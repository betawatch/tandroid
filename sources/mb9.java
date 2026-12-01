// default package

import android.view.View;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class mb9 implements Runnable {
    public final /* synthetic */ View a;
    public final /* synthetic */ int b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ nb9 e;

    public mb9(nb9 nb9Var, View view, int i, float f, float f2) {
        this.e = nb9Var;
        this.a = view;
        this.b = i;
        this.c = f;
        this.d = f2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ix5 ix5Var = this.e.b;
        ub9 ub9Var = (ub9) ix5Var.b;
        if (this == ub9Var.R1) {
            ub9Var.R1 = null;
        }
        View view = this.a;
        if (view != null) {
            ub9Var.q1(view, 0.0f, 0.0f, false);
            if (((ub9) ix5Var.b).Q1) {
                return;
            }
            try {
                view.playSoundEffect(0);
            } catch (Exception unused) {
            }
            view.sendAccessibilityEvent(1);
            int i = this.b;
            if (i != -1) {
                ub9 ub9Var2 = (ub9) ix5Var.b;
                ib9 ib9Var = ub9Var2.U0;
                if (ib9Var != null) {
                    ib9Var.c(i, view);
                    return;
                }
                jb9 jb9Var = ub9Var2.V0;
                if (jb9Var != null) {
                    jb9Var.h(this.c - view.getX(), this.d - view.getY(), i, view);
                }
            }
        }
    }
}
