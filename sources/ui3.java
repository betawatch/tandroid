// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class ui3 extends FrameLayout {
    public e a;
    public FrameLayout b;
    public FrameLayout c;
    public bi9 d;
    public r6a e;
    public int f;
    public final /* synthetic */ vi3 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ui3(vi3 vi3Var, Context context) {
        super(context);
        this.h = vi3Var;
    }

    @Override // android.view.View
    public final void setTranslationX(float f) {
        ui3 ui3Var;
        super.setTranslationX(f);
        vi3 vi3Var = this.h;
        ui3[] ui3VarArr = vi3Var.f;
        if (vi3Var.n && (ui3Var = ui3VarArr[0]) == this) {
            vi3Var.e.j(Math.abs(ui3Var.getTranslationX()) / ui3VarArr[0].getMeasuredWidth(), ui3VarArr[1].f);
        }
    }
}
