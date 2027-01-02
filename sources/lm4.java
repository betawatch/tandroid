// default package

import android.graphics.Rect;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class lm4 implements View.OnLayoutChangeListener {
    public final Rect a = new Rect();
    public final Rect b = new Rect();
    public final /* synthetic */ ym4 c;

    public lm4(ym4 ym4Var) {
        this.c = ym4Var;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        Rect rect = this.a;
        rect.set(i, i2, i3, i4);
        Rect rect2 = this.b;
        rect2.set(i5, i6, i7, i8);
        ym4 ym4Var = this.c;
        wm4 wm4Var = ym4Var.b;
        if (!wm4Var.e() || rect.equals(rect2)) {
            return;
        }
        ym4Var.h = true;
        if (wm4Var.e()) {
            ym4Var.c();
        }
    }
}
