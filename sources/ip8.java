// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ip8 extends FrameLayout {
    public bp8 a;
    public FrameLayout b;
    public a c;
    public pn9 d;
    public int e;
    public final /* synthetic */ jp8 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ip8(jp8 jp8Var, Context context) {
        super(context);
        this.f = jp8Var;
    }

    @Override // android.view.View
    public final void setTranslationX(float f) {
        ip8 ip8Var;
        super.setTranslationX(f);
        jp8 jp8Var = this.f;
        ip8[] ip8VarArr = jp8Var.n;
        if (jp8Var.s && (ip8Var = ip8VarArr[0]) == this) {
            jp8Var.h.j(Math.abs(ip8Var.getTranslationX()) / ip8VarArr[0].getMeasuredWidth(), ip8VarArr[1].e);
        }
    }
}
