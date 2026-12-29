// default package

import android.graphics.Rect;
import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class rq4 implements View.OnLayoutChangeListener {
    public final Rect a = new Rect();
    public final Rect b = new Rect();
    public final /* synthetic */ er4 c;

    public rq4(er4 er4Var) {
        this.c = er4Var;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        Rect rect = this.a;
        rect.set(i, i2, i3, i4);
        Rect rect2 = this.b;
        rect2.set(i5, i6, i7, i8);
        er4 er4Var = this.c;
        cr4 cr4Var = er4Var.b;
        if (!cr4Var.e() || rect.equals(rect2)) {
            return;
        }
        er4Var.h = true;
        if (cr4Var.e()) {
            er4Var.c();
        }
    }
}
