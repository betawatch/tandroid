// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class q42 extends r42 {
    public byte b;
    public final /* synthetic */ a52 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q42(a52 a52Var, Context context) {
        super(context);
        this.c = a52Var;
        setWillNotDraw(false);
        setFocusable(true);
        h8c h8cVar = a52Var.a;
        ob5 ob5Var = new ob5(context);
        ob5Var.d = h8cVar;
        ob5Var.U = true;
        ob5Var.a0 = true;
        TextView textView = ob5Var.a;
        textView.setTextSize(1, 11.0f);
        textView.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
        ob5Var.b(false);
        ob5Var.b.setLayoutParams(mgf.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        ob5Var.x = l8c.u0(l8c.Ll, h8cVar);
        ob5Var.s = l8c.u0(l8c.Jl, h8cVar);
        ob5Var.w = l8c.u0(l8c.Kl, h8cVar);
        ob5Var.a();
        this.a = ob5Var;
        addView(ob5Var, mgf.c(-1.0f, -1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(int i, String str, nb5 nb5Var) {
        this.a.setText(str);
        this.a.setTabAnimation(nb5Var);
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
