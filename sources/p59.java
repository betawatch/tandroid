// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class p59 extends yd9 {
    public final /* synthetic */ j69 c;

    public p59(j69 j69Var) {
        this.c = j69Var;
    }

    @Override // yd9
    public final int b() {
        return this.c.s;
    }

    @Override // yd9
    public final int d(int i) {
        j69 j69Var = this.c;
        t59 t59Var = (t59) j69Var.n.get(j69Var.f(i));
        return (t59Var.b == null || i != t59Var.d) ? 1 : 0;
    }

    @Override // yd9
    public final void t(ue9 ue9Var, int i) {
        j69 j69Var = this.c;
        t59 t59Var = (t59) j69Var.n.get(j69Var.f(i));
        int i2 = ue9Var.f;
        View view = ue9Var.a;
        if (i2 != 0) {
            ((q59) view).set((TLRPC.Document) t59Var.c.get((i - t59Var.d) - (t59Var.b == null ? 0 : 1)));
            return;
        }
        s59 s59Var = (s59) view;
        String str = t59Var.b;
        int i3 = (j69Var.x || t59Var.a != 2) ? 0 : 1;
        TextView textView = s59Var.b;
        TextView textView2 = s59Var.a;
        textView2.setText(str != null ? str.replace('\n', ' ') : null);
        textView2.setTextColor(s59Var.c.y);
        textView.setVisibility(i3 != 0 ? 0 : 8);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textView2.getLayoutParams();
        int M = pl.M(15.0f) + (i3 != 0 ? pl.M(6.0f) + pl.M(20.0f) + pl.M(12.0f) + ((int) Math.ceil(textView.getPaint().measureText(textView.getText().toString()))) : 0);
        if (layoutParams.rightMargin != M) {
            layoutParams.rightMargin = M;
            textView2.setLayoutParams(layoutParams);
        }
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        View q59Var;
        j69 j69Var = this.c;
        if (i == 0) {
            q59Var = new s59(j69Var, viewGroup.getContext());
            q59Var.setLayoutParams(new ge9(-1, pl.M(44.0f)));
        } else {
            q59Var = new q59(viewGroup.getContext(), j69Var.a);
            q59Var.setLayoutParams(new ge9(-1, -2));
        }
        return new o59(q59Var);
    }
}
