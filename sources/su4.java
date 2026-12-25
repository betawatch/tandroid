// default package

import android.graphics.Rect;
import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class su4 implements View.OnLayoutChangeListener {
    public final Rect a = new Rect();
    public final Rect b = new Rect();
    public final /* synthetic */ fv4 c;

    public su4(fv4 fv4Var) {
        this.c = fv4Var;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        Rect rect = this.a;
        rect.set(i, i2, i3, i4);
        Rect rect2 = this.b;
        rect2.set(i5, i6, i7, i8);
        fv4 fv4Var = this.c;
        dv4 dv4Var = fv4Var.b;
        if (!dv4Var.e() || rect.equals(rect2)) {
            return;
        }
        fv4Var.h = true;
        if (dv4Var.e()) {
            fv4Var.c();
        }
    }
}
