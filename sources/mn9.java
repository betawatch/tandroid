// default package

import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class mn9 implements Runnable {
    public final /* synthetic */ View a;
    public final /* synthetic */ int b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ nn9 e;

    public mn9(nn9 nn9Var, View view, int i, float f, float f2) {
        this.e = nn9Var;
        this.a = view;
        this.b = i;
        this.c = f;
        this.d = f2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e76 e76Var = this.e.b;
        un9 un9Var = (un9) e76Var.b;
        if (this == un9Var.U1) {
            un9Var.U1 = null;
        }
        View view = this.a;
        if (view != null) {
            un9Var.s1(view, 0.0f, 0.0f, false);
            if (((un9) e76Var.b).T1) {
                return;
            }
            try {
                view.playSoundEffect(0);
            } catch (Exception unused) {
            }
            view.sendAccessibilityEvent(1);
            int i = this.b;
            if (i != -1) {
                un9 un9Var2 = (un9) e76Var.b;
                in9 in9Var = un9Var2.X0;
                if (in9Var != null) {
                    in9Var.d(i, view);
                    return;
                }
                jn9 jn9Var = un9Var2.Y0;
                if (jn9Var != null) {
                    jn9Var.f(this.c - view.getX(), this.d - view.getY(), i, view);
                }
            }
        }
    }
}
