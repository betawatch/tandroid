// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class qe8 extends FrameLayout {
    public je8 a;
    public FrameLayout b;
    public a c;
    public lc9 d;
    public int e;
    public final /* synthetic */ re8 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qe8(re8 re8Var, Context context) {
        super(context);
        this.f = re8Var;
    }

    @Override // android.view.View
    public final void setTranslationX(float f) {
        qe8 qe8Var;
        super.setTranslationX(f);
        re8 re8Var = this.f;
        qe8[] qe8VarArr = re8Var.n;
        if (re8Var.s && (qe8Var = qe8VarArr[0]) == this) {
            re8Var.h.i(Math.abs(qe8Var.getTranslationX()) / qe8VarArr[0].getMeasuredWidth(), qe8VarArr[1].e);
        }
    }
}
