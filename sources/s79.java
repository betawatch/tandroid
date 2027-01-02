// default package

import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class s79 implements Runnable {
    public final /* synthetic */ View a;
    public final /* synthetic */ int b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ t79 e;

    public s79(t79 t79Var, View view, int i, float f, float f2) {
        this.e = t79Var;
        this.a = view;
        this.b = i;
        this.c = f;
        this.d = f2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        vv5 vv5Var = this.e.b;
        a89 a89Var = (a89) vv5Var.b;
        if (this == a89Var.U1) {
            a89Var.U1 = null;
        }
        View view = this.a;
        if (view != null) {
            a89Var.s1(view, 0.0f, 0.0f, false);
            if (((a89) vv5Var.b).T1) {
                return;
            }
            try {
                view.playSoundEffect(0);
            } catch (Exception unused) {
            }
            view.sendAccessibilityEvent(1);
            int i = this.b;
            if (i != -1) {
                a89 a89Var2 = (a89) vv5Var.b;
                o79 o79Var = a89Var2.X0;
                if (o79Var != null) {
                    o79Var.f(i, view);
                    return;
                }
                p79 p79Var = a89Var2.Y0;
                if (p79Var != null) {
                    p79Var.g(this.c - view.getX(), this.d - view.getY(), i, view);
                }
            }
        }
    }
}
