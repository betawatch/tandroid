// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class gi8 extends FrameLayout {
    public zh8 a;
    public FrameLayout b;
    public a c;
    public dg9 d;
    public int e;
    public final /* synthetic */ hi8 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gi8(hi8 hi8Var, Context context) {
        super(context);
        this.f = hi8Var;
    }

    @Override // android.view.View
    public final void setTranslationX(float f) {
        gi8 gi8Var;
        super.setTranslationX(f);
        hi8 hi8Var = this.f;
        gi8[] gi8VarArr = hi8Var.n;
        if (hi8Var.s && (gi8Var = gi8VarArr[0]) == this) {
            hi8Var.h.j(Math.abs(gi8Var.getTranslationX()) / gi8VarArr[0].getMeasuredWidth(), gi8VarArr[1].e);
        }
    }
}
