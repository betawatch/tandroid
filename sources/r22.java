// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class r22 extends s22 {
    public byte b;
    public final /* synthetic */ b32 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r22(b32 b32Var, Context context) {
        super(context);
        this.c = b32Var;
        setWillNotDraw(false);
        setFocusable(true);
        yxb yxbVar = b32Var.a;
        p55 p55Var = new p55(context);
        p55Var.d = yxbVar;
        p55Var.R = true;
        p55Var.U = true;
        TextView textView = p55Var.a;
        textView.setTextSize(1, 11.0f);
        textView.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        p55Var.b(false);
        p55Var.b.setLayoutParams(h3f.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        p55Var.x = cyb.u0(cyb.Ll, yxbVar);
        p55Var.s = cyb.u0(cyb.Jl, yxbVar);
        p55Var.w = cyb.u0(cyb.Kl, yxbVar);
        p55Var.a();
        this.a = p55Var;
        addView(p55Var, h3f.c(-1.0f, -1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(int i, String str, o55 o55Var) {
        this.a.setText(str);
        this.a.setTabAnimation(o55Var);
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
