// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class l22 extends m22 {
    public byte b;
    public final /* synthetic */ v22 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l22(v22 v22Var, Context context) {
        super(context);
        this.c = v22Var;
        setWillNotDraw(false);
        setFocusable(true);
        wie wieVar = v22Var.a;
        g75 g75Var = new g75(context);
        g75Var.d = wieVar;
        g75Var.U = true;
        g75Var.a0 = true;
        TextView textView = g75Var.a;
        textView.setTextSize(1, 11.0f);
        textView.setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
        g75Var.b(false);
        g75Var.b.setLayoutParams(nqh.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        g75Var.x = aje.u0(aje.Ll, wieVar);
        g75Var.s = aje.u0(aje.Jl, wieVar);
        g75Var.w = aje.u0(aje.Kl, wieVar);
        g75Var.a();
        this.a = g75Var;
        addView(g75Var, nqh.c(-1.0f, -1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(int i, String str, f75 f75Var) {
        this.a.setText(str);
        this.a.setTabAnimation(f75Var);
        this.b = i;
    }

    public final void b(boolean z) {
        this.a.f(((long) this.b) == this.c.i2, z);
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
