// default package

import android.graphics.Point;
import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class oyc implements View.OnLayoutChangeListener {
    public Boolean a;
    public boolean b;
    public final /* synthetic */ xg8 c;

    public oyc(xg8 xg8Var, View view) {
        this.c = xg8Var;
        h8b h8bVar = new h8b((Object) view, (pt4) h8b.p, 0.0f);
        xg8Var.c = h8bVar;
        h8bVar.m.a(1.0f);
        ((h8b) xg8Var.c).m.b(350.0f);
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        Point point = cn.q;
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
        xg8 xg8Var = this.c;
        ((h8b) xg8Var.c).d();
        if (view.getVisibility() != 0) {
            view.setTranslationY(0.0f);
            return;
        }
        ((h8b) xg8Var.c).m.i = 0.0d;
        view.setTranslationY((i6 - i2) + 0.0f);
        ((h8b) xg8Var.c).h();
    }
}
