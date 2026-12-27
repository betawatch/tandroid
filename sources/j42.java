// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class j42 extends k42 {
    public byte b;
    public final /* synthetic */ t42 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j42(t42 t42Var, Context context) {
        super(context);
        this.c = t42Var;
        setWillNotDraw(false);
        setFocusable(true);
        krd krdVar = t42Var.a;
        ib5 ib5Var = new ib5(context);
        ib5Var.d = krdVar;
        ib5Var.U = true;
        ib5Var.a0 = true;
        TextView textView = ib5Var.a;
        textView.setTextSize(1, 11.0f);
        textView.setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
        ib5Var.b(false);
        ib5Var.b.setLayoutParams(tzg.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        ib5Var.x = ord.u0(ord.Ll, krdVar);
        ib5Var.s = ord.u0(ord.Jl, krdVar);
        ib5Var.w = ord.u0(ord.Kl, krdVar);
        ib5Var.a();
        this.a = ib5Var;
        addView(ib5Var, tzg.c(-1.0f, -1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(int i, String str, hb5 hb5Var) {
        this.a.setText(str);
        this.a.setTabAnimation(hb5Var);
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
