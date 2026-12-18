// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class t32 extends u32 {
    public byte b;
    public final /* synthetic */ d42 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t32(d42 d42Var, Context context) {
        super(context);
        this.c = d42Var;
        setWillNotDraw(false);
        setFocusable(true);
        f6c f6cVar = d42Var.a;
        fa5 fa5Var = new fa5(context);
        fa5Var.d = f6cVar;
        fa5Var.U = true;
        fa5Var.a0 = true;
        TextView textView = fa5Var.a;
        textView.setTextSize(1, 11.0f);
        textView.setPadding(cm.M(8.0f), 0, cm.M(8.0f), 0);
        fa5Var.b(false);
        fa5Var.b.setLayoutParams(zdf.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        fa5Var.x = j6c.u0(j6c.Ll, f6cVar);
        fa5Var.s = j6c.u0(j6c.Jl, f6cVar);
        fa5Var.w = j6c.u0(j6c.Kl, f6cVar);
        fa5Var.a();
        this.a = fa5Var;
        addView(fa5Var, zdf.c(-1.0f, -1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(int i, String str, ea5 ea5Var) {
        this.a.setText(str);
        this.a.setTabAnimation(ea5Var);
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
