// default package

import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class cf9 implements Runnable {
    public final /* synthetic */ View a;
    public final /* synthetic */ int b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ df9 e;

    public cf9(df9 df9Var, View view, int i, float f, float f2) {
        this.e = df9Var;
        this.a = view;
        this.b = i;
        this.c = f;
        this.d = f2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h16 h16Var = this.e.b;
        kf9 kf9Var = (kf9) h16Var.b;
        if (this == kf9Var.U1) {
            kf9Var.U1 = null;
        }
        View view = this.a;
        if (view != null) {
            kf9Var.s1(view, 0.0f, 0.0f, false);
            if (((kf9) h16Var.b).T1) {
                return;
            }
            try {
                view.playSoundEffect(0);
            } catch (Exception unused) {
            }
            view.sendAccessibilityEvent(1);
            int i = this.b;
            if (i != -1) {
                kf9 kf9Var2 = (kf9) h16Var.b;
                ye9 ye9Var = kf9Var2.X0;
                if (ye9Var != null) {
                    ye9Var.f(i, view);
                    return;
                }
                ze9 ze9Var = kf9Var2.Y0;
                if (ze9Var != null) {
                    ze9Var.e(this.c - view.getX(), this.d - view.getY(), i, view);
                }
            }
        }
    }
}
