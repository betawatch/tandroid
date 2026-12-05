// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class m22 extends n22 {
    public byte b;
    public final /* synthetic */ w22 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m22(w22 w22Var, Context context) {
        super(context);
        this.c = w22Var;
        setWillNotDraw(false);
        setFocusable(true);
        hvb hvbVar = w22Var.a;
        n35 n35Var = new n35(context);
        n35Var.d = hvbVar;
        n35Var.R = true;
        n35Var.U = true;
        TextView textView = n35Var.a;
        textView.setTextSize(1, 11.0f);
        textView.setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
        n35Var.b(false);
        n35Var.b.setLayoutParams(j0f.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        n35Var.x = lvb.v0(lvb.Tl, hvbVar);
        n35Var.s = lvb.v0(lvb.Rl, hvbVar);
        n35Var.w = lvb.v0(lvb.Sl, hvbVar);
        n35Var.a();
        this.a = n35Var;
        addView(n35Var, j0f.c(-1.0f, -1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(int i, String str, m35 m35Var) {
        this.a.setText(str);
        this.a.setTabAnimation(m35Var);
        this.b = i;
    }

    public final void b(boolean z) {
        this.a.f(((long) this.b) == this.c.f2, z);
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        b(false);
    }
}
