// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class re8 extends FrameLayout {
    public ke8 a;
    public FrameLayout b;
    public a c;
    public mc9 d;
    public int e;
    public final /* synthetic */ se8 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public re8(se8 se8Var, Context context) {
        super(context);
        this.f = se8Var;
    }

    @Override // android.view.View
    public final void setTranslationX(float f) {
        re8 re8Var;
        super.setTranslationX(f);
        se8 se8Var = this.f;
        re8[] re8VarArr = se8Var.n;
        if (se8Var.s && (re8Var = re8VarArr[0]) == this) {
            se8Var.h.i(Math.abs(re8Var.getTranslationX()) / re8VarArr[0].getMeasuredWidth(), re8VarArr[1].e);
        }
    }
}
