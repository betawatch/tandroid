// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
        ayb aybVar = b32Var.a;
        q55 q55Var = new q55(context);
        q55Var.d = aybVar;
        q55Var.R = true;
        q55Var.U = true;
        TextView textView = q55Var.a;
        textView.setTextSize(1, 11.0f);
        textView.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        q55Var.b(false);
        q55Var.b.setLayoutParams(j3f.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        q55Var.x = eyb.u0(eyb.Ll, aybVar);
        q55Var.s = eyb.u0(eyb.Jl, aybVar);
        q55Var.w = eyb.u0(eyb.Kl, aybVar);
        q55Var.a();
        this.a = q55Var;
        addView(q55Var, j3f.c(-1.0f, -1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(int i, String str, p55 p55Var) {
        this.a.setText(str);
        this.a.setTabAnimation(p55Var);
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
