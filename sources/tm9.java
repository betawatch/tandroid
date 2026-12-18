// default package

import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class tm9 implements Runnable {
    public final /* synthetic */ View a;
    public final /* synthetic */ int b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ um9 e;

    public tm9(um9 um9Var, View view, int i, float f, float f2) {
        this.e = um9Var;
        this.a = view;
        this.b = i;
        this.c = f;
        this.d = f2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        z56 z56Var = this.e.b;
        bn9 bn9Var = (bn9) z56Var.b;
        if (this == bn9Var.U1) {
            bn9Var.U1 = null;
        }
        View view = this.a;
        if (view != null) {
            bn9Var.r1(view, 0.0f, 0.0f, false);
            if (((bn9) z56Var.b).T1) {
                return;
            }
            try {
                view.playSoundEffect(0);
            } catch (Exception unused) {
            }
            view.sendAccessibilityEvent(1);
            int i = this.b;
            if (i != -1) {
                bn9 bn9Var2 = (bn9) z56Var.b;
                pm9 pm9Var = bn9Var2.X0;
                if (pm9Var != null) {
                    pm9Var.d(i, view);
                    return;
                }
                qm9 qm9Var = bn9Var2.Y0;
                if (qm9Var != null) {
                    qm9Var.f(this.c - view.getX(), this.d - view.getY(), i, view);
                }
            }
        }
    }
}
