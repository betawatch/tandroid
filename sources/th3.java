// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class th3 extends FrameLayout {
    public e a;
    public FrameLayout b;
    public FrameLayout c;
    public rb9 d;
    public u98 e;
    public int f;
    public final /* synthetic */ uh3 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public th3(uh3 uh3Var, Context context) {
        super(context);
        this.h = uh3Var;
    }

    @Override // android.view.View
    public final void setTranslationX(float f) {
        th3 th3Var;
        super.setTranslationX(f);
        uh3 uh3Var = this.h;
        th3[] th3VarArr = uh3Var.f;
        if (uh3Var.n && (th3Var = th3VarArr[0]) == this) {
            uh3Var.e.j(Math.abs(th3Var.getTranslationX()) / th3VarArr[0].getMeasuredWidth(), th3VarArr[1].f);
        }
    }
}
