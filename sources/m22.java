// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
        stb stbVar = w22Var.a;
        e35 e35Var = new e35(context);
        e35Var.d = stbVar;
        e35Var.R = true;
        e35Var.U = true;
        TextView textView = e35Var.a;
        textView.setTextSize(1, 11.0f);
        textView.setPadding(ol.M(8.0f), 0, ol.M(8.0f), 0);
        e35Var.b(false);
        e35Var.b.setLayoutParams(tye.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        e35Var.x = xtb.v0(xtb.Tl, stbVar);
        e35Var.s = xtb.v0(xtb.Rl, stbVar);
        e35Var.w = xtb.v0(xtb.Sl, stbVar);
        e35Var.a();
        this.a = e35Var;
        addView(e35Var, tye.c(-1.0f, -1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(int i, String str, d35 d35Var) {
        this.a.setText(str);
        this.a.setTabAnimation(d35Var);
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
