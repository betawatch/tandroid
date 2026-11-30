// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class d19 extends r99 {
    public final /* synthetic */ x19 c;

    public d19(x19 x19Var) {
        this.c = x19Var;
    }

    @Override // r99
    public final int b() {
        return this.c.s;
    }

    @Override // r99
    public final int d(int i) {
        x19 x19Var = this.c;
        h19 h19Var = (h19) x19Var.n.get(x19Var.f(i));
        return (h19Var.b == null || i != h19Var.d) ? 1 : 0;
    }

    @Override // r99
    public final void t(na9 na9Var, int i) {
        x19 x19Var = this.c;
        h19 h19Var = (h19) x19Var.n.get(x19Var.f(i));
        int i2 = na9Var.f;
        View view = na9Var.a;
        if (i2 != 0) {
            ((e19) view).set((TLRPC.Document) h19Var.c.get((i - h19Var.d) - (h19Var.b == null ? 0 : 1)));
            return;
        }
        g19 g19Var = (g19) view;
        String str = h19Var.b;
        int i3 = (x19Var.x || h19Var.a != 2) ? 0 : 1;
        TextView textView = g19Var.b;
        TextView textView2 = g19Var.a;
        textView2.setText(str != null ? str.replace('\n', ' ') : null);
        textView2.setTextColor(g19Var.c.y);
        textView.setVisibility(i3 != 0 ? 0 : 8);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textView2.getLayoutParams();
        int M = gl.M(15.0f) + (i3 != 0 ? gl.M(6.0f) + gl.M(20.0f) + gl.M(12.0f) + ((int) Math.ceil(textView.getPaint().measureText(textView.getText().toString()))) : 0);
        if (layoutParams.rightMargin != M) {
            layoutParams.rightMargin = M;
            textView2.setLayoutParams(layoutParams);
        }
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        View e19Var;
        x19 x19Var = this.c;
        if (i == 0) {
            e19Var = new g19(x19Var, viewGroup.getContext());
            e19Var.setLayoutParams(new z99(-1, gl.M(44.0f)));
        } else {
            e19Var = new e19(viewGroup.getContext(), x19Var.a);
            e19Var.setLayoutParams(new z99(-1, -2));
        }
        return new c19(e19Var);
    }
}
