// default package

import android.graphics.Rect;
import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class tp4 implements View.OnLayoutChangeListener {
    public final Rect a = new Rect();
    public final Rect b = new Rect();
    public final /* synthetic */ gq4 c;

    public tp4(gq4 gq4Var) {
        this.c = gq4Var;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        Rect rect = this.a;
        rect.set(i, i2, i3, i4);
        Rect rect2 = this.b;
        rect2.set(i5, i6, i7, i8);
        gq4 gq4Var = this.c;
        eq4 eq4Var = gq4Var.b;
        if (!eq4Var.e() || rect.equals(rect2)) {
            return;
        }
        gq4Var.h = true;
        if (eq4Var.e()) {
            gq4Var.c();
        }
    }
}
