// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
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
        ewb ewbVar = b32Var.a;
        y45 y45Var = new y45(context);
        y45Var.d = ewbVar;
        y45Var.R = true;
        y45Var.U = true;
        TextView textView = y45Var.a;
        textView.setTextSize(1, 11.0f);
        textView.setPadding(am.M(8.0f), 0, am.M(8.0f), 0);
        y45Var.b(false);
        y45Var.b.setLayoutParams(b1f.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        y45Var.x = jwb.w0(jwb.Rl, ewbVar);
        y45Var.s = jwb.w0(jwb.Pl, ewbVar);
        y45Var.w = jwb.w0(jwb.Ql, ewbVar);
        y45Var.a();
        this.a = y45Var;
        addView(y45Var, b1f.c(-1.0f, -1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(int i, String str, x45 x45Var) {
        this.a.setText(str);
        this.a.setTabAnimation(x45Var);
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
