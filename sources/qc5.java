// default package

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class qc5 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ td5 b;

    public /* synthetic */ qc5(td5 td5Var, byte b) {
        this.a = b;
        this.b = td5Var;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        byte b = this.a;
        td5 td5Var = this.b;
        switch (b) {
            case 0:
                td5Var.F1.getViewTreeObserver().removeOnPreDrawListener(this);
                td5Var.P3.h(null);
                ul.X3(td5Var.a4);
                td5Var.b.requestLayout();
                break;
            default:
                td5Var.F1.getViewTreeObserver().removeOnPreDrawListener(this);
                td5Var.P3.h(null);
                ul.X3(td5Var.a4);
                td5Var.b.requestLayout();
                break;
        }
        return false;
    }
}
