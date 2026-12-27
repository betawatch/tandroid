// default package

import android.graphics.Rect;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class nu4 implements View.OnLayoutChangeListener {
    public final Rect a = new Rect();
    public final Rect b = new Rect();
    public final /* synthetic */ av4 c;

    public nu4(av4 av4Var) {
        this.c = av4Var;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        Rect rect = this.a;
        rect.set(i, i2, i3, i4);
        Rect rect2 = this.b;
        rect2.set(i5, i6, i7, i8);
        av4 av4Var = this.c;
        yu4 yu4Var = av4Var.b;
        if (!yu4Var.e() || rect.equals(rect2)) {
            return;
        }
        av4Var.h = true;
        if (yu4Var.e()) {
            av4Var.c();
        }
    }
}
