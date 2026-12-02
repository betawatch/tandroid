// default package

import android.graphics.Point;
import android.view.View;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class ckc implements View.OnLayoutChangeListener {
    public Boolean a;
    public boolean b;
    public final /* synthetic */ ys9 c;

    public ckc(ys9 ys9Var, View view) {
        this.c = ys9Var;
        nva nvaVar = new nva((Object) view, (nn4) nva.p, 0.0f);
        ys9Var.c = nvaVar;
        nvaVar.m.a(1.0f);
        ((nva) ys9Var.c).m.b(350.0f);
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        Point point = ol.q;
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
        ys9 ys9Var = this.c;
        ((nva) ys9Var.c).d();
        if (view.getVisibility() != 0) {
            view.setTranslationY(0.0f);
            return;
        }
        ((nva) ys9Var.c).m.i = 0.0d;
        view.setTranslationY((i6 - i2) + 0.0f);
        ((nva) ys9Var.c).h();
    }
}
