// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class c89 extends lg9 {
    public final /* synthetic */ w89 c;

    public c89(w89 w89Var) {
        this.c = w89Var;
    }

    @Override // lg9
    public final int b() {
        return this.c.s;
    }

    @Override // lg9
    public final int d(int i) {
        w89 w89Var = this.c;
        g89 g89Var = (g89) w89Var.n.get(w89Var.f(i));
        return (g89Var.b == null || i != g89Var.d) ? 1 : 0;
    }

    @Override // lg9
    public final void t(hh9 hh9Var, int i) {
        w89 w89Var = this.c;
        g89 g89Var = (g89) w89Var.n.get(w89Var.f(i));
        int i2 = hh9Var.f;
        View view = hh9Var.a;
        if (i2 != 0) {
            ((d89) view).set((TLRPC.Document) g89Var.c.get((i - g89Var.d) - (g89Var.b == null ? 0 : 1)));
            return;
        }
        f89 f89Var = (f89) view;
        String str = g89Var.b;
        int i3 = (w89Var.x || g89Var.a != 2) ? 0 : 1;
        TextView textView = f89Var.b;
        TextView textView2 = f89Var.a;
        textView2.setText(str != null ? str.replace('\n', ' ') : null);
        textView2.setTextColor(f89Var.c.y);
        textView.setVisibility(i3 != 0 ? 0 : 8);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textView2.getLayoutParams();
        int M = bm.M(15.0f) + (i3 != 0 ? bm.M(6.0f) + bm.M(20.0f) + bm.M(12.0f) + ((int) Math.ceil(textView.getPaint().measureText(textView.getText().toString()))) : 0);
        if (layoutParams.rightMargin != M) {
            layoutParams.rightMargin = M;
            textView2.setLayoutParams(layoutParams);
        }
    }

    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        View d89Var;
        w89 w89Var = this.c;
        if (i == 0) {
            d89Var = new f89(w89Var, viewGroup.getContext());
            d89Var.setLayoutParams(new tg9(-1, bm.M(44.0f)));
        } else {
            d89Var = new d89(viewGroup.getContext(), w89Var.a);
            d89Var.setLayoutParams(new tg9(-1, -2));
        }
        return new b89(d89Var);
    }
}
