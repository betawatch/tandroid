// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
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
        kqb kqbVar = s12Var.J0;
        r05 r05Var = new r05(context);
        r05Var.d = kqbVar;
        r05Var.R = true;
        TextView textView = r05Var.a;
        textView.setTextSize(1, 11.0f);
        textView.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
        r05Var.b(false);
        r05Var.b.setLayoutParams(que.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        r05Var.x = pqb.v0(pqb.Tl, kqbVar);
        r05Var.s = pqb.v0(pqb.Rl, kqbVar);
        r05Var.w = pqb.v0(pqb.Sl, kqbVar);
        r05Var.a();
        this.a = r05Var;
        addView(r05Var, que.c(-1.0f, -1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(int i, String str, q05 q05Var) {
        this.a.setText(str);
        this.a.setTabAnimation(q05Var);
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
