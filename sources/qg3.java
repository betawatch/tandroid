// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class qg3 extends FrameLayout {
    public e a;
    public FrameLayout b;
    public FrameLayout c;
    public a89 d;
    public b78 e;
    public int f;
    public final /* synthetic */ rg3 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qg3(rg3 rg3Var, Context context) {
        super(context);
        this.h = rg3Var;
    }

    @Override // android.view.View
    public final void setTranslationX(float f) {
        qg3 qg3Var;
        super.setTranslationX(f);
        rg3 rg3Var = this.h;
        qg3[] qg3VarArr = rg3Var.f;
        if (rg3Var.n && (qg3Var = qg3VarArr[0]) == this) {
            rg3Var.e.j(Math.abs(qg3Var.getTranslationX()) / qg3VarArr[0].getMeasuredWidth(), qg3VarArr[1].f);
        }
    }
}
