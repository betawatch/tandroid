// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class i42 extends j42 {
    public byte b;
    public final /* synthetic */ s42 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i42(s42 s42Var, Context context) {
        super(context);
        this.c = s42Var;
        setWillNotDraw(false);
        setFocusable(true);
        bqd bqdVar = s42Var.a;
        hb5 hb5Var = new hb5(context);
        hb5Var.d = bqdVar;
        hb5Var.U = true;
        hb5Var.a0 = true;
        TextView textView = hb5Var.a;
        textView.setTextSize(1, 11.0f);
        textView.setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
        hb5Var.b(false);
        hb5Var.b.setLayoutParams(hyg.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        hb5Var.x = fqd.u0(fqd.Ll, bqdVar);
        hb5Var.s = fqd.u0(fqd.Jl, bqdVar);
        hb5Var.w = fqd.u0(fqd.Kl, bqdVar);
        hb5Var.a();
        this.a = hb5Var;
        addView(hb5Var, hyg.c(-1.0f, -1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(int i, String str, gb5 gb5Var) {
        this.a.setText(str);
        this.a.setTabAnimation(gb5Var);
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
