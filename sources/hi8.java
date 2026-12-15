// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class hi8 extends FrameLayout {
    public ai8 a;
    public FrameLayout b;
    public a c;
    public eg9 d;
    public int e;
    public final /* synthetic */ ii8 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hi8(ii8 ii8Var, Context context) {
        super(context);
        this.f = ii8Var;
    }

    @Override // android.view.View
    public final void setTranslationX(float f) {
        hi8 hi8Var;
        super.setTranslationX(f);
        ii8 ii8Var = this.f;
        hi8[] hi8VarArr = ii8Var.n;
        if (ii8Var.s && (hi8Var = hi8VarArr[0]) == this) {
            ii8Var.h.j(Math.abs(hi8Var.getTranslationX()) / hi8VarArr[0].getMeasuredWidth(), hi8VarArr[1].e);
        }
    }
}
