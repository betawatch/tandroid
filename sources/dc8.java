// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class dc8 extends FrameLayout {
    public wb8 a;
    public FrameLayout b;
    public a c;
    public a89 d;
    public int e;
    public final /* synthetic */ ec8 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dc8(ec8 ec8Var, Context context) {
        super(context);
        this.f = ec8Var;
    }

    @Override // android.view.View
    public final void setTranslationX(float f) {
        dc8 dc8Var;
        super.setTranslationX(f);
        ec8 ec8Var = this.f;
        dc8[] dc8VarArr = ec8Var.n;
        if (ec8Var.s && (dc8Var = dc8VarArr[0]) == this) {
            ec8Var.h.j(Math.abs(dc8Var.getTranslationX()) / dc8VarArr[0].getMeasuredWidth(), dc8VarArr[1].e);
        }
    }
}
