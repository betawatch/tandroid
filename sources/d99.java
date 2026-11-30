// default package

import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class d99 implements Runnable {
    public final /* synthetic */ View a;
    public final /* synthetic */ int b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ e99 e;

    public d99(e99 e99Var, View view, int i, float f, float f2) {
        this.e = e99Var;
        this.a = view;
        this.b = i;
        this.c = f;
        this.d = f2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        hv5 hv5Var = this.e.b;
        l99 l99Var = (l99) hv5Var.b;
        if (this == l99Var.R1) {
            l99Var.R1 = null;
        }
        View view = this.a;
        if (view != null) {
            l99Var.n1(view, 0.0f, 0.0f, false);
            if (((l99) hv5Var.b).Q1) {
                return;
            }
            try {
                view.playSoundEffect(0);
            } catch (Exception unused) {
            }
            view.sendAccessibilityEvent(1);
            int i = this.b;
            if (i != -1) {
                l99 l99Var2 = (l99) hv5Var.b;
                z89 z89Var = l99Var2.U0;
                if (z89Var != null) {
                    z89Var.e(i, view);
                    return;
                }
                a99 a99Var = l99Var2.V0;
                if (a99Var != null) {
                    a99Var.d(this.c - view.getX(), this.d - view.getY(), i, view);
                }
            }
        }
    }
}
