// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class m12 extends n12 {
    public byte b;
    public final /* synthetic */ s12 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m12(s12 s12Var, Context context) {
        super(context);
        this.c = s12Var;
        setWillNotDraw(false);
        setFocusable(true);
        int i = s12.G4;
        trb trbVar = s12Var.J0;
        m15 m15Var = new m15(context);
        m15Var.d = trbVar;
        m15Var.R = true;
        TextView textView = m15Var.a;
        textView.setTextSize(1, 11.0f);
        textView.setPadding(hl.M(8.0f), 0, hl.M(8.0f), 0);
        m15Var.b(false);
        m15Var.b.setLayoutParams(rwe.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        m15Var.x = xrb.v0(xrb.Tl, trbVar);
        m15Var.s = xrb.v0(xrb.Rl, trbVar);
        m15Var.w = xrb.v0(xrb.Sl, trbVar);
        m15Var.a();
        this.a = m15Var;
        addView(m15Var, rwe.c(-1.0f, -1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(int i, String str, l15 l15Var) {
        this.a.setText(str);
        this.a.setTabAnimation(l15Var);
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
