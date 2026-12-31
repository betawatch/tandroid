// default package

import android.graphics.Point;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class mlf implements View.OnLayoutChangeListener {
    public Boolean a;
    public boolean b;
    public final /* synthetic */ c27 c;

    public mlf(c27 c27Var, View view) {
        this.c = c27Var;
        ata ataVar = new ata((Object) view, (bn4) ata.p, 0.0f);
        c27Var.c = ataVar;
        ataVar.m.a(1.0f);
        ((ata) c27Var.c).m.b(350.0f);
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        Point point = pm.q;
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
        c27 c27Var = this.c;
        ((ata) c27Var.c).d();
        if (view.getVisibility() != 0) {
            view.setTranslationY(0.0f);
            return;
        }
        ((ata) c27Var.c).m.i = 0.0d;
        view.setTranslationY((i6 - i2) + 0.0f);
        ((ata) c27Var.c).h();
    }
}
