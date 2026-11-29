// default package

import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class m99 implements Runnable {
    public final /* synthetic */ View a;
    public final /* synthetic */ int b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ n99 e;

    public m99(n99 n99Var, View view, int i, float f, float f2) {
        this.e = n99Var;
        this.a = view;
        this.b = i;
        this.c = f;
        this.d = f2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        cw5 cw5Var = this.e.b;
        u99 u99Var = (u99) cw5Var.b;
        if (this == u99Var.R1) {
            u99Var.R1 = null;
        }
        View view = this.a;
        if (view != null) {
            u99Var.m1(view, 0.0f, 0.0f, false);
            if (((u99) cw5Var.b).Q1) {
                return;
            }
            try {
                view.playSoundEffect(0);
            } catch (Exception unused) {
            }
            view.sendAccessibilityEvent(1);
            int i = this.b;
            if (i != -1) {
                u99 u99Var2 = (u99) cw5Var.b;
                i99 i99Var = u99Var2.U0;
                if (i99Var != null) {
                    i99Var.d(i, view);
                    return;
                }
                j99 j99Var = u99Var2.V0;
                if (j99Var != null) {
                    j99Var.h(this.c - view.getX(), this.d - view.getY(), i, view);
                }
            }
        }
    }
}
