// default package

import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class jb9 implements Runnable {
    public final /* synthetic */ View a;
    public final /* synthetic */ int b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ kb9 e;

    public jb9(kb9 kb9Var, View view, int i, float f, float f2) {
        this.e = kb9Var;
        this.a = view;
        this.b = i;
        this.c = f;
        this.d = f2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        xx5 xx5Var = this.e.b;
        rb9 rb9Var = (rb9) xx5Var.b;
        if (this == rb9Var.U1) {
            rb9Var.U1 = null;
        }
        View view = this.a;
        if (view != null) {
            rb9Var.s1(view, 0.0f, 0.0f, false);
            if (((rb9) xx5Var.b).T1) {
                return;
            }
            try {
                view.playSoundEffect(0);
            } catch (Exception unused) {
            }
            view.sendAccessibilityEvent(1);
            int i = this.b;
            if (i != -1) {
                rb9 rb9Var2 = (rb9) xx5Var.b;
                fb9 fb9Var = rb9Var2.X0;
                if (fb9Var != null) {
                    fb9Var.f(i, view);
                    return;
                }
                gb9 gb9Var = rb9Var2.Y0;
                if (gb9Var != null) {
                    gb9Var.e(this.c - view.getX(), this.d - view.getY(), i, view);
                }
            }
        }
    }
}
