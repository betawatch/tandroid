// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class jh3 extends FrameLayout {
    public e a;
    public FrameLayout b;
    public a c;
    public u99 d;
    public az9 e;
    public int f;
    public final /* synthetic */ kh3 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jh3(kh3 kh3Var, Context context) {
        super(context);
        this.h = kh3Var;
    }

    @Override // android.view.View
    public final void setTranslationX(float f) {
        jh3 jh3Var;
        super.setTranslationX(f);
        kh3 kh3Var = this.h;
        jh3[] jh3VarArr = kh3Var.f;
        if (kh3Var.n && (jh3Var = jh3VarArr[0]) == this) {
            kh3Var.e.i(Math.abs(jh3Var.getTranslationX()) / jh3VarArr[0].getMeasuredWidth(), jh3VarArr[1].f);
        }
    }
}
