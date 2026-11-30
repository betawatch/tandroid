// default package

import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ja9 implements Runnable {
    public final /* synthetic */ View a;
    public final /* synthetic */ int b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ ka9 e;

    public ja9(ka9 ka9Var, View view, int i, float f, float f2) {
        this.e = ka9Var;
        this.a = view;
        this.b = i;
        this.c = f;
        this.d = f2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        kw5 kw5Var = this.e.b;
        ra9 ra9Var = (ra9) kw5Var.b;
        if (this == ra9Var.R1) {
            ra9Var.R1 = null;
        }
        View view = this.a;
        if (view != null) {
            ra9Var.n1(view, 0.0f, 0.0f, false);
            if (((ra9) kw5Var.b).Q1) {
                return;
            }
            try {
                view.playSoundEffect(0);
            } catch (Exception unused) {
            }
            view.sendAccessibilityEvent(1);
            int i = this.b;
            if (i != -1) {
                ra9 ra9Var2 = (ra9) kw5Var.b;
                fa9 fa9Var = ra9Var2.U0;
                if (fa9Var != null) {
                    fa9Var.d(i, view);
                    return;
                }
                ga9 ga9Var = ra9Var2.V0;
                if (ga9Var != null) {
                    ga9Var.h(this.c - view.getX(), this.d - view.getY(), i, view);
                }
            }
        }
    }
}
