// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class v22 extends w22 {
    public byte b;
    public final /* synthetic */ f32 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v22(f32 f32Var, Context context) {
        super(context);
        this.c = f32Var;
        setWillNotDraw(false);
        setFocusable(true);
        iwb iwbVar = f32Var.a;
        y45 y45Var = new y45(context);
        y45Var.d = iwbVar;
        y45Var.R = true;
        y45Var.U = true;
        TextView textView = y45Var.a;
        textView.setTextSize(1, 11.0f);
        textView.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        y45Var.b(false);
        y45Var.b.setLayoutParams(k1f.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        y45Var.x = nwb.w0(nwb.Rl, iwbVar);
        y45Var.s = nwb.w0(nwb.Pl, iwbVar);
        y45Var.w = nwb.w0(nwb.Ql, iwbVar);
        y45Var.a();
        this.a = y45Var;
        addView(y45Var, k1f.c(-1.0f, -1));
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
