// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class nq8 extends FrameLayout {
    public gq8 a;
    public FrameLayout b;
    public a c;
    public uo9 d;
    public int e;
    public final /* synthetic */ oq8 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nq8(oq8 oq8Var, Context context) {
        super(context);
        this.f = oq8Var;
    }

    @Override // android.view.View
    public final void setTranslationX(float f) {
        nq8 nq8Var;
        super.setTranslationX(f);
        oq8 oq8Var = this.f;
        nq8[] nq8VarArr = oq8Var.n;
        if (oq8Var.s && (nq8Var = nq8VarArr[0]) == this) {
            oq8Var.h.j(Math.abs(nq8Var.getTranslationX()) / nq8VarArr[0].getMeasuredWidth(), nq8VarArr[1].e);
        }
    }
}
