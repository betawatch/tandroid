// default package

import android.graphics.Rect;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ou4 implements View.OnLayoutChangeListener {
    public final Rect a = new Rect();
    public final Rect b = new Rect();
    public final /* synthetic */ bv4 c;

    public ou4(bv4 bv4Var) {
        this.c = bv4Var;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        Rect rect = this.a;
        rect.set(i, i2, i3, i4);
        Rect rect2 = this.b;
        rect2.set(i5, i6, i7, i8);
        bv4 bv4Var = this.c;
        zu4 zu4Var = bv4Var.b;
        if (!zu4Var.e() || rect.equals(rect2)) {
            return;
        }
        bv4Var.h = true;
        if (zu4Var.e()) {
            bv4Var.c();
        }
    }
}
