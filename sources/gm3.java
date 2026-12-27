// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class gm3 extends FrameLayout {
    public e a;
    public FrameLayout b;
    public FrameLayout c;
    public pn9 d;
    public uca e;
    public int f;
    public final /* synthetic */ hm3 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gm3(hm3 hm3Var, Context context) {
        super(context);
        this.h = hm3Var;
    }

    @Override // android.view.View
    public final void setTranslationX(float f) {
        gm3 gm3Var;
        super.setTranslationX(f);
        hm3 hm3Var = this.h;
        gm3[] gm3VarArr = hm3Var.f;
        if (hm3Var.n && (gm3Var = gm3VarArr[0]) == this) {
            hm3Var.e.j(Math.abs(gm3Var.getTranslationX()) / gm3VarArr[0].getMeasuredWidth(), gm3VarArr[1].f);
        }
    }
}
