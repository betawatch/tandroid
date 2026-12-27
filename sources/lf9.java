// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class lf9 extends un9 {
    public final /* synthetic */ gg9 c;

    public lf9(gg9 gg9Var) {
        this.c = gg9Var;
    }

    @Override // un9
    public final int b() {
        return this.c.s;
    }

    @Override // un9
    public final int d(int i) {
        gg9 gg9Var = this.c;
        pf9 pf9Var = (pf9) gg9Var.n.get(gg9Var.f(i));
        return (pf9Var.b == null || i != pf9Var.d) ? 1 : 0;
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        gg9 gg9Var = this.c;
        pf9 pf9Var = (pf9) gg9Var.n.get(gg9Var.f(i));
        int i2 = qo9Var.f;
        View view = qo9Var.a;
        if (i2 != 0) {
            ((mf9) view).set((TLRPC.Document) pf9Var.c.get((i - pf9Var.d) - (pf9Var.b == null ? 0 : 1)));
            return;
        }
        of9 of9Var = (of9) view;
        String str = pf9Var.b;
        int i3 = (gg9Var.x || pf9Var.a != 2) ? 0 : 1;
        TextView textView = of9Var.b;
        TextView textView2 = of9Var.a;
        textView2.setText(str != null ? str.replace('\n', ' ') : null);
        textView2.setTextColor(of9Var.c.y);
        textView.setVisibility(i3 != 0 ? 0 : 8);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textView2.getLayoutParams();
        int M = an.M(15.0f) + (i3 != 0 ? an.M(6.0f) + an.M(20.0f) + an.M(12.0f) + ((int) Math.ceil(g09.e(textView, textView.getPaint()))) : 0);
        if (layoutParams.rightMargin != M) {
            layoutParams.rightMargin = M;
            textView2.setLayoutParams(layoutParams);
        }
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        View mf9Var;
        gg9 gg9Var = this.c;
        if (i == 0) {
            mf9Var = new of9(gg9Var, viewGroup.getContext());
            mf9Var.setLayoutParams(new co9(-1, an.M(44.0f)));
        } else {
            mf9Var = new mf9(viewGroup.getContext(), gg9Var.a);
            mf9Var.setLayoutParams(new co9(-1, -2));
        }
        return new kf9(mf9Var);
    }
}
