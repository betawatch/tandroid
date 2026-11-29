// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class i22 extends j22 {
    public byte b;
    public final /* synthetic */ o22 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i22(o22 o22Var, Context context) {
        super(context);
        this.c = o22Var;
        setWillNotDraw(false);
        setFocusable(true);
        int i = o22.G4;
        wqb wqbVar = o22Var.J0;
        n15 n15Var = new n15(context);
        n15Var.d = wqbVar;
        n15Var.R = true;
        TextView textView = n15Var.a;
        textView.setTextSize(1, 11.0f);
        textView.setPadding(hm.L(8.0f), 0, hm.L(8.0f), 0);
        n15Var.b(false);
        n15Var.b.setLayoutParams(dve.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        n15Var.x = brb.v0(brb.Tl, wqbVar);
        n15Var.s = brb.v0(brb.Rl, wqbVar);
        n15Var.w = brb.v0(brb.Sl, wqbVar);
        n15Var.a();
        this.a = n15Var;
        addView(n15Var, dve.c(-1.0f, -1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(int i, String str, m15 m15Var) {
        this.a.setText(str);
        this.a.setTabAnimation(m15Var);
        this.b = i;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.f(((long) this.b) == this.c.T2, false);
    }
}
