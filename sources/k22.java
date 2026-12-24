// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class k22 extends l22 {
    public byte b;
    public final /* synthetic */ u22 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k22(u22 u22Var, Context context) {
        super(context);
        this.c = u22Var;
        setWillNotDraw(false);
        setFocusable(true);
        k0c k0cVar = u22Var.a;
        b65 b65Var = new b65(context);
        b65Var.d = k0cVar;
        b65Var.R = true;
        b65Var.U = true;
        TextView textView = b65Var.a;
        textView.setTextSize(1, 11.0f);
        textView.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        b65Var.b(false);
        b65Var.b.setLayoutParams(n6f.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        b65Var.x = p0c.u0(p0c.Ll, k0cVar);
        b65Var.s = p0c.u0(p0c.Jl, k0cVar);
        b65Var.w = p0c.u0(p0c.Kl, k0cVar);
        b65Var.a();
        this.a = b65Var;
        addView(b65Var, n6f.c(-1.0f, -1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(int i, String str, a65 a65Var) {
        this.a.setText(str);
        this.a.setTabAnimation(a65Var);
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
