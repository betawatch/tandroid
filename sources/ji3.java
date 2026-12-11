// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ji3 extends FrameLayout {
    public e a;
    public FrameLayout b;
    public FrameLayout c;
    public ye9 d;
    public k3a e;
    public int f;
    public final /* synthetic */ ki3 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ji3(ki3 ki3Var, Context context) {
        super(context);
        this.h = ki3Var;
    }

    @Override // android.view.View
    public final void setTranslationX(float f) {
        ji3 ji3Var;
        super.setTranslationX(f);
        ki3 ki3Var = this.h;
        ji3[] ji3VarArr = ki3Var.f;
        if (ki3Var.n && (ji3Var = ji3VarArr[0]) == this) {
            ki3Var.e.j(Math.abs(ji3Var.getTranslationX()) / ji3VarArr[0].getMeasuredWidth(), ji3VarArr[1].f);
        }
    }
}
