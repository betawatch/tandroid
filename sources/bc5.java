// default package

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class bc5 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ed5 b;

    public /* synthetic */ bc5(ed5 ed5Var, byte b) {
        this.a = b;
        this.b = ed5Var;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        byte b = this.a;
        ed5 ed5Var = this.b;
        switch (b) {
            case 0:
                ed5Var.F1.getViewTreeObserver().removeOnPreDrawListener(this);
                ed5Var.P3.h(null);
                ol.W3(ed5Var.a4);
                ed5Var.b.requestLayout();
                break;
            default:
                ed5Var.F1.getViewTreeObserver().removeOnPreDrawListener(this);
                ed5Var.P3.h(null);
                ol.W3(ed5Var.a4);
                ed5Var.b.requestLayout();
                break;
        }
        return false;
    }
}
