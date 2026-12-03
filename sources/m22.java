// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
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
        rtb rtbVar = w22Var.a;
        d35 d35Var = new d35(context);
        d35Var.d = rtbVar;
        d35Var.R = true;
        d35Var.U = true;
        TextView textView = d35Var.a;
        textView.setTextSize(1, 11.0f);
        textView.setPadding(ol.M(8.0f), 0, ol.M(8.0f), 0);
        d35Var.b(false);
        d35Var.b.setLayoutParams(sye.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        d35Var.x = wtb.v0(wtb.Tl, rtbVar);
        d35Var.s = wtb.v0(wtb.Rl, rtbVar);
        d35Var.w = wtb.v0(wtb.Sl, rtbVar);
        d35Var.a();
        this.a = d35Var;
        addView(d35Var, sye.c(-1.0f, -1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(int i, String str, c35 c35Var) {
        this.a.setText(str);
        this.a.setTabAnimation(c35Var);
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
