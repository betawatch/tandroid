// default package

import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class sf9 implements Runnable {
    public final /* synthetic */ View a;
    public final /* synthetic */ int b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ tf9 e;

    public sf9(tf9 tf9Var, View view, int i, float f, float f2) {
        this.e = tf9Var;
        this.a = view;
        this.b = i;
        this.c = f;
        this.d = f2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        r06 r06Var = this.e.b;
        ag9 ag9Var = (ag9) r06Var.b;
        if (this == ag9Var.R1) {
            ag9Var.R1 = null;
        }
        View view = this.a;
        if (view != null) {
            ag9Var.r1(view, 0.0f, 0.0f, false);
            if (((ag9) r06Var.b).Q1) {
                return;
            }
            try {
                view.playSoundEffect(0);
            } catch (Exception unused) {
            }
            view.sendAccessibilityEvent(1);
            int i = this.b;
            if (i != -1) {
                ag9 ag9Var2 = (ag9) r06Var.b;
                of9 of9Var = ag9Var2.U0;
                if (of9Var != null) {
                    of9Var.c(i, view);
                    return;
                }
                pf9 pf9Var = ag9Var2.V0;
                if (pf9Var != null) {
                    pf9Var.g(this.c - view.getX(), this.d - view.getY(), i, view);
                }
            }
        }
    }
}
