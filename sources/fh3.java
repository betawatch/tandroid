// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class fh3 extends FrameLayout {
    public e a;
    public FrameLayout b;
    public a c;
    public tb9 d;
    public b1a e;
    public int f;
    public final /* synthetic */ gh3 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fh3(gh3 gh3Var, Context context) {
        super(context);
        this.h = gh3Var;
    }

    @Override // android.view.View
    public final void setTranslationX(float f) {
        fh3 fh3Var;
        super.setTranslationX(f);
        gh3 gh3Var = this.h;
        fh3[] fh3VarArr = gh3Var.f;
        if (gh3Var.n && (fh3Var = fh3VarArr[0]) == this) {
            gh3Var.e.i(Math.abs(fh3Var.getTranslationX()) / fh3VarArr[0].getMeasuredWidth(), fh3VarArr[1].f);
        }
    }
}
