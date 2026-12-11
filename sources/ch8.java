// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ch8 extends FrameLayout {
    public vg8 a;
    public FrameLayout b;
    public a c;
    public ye9 d;
    public int e;
    public final /* synthetic */ dh8 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ch8(dh8 dh8Var, Context context) {
        super(context);
        this.f = dh8Var;
    }

    @Override // android.view.View
    public final void setTranslationX(float f) {
        ch8 ch8Var;
        super.setTranslationX(f);
        dh8 dh8Var = this.f;
        ch8[] ch8VarArr = dh8Var.n;
        if (dh8Var.s && (ch8Var = ch8VarArr[0]) == this) {
            dh8Var.h.j(Math.abs(ch8Var.getTranslationX()) / ch8VarArr[0].getMeasuredWidth(), ch8VarArr[1].e);
        }
    }
}
