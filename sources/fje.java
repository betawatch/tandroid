// default package

import android.graphics.Point;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class fje implements View.OnLayoutChangeListener {
    public Boolean a;
    public boolean b;
    public final /* synthetic */ sh8 c;

    public fje(sh8 sh8Var, View view) {
        this.c = sh8Var;
        z8b z8bVar = new z8b((Object) view, (kt4) z8b.p, 0.0f);
        sh8Var.c = z8bVar;
        z8bVar.m.a(1.0f);
        ((z8b) sh8Var.c).m.b(350.0f);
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
        sh8 sh8Var = this.c;
        ((z8b) sh8Var.c).d();
        if (view.getVisibility() != 0) {
            view.setTranslationY(0.0f);
            return;
        }
        ((z8b) sh8Var.c).m.i = 0.0d;
        view.setTranslationY((i6 - i2) + 0.0f);
        ((z8b) sh8Var.c).h();
    }
}
