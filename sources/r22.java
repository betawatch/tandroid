// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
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
        nvb nvbVar = b32Var.a;
        t35 t35Var = new t35(context);
        t35Var.d = nvbVar;
        t35Var.R = true;
        t35Var.U = true;
        TextView textView = t35Var.a;
        textView.setTextSize(1, 11.0f);
        textView.setPadding(ul.M(8.0f), 0, ul.M(8.0f), 0);
        t35Var.b(false);
        t35Var.b.setLayoutParams(n0f.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        t35Var.x = svb.w0(svb.Rl, nvbVar);
        t35Var.s = svb.w0(svb.Pl, nvbVar);
        t35Var.w = svb.w0(svb.Ql, nvbVar);
        t35Var.a();
        this.a = t35Var;
        addView(t35Var, n0f.c(-1.0f, -1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(int i, String str, s35 s35Var) {
        this.a.setText(str);
        this.a.setTabAnimation(s35Var);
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
