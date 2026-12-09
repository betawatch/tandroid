// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ki3 extends FrameLayout {
    public e a;
    public FrameLayout b;
    public FrameLayout c;
    public hf9 d;
    public t3a e;
    public int f;
    public final /* synthetic */ li3 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ki3(li3 li3Var, Context context) {
        super(context);
        this.h = li3Var;
    }

    @Override // android.view.View
    public final void setTranslationX(float f) {
        ki3 ki3Var;
        super.setTranslationX(f);
        li3 li3Var = this.h;
        ki3[] ki3VarArr = li3Var.f;
        if (li3Var.n && (ki3Var = ki3VarArr[0]) == this) {
            li3Var.e.i(Math.abs(ki3Var.getTranslationX()) / ki3VarArr[0].getMeasuredWidth(), ki3VarArr[1].f);
        }
    }
}
