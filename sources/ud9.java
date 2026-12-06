// default package

import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ud9 implements Runnable {
    public final /* synthetic */ View a;
    public final /* synthetic */ int b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ vd9 e;

    public ud9(vd9 vd9Var, View view, int i, float f, float f2) {
        this.e = vd9Var;
        this.a = view;
        this.b = i;
        this.c = f;
        this.d = f2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ty5 ty5Var = this.e.b;
        ce9 ce9Var = (ce9) ty5Var.b;
        if (this == ce9Var.R1) {
            ce9Var.R1 = null;
        }
        View view = this.a;
        if (view != null) {
            ce9Var.r1(view, 0.0f, 0.0f, false);
            if (((ce9) ty5Var.b).Q1) {
                return;
            }
            try {
                view.playSoundEffect(0);
            } catch (Exception unused) {
            }
            view.sendAccessibilityEvent(1);
            int i = this.b;
            if (i != -1) {
                ce9 ce9Var2 = (ce9) ty5Var.b;
                qd9 qd9Var = ce9Var2.U0;
                if (qd9Var != null) {
                    qd9Var.d(i, view);
                    return;
                }
                rd9 rd9Var = ce9Var2.V0;
                if (rd9Var != null) {
                    rd9Var.c(this.c - view.getX(), this.d - view.getY(), i, view);
                }
            }
        }
    }
}
