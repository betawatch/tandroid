// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class k29 extends xa9 {
    public final /* synthetic */ f39 c;

    public k29(f39 f39Var) {
        this.c = f39Var;
    }

    @Override // xa9
    public final int b() {
        return this.c.s;
    }

    @Override // xa9
    public final int d(int i) {
        f39 f39Var = this.c;
        o29 o29Var = (o29) f39Var.n.get(f39Var.f(i));
        return (o29Var.b == null || i != o29Var.d) ? 1 : 0;
    }

    @Override // xa9
    public final void t(ub9 ub9Var, int i) {
        f39 f39Var = this.c;
        o29 o29Var = (o29) f39Var.n.get(f39Var.f(i));
        int i2 = ub9Var.f;
        View view = ub9Var.a;
        if (i2 != 0) {
            ((l29) view).set((TLRPC.Document) o29Var.c.get((i - o29Var.d) - (o29Var.b == null ? 0 : 1)));
            return;
        }
        n29 n29Var = (n29) view;
        String str = o29Var.b;
        int i3 = (f39Var.x || o29Var.a != 2) ? 0 : 1;
        TextView textView = n29Var.b;
        TextView textView2 = n29Var.a;
        textView2.setText(str != null ? str.replace('\n', ' ') : null);
        textView2.setTextColor(n29Var.c.y);
        textView.setVisibility(i3 != 0 ? 0 : 8);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textView2.getLayoutParams();
        int M = hl.M(15.0f) + (i3 != 0 ? hl.M(6.0f) + hl.M(20.0f) + hl.M(12.0f) + ((int) Math.ceil(textView.getPaint().measureText(textView.getText().toString()))) : 0);
        if (layoutParams.rightMargin != M) {
            layoutParams.rightMargin = M;
            textView2.setLayoutParams(layoutParams);
        }
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        View l29Var;
        f39 f39Var = this.c;
        if (i == 0) {
            l29Var = new n29(f39Var, viewGroup.getContext());
            l29Var.setLayoutParams(new gb9(-1, hl.M(44.0f)));
        } else {
            l29Var = new l29(viewGroup.getContext(), f39Var.a);
            l29Var.setLayoutParams(new gb9(-1, -2));
        }
        return new j29(l29Var);
    }
}
