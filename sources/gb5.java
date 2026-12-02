// default package

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class gb5 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jc5 b;

    public /* synthetic */ gb5(jc5 jc5Var, byte b) {
        this.a = b;
        this.b = jc5Var;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        byte b = this.a;
        jc5 jc5Var = this.b;
        switch (b) {
            case 0:
                jc5Var.F1.getViewTreeObserver().removeOnPreDrawListener(this);
                jc5Var.P3.h(null);
                gl.W3(jc5Var.a4);
                jc5Var.b.requestLayout();
                break;
            default:
                jc5Var.F1.getViewTreeObserver().removeOnPreDrawListener(this);
                jc5Var.P3.h(null);
                gl.W3(jc5Var.a4);
                jc5Var.b.requestLayout();
                break;
        }
        return false;
    }
}
