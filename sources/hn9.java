// default package

import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class hn9 implements Runnable {
    public final /* synthetic */ View a;
    public final /* synthetic */ int b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ in9 e;

    public hn9(in9 in9Var, View view, int i, float f, float f2) {
        this.e = in9Var;
        this.a = view;
        this.b = i;
        this.c = f;
        this.d = f2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        x66 x66Var = this.e.b;
        pn9 pn9Var = (pn9) x66Var.b;
        if (this == pn9Var.U1) {
            pn9Var.U1 = null;
        }
        View view = this.a;
        if (view != null) {
            pn9Var.s1(view, 0.0f, 0.0f, false);
            if (((pn9) x66Var.b).T1) {
                return;
            }
            try {
                view.playSoundEffect(0);
            } catch (Exception unused) {
            }
            view.sendAccessibilityEvent(1);
            int i = this.b;
            if (i != -1) {
                pn9 pn9Var2 = (pn9) x66Var.b;
                dn9 dn9Var = pn9Var2.X0;
                if (dn9Var != null) {
                    dn9Var.e(i, view);
                    return;
                }
                en9 en9Var = pn9Var2.Y0;
                if (en9Var != null) {
                    en9Var.d(this.c - view.getX(), this.d - view.getY(), i, view);
                }
            }
        }
    }
}
