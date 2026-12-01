// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class n39 extends bc9 {
    public final /* synthetic */ h49 c;

    public n39(h49 h49Var) {
        this.c = h49Var;
    }

    @Override // bc9
    public final int b() {
        return this.c.s;
    }

    @Override // bc9
    public final int d(int i) {
        h49 h49Var = this.c;
        r39 r39Var = (r39) h49Var.n.get(h49Var.f(i));
        return (r39Var.b == null || i != r39Var.d) ? 1 : 0;
    }

    @Override // bc9
    public final void t(yc9 yc9Var, int i) {
        h49 h49Var = this.c;
        r39 r39Var = (r39) h49Var.n.get(h49Var.f(i));
        int i2 = yc9Var.f;
        View view = yc9Var.a;
        if (i2 != 0) {
            ((o39) view).set((TLRPC.Document) r39Var.c.get((i - r39Var.d) - (r39Var.b == null ? 0 : 1)));
            return;
        }
        q39 q39Var = (q39) view;
        String str = r39Var.b;
        int i3 = (h49Var.x || r39Var.a != 2) ? 0 : 1;
        TextView textView = q39Var.b;
        TextView textView2 = q39Var.a;
        textView2.setText(str != null ? str.replace('\n', ' ') : null);
        textView2.setTextColor(q39Var.c.y);
        textView.setVisibility(i3 != 0 ? 0 : 8);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textView2.getLayoutParams();
        int M = gl.M(15.0f) + (i3 != 0 ? gl.M(6.0f) + gl.M(20.0f) + gl.M(12.0f) + ((int) Math.ceil(textView.getPaint().measureText(textView.getText().toString()))) : 0);
        if (layoutParams.rightMargin != M) {
            layoutParams.rightMargin = M;
            textView2.setLayoutParams(layoutParams);
        }
    }

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        View o39Var;
        h49 h49Var = this.c;
        if (i == 0) {
            o39Var = new q39(h49Var, viewGroup.getContext());
            o39Var.setLayoutParams(new kc9(-1, gl.M(44.0f)));
        } else {
            o39Var = new o39(viewGroup.getContext(), h49Var.a);
            o39Var.setLayoutParams(new kc9(-1, -2));
        }
        return new m39(o39Var);
    }
}
