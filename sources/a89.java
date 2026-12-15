// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class a89 extends jg9 {
    public final /* synthetic */ u89 c;

    public a89(u89 u89Var) {
        this.c = u89Var;
    }

    @Override // jg9
    public final int b() {
        return this.c.s;
    }

    @Override // jg9
    public final int d(int i) {
        u89 u89Var = this.c;
        e89 e89Var = (e89) u89Var.n.get(u89Var.f(i));
        return (e89Var.b == null || i != e89Var.d) ? 1 : 0;
    }

    @Override // jg9
    public final void t(fh9 fh9Var, int i) {
        u89 u89Var = this.c;
        e89 e89Var = (e89) u89Var.n.get(u89Var.f(i));
        int i2 = fh9Var.f;
        View view = fh9Var.a;
        if (i2 != 0) {
            ((b89) view).set((TLRPC.Document) e89Var.c.get((i - e89Var.d) - (e89Var.b == null ? 0 : 1)));
            return;
        }
        d89 d89Var = (d89) view;
        String str = e89Var.b;
        int i3 = (u89Var.x || e89Var.a != 2) ? 0 : 1;
        TextView textView = d89Var.b;
        TextView textView2 = d89Var.a;
        textView2.setText(str != null ? str.replace('\n', ' ') : null);
        textView2.setTextColor(d89Var.c.y);
        textView.setVisibility(i3 != 0 ? 0 : 8);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textView2.getLayoutParams();
        int M = bm.M(15.0f) + (i3 != 0 ? bm.M(6.0f) + bm.M(20.0f) + bm.M(12.0f) + ((int) Math.ceil(textView.getPaint().measureText(textView.getText().toString()))) : 0);
        if (layoutParams.rightMargin != M) {
            layoutParams.rightMargin = M;
            textView2.setLayoutParams(layoutParams);
        }
    }

    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        View b89Var;
        u89 u89Var = this.c;
        if (i == 0) {
            b89Var = new d89(u89Var, viewGroup.getContext());
            b89Var.setLayoutParams(new rg9(-1, bm.M(44.0f)));
        } else {
            b89Var = new b89(viewGroup.getContext(), u89Var.a);
            b89Var.setLayoutParams(new rg9(-1, -2));
        }
        return new z79(b89Var);
    }
}
