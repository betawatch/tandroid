// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class lh8 extends FrameLayout {
    public eh8 a;
    public FrameLayout b;
    public a c;
    public hf9 d;
    public int e;
    public final /* synthetic */ mh8 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lh8(mh8 mh8Var, Context context) {
        super(context);
        this.f = mh8Var;
    }

    @Override // android.view.View
    public final void setTranslationX(float f) {
        lh8 lh8Var;
        super.setTranslationX(f);
        mh8 mh8Var = this.f;
        lh8[] lh8VarArr = mh8Var.n;
        if (mh8Var.s && (lh8Var = lh8VarArr[0]) == this) {
            mh8Var.h.i(Math.abs(lh8Var.getTranslationX()) / lh8VarArr[0].getMeasuredWidth(), lh8VarArr[1].e);
        }
    }
}
