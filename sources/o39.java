// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class o39 extends cc9 {
    public final /* synthetic */ j49 c;

    public o39(j49 j49Var) {
        this.c = j49Var;
    }

    @Override // cc9
    public final int b() {
        return this.c.s;
    }

    @Override // cc9
    public final int d(int i) {
        j49 j49Var = this.c;
        s39 s39Var = (s39) j49Var.n.get(j49Var.f(i));
        return (s39Var.b == null || i != s39Var.d) ? 1 : 0;
    }

    @Override // cc9
    public final void t(zc9 zc9Var, int i) {
        j49 j49Var = this.c;
        s39 s39Var = (s39) j49Var.n.get(j49Var.f(i));
        int i2 = zc9Var.f;
        View view = zc9Var.a;
        if (i2 != 0) {
            ((p39) view).set((TLRPC.Document) s39Var.c.get((i - s39Var.d) - (s39Var.b == null ? 0 : 1)));
            return;
        }
        r39 r39Var = (r39) view;
        String str = s39Var.b;
        int i3 = (j49Var.x || s39Var.a != 2) ? 0 : 1;
        TextView textView = r39Var.b;
        TextView textView2 = r39Var.a;
        textView2.setText(str != null ? str.replace('\n', ' ') : null);
        textView2.setTextColor(r39Var.c.y);
        textView.setVisibility(i3 != 0 ? 0 : 8);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textView2.getLayoutParams();
        int M = gl.M(15.0f) + (i3 != 0 ? gl.M(6.0f) + gl.M(20.0f) + gl.M(12.0f) + ((int) Math.ceil(textView.getPaint().measureText(textView.getText().toString()))) : 0);
        if (layoutParams.rightMargin != M) {
            layoutParams.rightMargin = M;
            textView2.setLayoutParams(layoutParams);
        }
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        View p39Var;
        j49 j49Var = this.c;
        if (i == 0) {
            p39Var = new r39(j49Var, viewGroup.getContext());
            p39Var.setLayoutParams(new lc9(-1, gl.M(44.0f)));
        } else {
            p39Var = new p39(viewGroup.getContext(), j49Var.a);
            p39Var.setLayoutParams(new lc9(-1, -2));
        }
        return new n39(p39Var);
    }
}
