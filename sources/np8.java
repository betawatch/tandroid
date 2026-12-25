// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class np8 extends FrameLayout {
    public gp8 a;
    public FrameLayout b;
    public a c;
    public un9 d;
    public int e;
    public final /* synthetic */ op8 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public np8(op8 op8Var, Context context) {
        super(context);
        this.f = op8Var;
    }

    @Override // android.view.View
    public final void setTranslationX(float f) {
        np8 np8Var;
        super.setTranslationX(f);
        op8 op8Var = this.f;
        np8[] np8VarArr = op8Var.n;
        if (op8Var.s && (np8Var = np8VarArr[0]) == this) {
            op8Var.h.j(Math.abs(np8Var.getTranslationX()) / np8VarArr[0].getMeasuredWidth(), np8VarArr[1].e);
        }
    }
}
