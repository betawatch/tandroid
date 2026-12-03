// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class e49 extends rc9 {
    public final /* synthetic */ z49 c;

    public e49(z49 z49Var) {
        this.c = z49Var;
    }

    @Override // rc9
    public final int b() {
        return this.c.s;
    }

    @Override // rc9
    public final int d(int i) {
        z49 z49Var = this.c;
        i49 i49Var = (i49) z49Var.n.get(z49Var.f(i));
        return (i49Var.b == null || i != i49Var.d) ? 1 : 0;
    }

    @Override // rc9
    public final void t(od9 od9Var, int i) {
        z49 z49Var = this.c;
        i49 i49Var = (i49) z49Var.n.get(z49Var.f(i));
        int i2 = od9Var.f;
        View view = od9Var.a;
        if (i2 != 0) {
            ((f49) view).set((TLRPC.Document) i49Var.c.get((i - i49Var.d) - (i49Var.b == null ? 0 : 1)));
            return;
        }
        h49 h49Var = (h49) view;
        String str = i49Var.b;
        int i3 = (z49Var.x || i49Var.a != 2) ? 0 : 1;
        TextView textView = h49Var.b;
        TextView textView2 = h49Var.a;
        textView2.setText(str != null ? str.replace('\n', ' ') : null);
        textView2.setTextColor(h49Var.c.y);
        textView.setVisibility(i3 != 0 ? 0 : 8);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textView2.getLayoutParams();
        int M = ol.M(15.0f) + (i3 != 0 ? ol.M(6.0f) + ol.M(20.0f) + ol.M(12.0f) + ((int) Math.ceil(textView.getPaint().measureText(textView.getText().toString()))) : 0);
        if (layoutParams.rightMargin != M) {
            layoutParams.rightMargin = M;
            textView2.setLayoutParams(layoutParams);
        }
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        View f49Var;
        z49 z49Var = this.c;
        if (i == 0) {
            f49Var = new h49(z49Var, viewGroup.getContext());
            f49Var.setLayoutParams(new ad9(-1, ol.M(44.0f)));
        } else {
            f49Var = new f49(viewGroup.getContext(), z49Var.a);
            f49Var.setLayoutParams(new ad9(-1, -2));
        }
        return new d49(f49Var);
    }
}
