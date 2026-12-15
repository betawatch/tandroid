// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
        cyb cybVar = b32Var.a;
        s55 s55Var = new s55(context);
        s55Var.d = cybVar;
        s55Var.R = true;
        s55Var.U = true;
        TextView textView = s55Var.a;
        textView.setTextSize(1, 11.0f);
        textView.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        s55Var.b(false);
        s55Var.b.setLayoutParams(l3f.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        s55Var.x = gyb.u0(gyb.Ll, cybVar);
        s55Var.s = gyb.u0(gyb.Jl, cybVar);
        s55Var.w = gyb.u0(gyb.Kl, cybVar);
        s55Var.a();
        this.a = s55Var;
        addView(s55Var, l3f.c(-1.0f, -1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(int i, String str, r55 r55Var) {
        this.a.setText(str);
        this.a.setTabAnimation(r55Var);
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
