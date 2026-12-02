// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class be8 extends FrameLayout {
    public ud8 a;
    public FrameLayout b;
    public a c;
    public ub9 d;
    public int e;
    public final /* synthetic */ ce8 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public be8(ce8 ce8Var, Context context) {
        super(context);
        this.f = ce8Var;
    }

    @Override // android.view.View
    public final void setTranslationX(float f) {
        be8 be8Var;
        super.setTranslationX(f);
        ce8 ce8Var = this.f;
        be8[] be8VarArr = ce8Var.n;
        if (ce8Var.s && (be8Var = be8VarArr[0]) == this) {
            ce8Var.h.i(Math.abs(be8Var.getTranslationX()) / be8VarArr[0].getMeasuredWidth(), be8VarArr[1].e);
        }
    }
}
