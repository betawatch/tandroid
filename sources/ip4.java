// default package

import android.graphics.Rect;
import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ip4 implements View.OnLayoutChangeListener {
    public final Rect a = new Rect();
    public final Rect b = new Rect();
    public final /* synthetic */ vp4 c;

    public ip4(vp4 vp4Var) {
        this.c = vp4Var;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        Rect rect = this.a;
        rect.set(i, i2, i3, i4);
        Rect rect2 = this.b;
        rect2.set(i5, i6, i7, i8);
        vp4 vp4Var = this.c;
        tp4 tp4Var = vp4Var.b;
        if (!tp4Var.e() || rect.equals(rect2)) {
            return;
        }
        vp4Var.h = true;
        if (tp4Var.e()) {
            vp4Var.c();
        }
    }
}
