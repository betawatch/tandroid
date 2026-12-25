// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class mm3 extends FrameLayout {
    public e a;
    public FrameLayout b;
    public FrameLayout c;
    public un9 d;
    public bda e;
    public int f;
    public final /* synthetic */ nm3 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mm3(nm3 nm3Var, Context context) {
        super(context);
        this.h = nm3Var;
    }

    @Override // android.view.View
    public final void setTranslationX(float f) {
        mm3 mm3Var;
        super.setTranslationX(f);
        nm3 nm3Var = this.h;
        mm3[] mm3VarArr = nm3Var.f;
        if (nm3Var.n && (mm3Var = mm3VarArr[0]) == this) {
            nm3Var.e.j(Math.abs(mm3Var.getTranslationX()) / mm3VarArr[0].getMeasuredWidth(), mm3VarArr[1].f);
        }
    }
}
