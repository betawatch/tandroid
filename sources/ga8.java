// default package

import android.content.Context;
import android.view.ViewGroup;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ga8 extends gn9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ ia8 d;

    public ga8(ia8 ia8Var, Context context) {
        this.d = ia8Var;
        this.c = context;
    }

    @Override // gn9
    public final void t(co9 co9Var, int i) {
        ha8 ha8Var = (ha8) co9Var.a;
        ViewGroup.LayoutParams layoutParams = ha8Var.getLayoutParams();
        ia8 ia8Var = this.d;
        layoutParams.height = ((ia8Var.getHeight() - ia8Var.getPaddingTop()) - ia8Var.getPaddingBottom()) / 2;
        jm8 jm8Var = ia8Var.m3;
        if (jm8Var != null) {
            ha8Var.a = jm8Var.b(i);
            ha8Var.invalidate();
            ha8Var.b = ia8Var.l3 == i ? 1.0f : 0.0f;
            ha8Var.invalidate();
        }
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        return new lm9(new ha8(this.d, this.c));
    }
}
