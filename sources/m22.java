// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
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
        ule uleVar = w22Var.a;
        h75 h75Var = new h75(context);
        h75Var.d = uleVar;
        h75Var.U = true;
        h75Var.a0 = true;
        TextView textView = h75Var.a;
        textView.setTextSize(1, 11.0f);
        textView.setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
        h75Var.b(false);
        h75Var.b.setLayoutParams(euh.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        h75Var.x = yle.u0(yle.Ll, uleVar);
        h75Var.s = yle.u0(yle.Jl, uleVar);
        h75Var.w = yle.u0(yle.Kl, uleVar);
        h75Var.a();
        this.a = h75Var;
        addView(h75Var, euh.c(-1.0f, -1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(int i, String str, g75 g75Var) {
        this.a.setText(str);
        this.a.setTabAnimation(g75Var);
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
