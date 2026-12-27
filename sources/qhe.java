// default package

import android.graphics.Point;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class qhe implements View.OnLayoutChangeListener {
    public Boolean a;
    public boolean b;
    public final /* synthetic */ sg8 c;

    public qhe(sg8 sg8Var, View view) {
        this.c = sg8Var;
        a8b a8bVar = new a8b((Object) view, (jt4) a8b.p, 0.0f);
        sg8Var.c = a8bVar;
        a8bVar.m.a(1.0f);
        ((a8b) sg8Var.c).m.b(350.0f);
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        Point point = an.q;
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
        sg8 sg8Var = this.c;
        ((a8b) sg8Var.c).d();
        if (view.getVisibility() != 0) {
            view.setTranslationY(0.0f);
            return;
        }
        ((a8b) sg8Var.c).m.i = 0.0d;
        view.setTranslationY((i6 - i2) + 0.0f);
        ((a8b) sg8Var.c).h();
    }
}
