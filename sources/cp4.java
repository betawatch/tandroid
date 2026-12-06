// default package

import android.graphics.Rect;
import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class cp4 implements View.OnLayoutChangeListener {
    public final Rect a = new Rect();
    public final Rect b = new Rect();
    public final /* synthetic */ pp4 c;

    public cp4(pp4 pp4Var) {
        this.c = pp4Var;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        Rect rect = this.a;
        rect.set(i, i2, i3, i4);
        Rect rect2 = this.b;
        rect2.set(i5, i6, i7, i8);
        pp4 pp4Var = this.c;
        np4 np4Var = pp4Var.b;
        if (!np4Var.e() || rect.equals(rect2)) {
            return;
        }
        pp4Var.h = true;
        if (np4Var.e()) {
            pp4Var.c();
        }
    }
}
