// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class l19 extends aa9 {
    public final /* synthetic */ g29 c;

    public l19(g29 g29Var) {
        this.c = g29Var;
    }

    @Override // aa9
    public final int b() {
        return this.c.s;
    }

    @Override // aa9
    public final int d(int i) {
        g29 g29Var = this.c;
        p19 p19Var = (p19) g29Var.n.get(g29Var.f(i));
        return (p19Var.b == null || i != p19Var.d) ? 1 : 0;
    }

    @Override // aa9
    public final void t(xa9 xa9Var, int i) {
        g29 g29Var = this.c;
        p19 p19Var = (p19) g29Var.n.get(g29Var.f(i));
        int i2 = xa9Var.f;
        View view = xa9Var.a;
        if (i2 != 0) {
            ((m19) view).set((TLRPC.Document) p19Var.c.get((i - p19Var.d) - (p19Var.b == null ? 0 : 1)));
            return;
        }
        o19 o19Var = (o19) view;
        String str = p19Var.b;
        int i3 = (g29Var.x || p19Var.a != 2) ? 0 : 1;
        TextView textView = o19Var.b;
        TextView textView2 = o19Var.a;
        textView2.setText(str != null ? str.replace('\n', ' ') : null);
        textView2.setTextColor(o19Var.c.y);
        textView.setVisibility(i3 != 0 ? 0 : 8);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textView2.getLayoutParams();
        int L = hm.L(15.0f) + (i3 != 0 ? hm.L(6.0f) + hm.L(20.0f) + hm.L(12.0f) + ((int) Math.ceil(textView.getPaint().measureText(textView.getText().toString()))) : 0);
        if (layoutParams.rightMargin != L) {
            layoutParams.rightMargin = L;
            textView2.setLayoutParams(layoutParams);
        }
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        View m19Var;
        g29 g29Var = this.c;
        if (i == 0) {
            m19Var = new o19(g29Var, viewGroup.getContext());
            m19Var.setLayoutParams(new ja9(-1, hm.L(44.0f)));
        } else {
            m19Var = new m19(viewGroup.getContext(), g29Var.a);
            m19Var.setLayoutParams(new ja9(-1, -2));
        }
        return new k19(m19Var);
    }
}
