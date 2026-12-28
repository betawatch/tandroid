// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class l79 extends of9 {
    public final /* synthetic */ g89 c;

    public l79(g89 g89Var) {
        this.c = g89Var;
    }

    @Override // of9
    public final int b() {
        return this.c.s;
    }

    @Override // of9
    public final int d(int i) {
        g89 g89Var = this.c;
        p79 p79Var = (p79) g89Var.n.get(g89Var.f(i));
        return (p79Var.b == null || i != p79Var.d) ? 1 : 0;
    }

    @Override // of9
    public final void t(kg9 kg9Var, int i) {
        g89 g89Var = this.c;
        p79 p79Var = (p79) g89Var.n.get(g89Var.f(i));
        int i2 = kg9Var.f;
        View view = kg9Var.a;
        if (i2 != 0) {
            ((m79) view).set((TLRPC.Document) p79Var.c.get((i - p79Var.d) - (p79Var.b == null ? 0 : 1)));
            return;
        }
        o79 o79Var = (o79) view;
        String str = p79Var.b;
        int i3 = (g89Var.x || p79Var.a != 2) ? 0 : 1;
        TextView textView = o79Var.b;
        TextView textView2 = o79Var.a;
        textView2.setText(str != null ? str.replace('\n', ' ') : null);
        textView2.setTextColor(o79Var.c.y);
        textView.setVisibility(i3 != 0 ? 0 : 8);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textView2.getLayoutParams();
        int M = nm.M(15.0f) + (i3 != 0 ? nm.M(6.0f) + nm.M(20.0f) + nm.M(12.0f) + ((int) Math.ceil(vs8.e(textView, textView.getPaint()))) : 0);
        if (layoutParams.rightMargin != M) {
            layoutParams.rightMargin = M;
            textView2.setLayoutParams(layoutParams);
        }
    }

    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        View m79Var;
        g89 g89Var = this.c;
        if (i == 0) {
            m79Var = new o79(g89Var, viewGroup.getContext());
            m79Var.setLayoutParams(new wf9(-1, nm.M(44.0f)));
        } else {
            m79Var = new m79(viewGroup.getContext(), g89Var.a);
            m79Var.setLayoutParams(new wf9(-1, -2));
        }
        return new k79(m79Var);
    }
}
