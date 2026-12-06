// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class gg8 extends FrameLayout {
    public zf8 a;
    public FrameLayout b;
    public a c;
    public ce9 d;
    public int e;
    public final /* synthetic */ hg8 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gg8(hg8 hg8Var, Context context) {
        super(context);
        this.f = hg8Var;
    }

    @Override // android.view.View
    public final void setTranslationX(float f) {
        gg8 gg8Var;
        super.setTranslationX(f);
        hg8 hg8Var = this.f;
        gg8[] gg8VarArr = hg8Var.n;
        if (hg8Var.s && (gg8Var = gg8VarArr[0]) == this) {
            hg8Var.h.i(Math.abs(gg8Var.getTranslationX()) / gg8VarArr[0].getMeasuredWidth(), gg8VarArr[1].e);
        }
    }
}
