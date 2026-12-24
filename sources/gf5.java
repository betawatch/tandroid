// default package

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class gf5 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jg5 b;

    public /* synthetic */ gf5(jg5 jg5Var, byte b) {
        this.a = b;
        this.b = jg5Var;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        byte b = this.a;
        jg5 jg5Var = this.b;
        switch (b) {
            case 0:
                jg5Var.F1.getViewTreeObserver().removeOnPreDrawListener(this);
                jg5Var.P3.h(null);
                bm.Z3(jg5Var.a4);
                jg5Var.b.requestLayout();
                break;
            default:
                jg5Var.F1.getViewTreeObserver().removeOnPreDrawListener(this);
                jg5Var.P3.h(null);
                bm.Z3(jg5Var.a4);
                jg5Var.b.requestLayout();
                break;
        }
        return false;
    }
}
