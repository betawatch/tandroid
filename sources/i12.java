// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class i12 extends j12 {
    public byte b;
    public final /* synthetic */ s12 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i12(s12 s12Var, Context context) {
        super(context);
        this.c = s12Var;
        setWillNotDraw(false);
        setFocusable(true);
        wue wueVar = s12Var.a;
        n45 n45Var = new n45(context);
        n45Var.d = wueVar;
        n45Var.U = true;
        n45Var.a0 = true;
        TextView textView = n45Var.a;
        textView.setTextSize(1, 11.0f);
        textView.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
        n45Var.b(false);
        n45Var.b.setLayoutParams(g2i.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        n45Var.x = ave.u0(ave.Ll, wueVar);
        n45Var.s = ave.u0(ave.Jl, wueVar);
        n45Var.w = ave.u0(ave.Kl, wueVar);
        n45Var.a();
        this.a = n45Var;
        addView(n45Var, g2i.c(-1.0f, -1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(int i, String str, m45 m45Var) {
        this.a.setText(str);
        this.a.setTabAnimation(m45Var);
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
