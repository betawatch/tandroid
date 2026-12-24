// default package

import android.graphics.Rect;
import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class uu4 implements View.OnLayoutChangeListener {
    public final Rect a = new Rect();
    public final Rect b = new Rect();
    public final /* synthetic */ hv4 c;

    public uu4(hv4 hv4Var) {
        this.c = hv4Var;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        Rect rect = this.a;
        rect.set(i, i2, i3, i4);
        Rect rect2 = this.b;
        rect2.set(i5, i6, i7, i8);
        hv4 hv4Var = this.c;
        fv4 fv4Var = hv4Var.b;
        if (!fv4Var.e() || rect.equals(rect2)) {
            return;
        }
        hv4Var.h = true;
        if (fv4Var.e()) {
            hv4Var.c();
        }
    }
}
