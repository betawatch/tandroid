// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class kj3 extends FrameLayout {
    public e a;
    public FrameLayout b;
    public FrameLayout c;
    public ch9 d;
    public le8 e;
    public int f;
    public final /* synthetic */ lj3 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kj3(lj3 lj3Var, Context context) {
        super(context);
        this.h = lj3Var;
    }

    @Override // android.view.View
    public final void setTranslationX(float f) {
        kj3 kj3Var;
        super.setTranslationX(f);
        lj3 lj3Var = this.h;
        kj3[] kj3VarArr = lj3Var.f;
        if (lj3Var.n && (kj3Var = kj3VarArr[0]) == this) {
            lj3Var.e.j(Math.abs(kj3Var.getTranslationX()) / kj3VarArr[0].getMeasuredWidth(), kj3VarArr[1].f);
        }
    }
}
