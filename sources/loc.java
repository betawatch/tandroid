// default package

import android.graphics.Point;
import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class loc implements View.OnLayoutChangeListener {
    public Boolean a;
    public boolean b;
    public final /* synthetic */ cn9 c;

    public loc(cn9 cn9Var, View view) {
        this.c = cn9Var;
        nza nzaVar = new nza((Object) view, (to4) nza.p, 0.0f);
        cn9Var.c = nzaVar;
        nzaVar.m.a(1.0f);
        ((nza) cn9Var.c).m.b(350.0f);
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        Point point = bm.q;
        boolean z = point.x > point.y;
        Boolean bool = this.a;
        if (bool == null || bool.booleanValue() != z) {
            this.a = Boolean.valueOf(z);
            this.b = true;
        }
        if (i6 == 0 || i6 == i2 || this.b) {
            this.b = false;
            return;
        }
        cn9 cn9Var = this.c;
        ((nza) cn9Var.c).d();
        if (view.getVisibility() != 0) {
            view.setTranslationY(0.0f);
            return;
        }
        ((nza) cn9Var.c).m.i = 0.0d;
        view.setTranslationY((i6 - i2) + 0.0f);
        ((nza) cn9Var.c).h();
    }
}
