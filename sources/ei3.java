// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ei3 extends FrameLayout {
    public e a;
    public FrameLayout b;
    public FrameLayout c;
    public ce9 d;
    public j3a e;
    public int f;
    public final /* synthetic */ fi3 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ei3(fi3 fi3Var, Context context) {
        super(context);
        this.h = fi3Var;
    }

    @Override // android.view.View
    public final void setTranslationX(float f) {
        ei3 ei3Var;
        super.setTranslationX(f);
        fi3 fi3Var = this.h;
        ei3[] ei3VarArr = fi3Var.f;
        if (fi3Var.n && (ei3Var = ei3VarArr[0]) == this) {
            fi3Var.e.i(Math.abs(ei3Var.getTranslationX()) / ei3VarArr[0].getMeasuredWidth(), ei3VarArr[1].f);
        }
    }
}
