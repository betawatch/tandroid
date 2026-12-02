// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
