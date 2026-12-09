// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class f79 extends mf9 {
    public final /* synthetic */ y79 c;

    public f79(y79 y79Var) {
        this.c = y79Var;
    }

    @Override // mf9
    public final int b() {
        return this.c.s;
    }

    @Override // mf9
    public final int d(int i) {
        y79 y79Var = this.c;
        j79 j79Var = (j79) y79Var.n.get(y79Var.f(i));
        return (j79Var.b == null || i != j79Var.d) ? 1 : 0;
    }

    @Override // mf9
    public final void t(ig9 ig9Var, int i) {
        y79 y79Var = this.c;
        j79 j79Var = (j79) y79Var.n.get(y79Var.f(i));
        int i2 = ig9Var.f;
        View view = ig9Var.a;
        if (i2 != 0) {
            ((g79) view).set((TLRPC.Document) j79Var.c.get((i - j79Var.d) - (j79Var.b == null ? 0 : 1)));
            return;
        }
        i79 i79Var = (i79) view;
        String str = j79Var.b;
        int i3 = (y79Var.x || j79Var.a != 2) ? 0 : 1;
        TextView textView = i79Var.b;
        TextView textView2 = i79Var.a;
        textView2.setText(str != null ? str.replace('\n', ' ') : null);
        textView2.setTextColor(i79Var.c.y);
        textView.setVisibility(i3 != 0 ? 0 : 8);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textView2.getLayoutParams();
        int M = bm.M(15.0f) + (i3 != 0 ? bm.M(6.0f) + bm.M(20.0f) + bm.M(12.0f) + ((int) Math.ceil(textView.getPaint().measureText(textView.getText().toString()))) : 0);
        if (layoutParams.rightMargin != M) {
            layoutParams.rightMargin = M;
            textView2.setLayoutParams(layoutParams);
        }
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        View g79Var;
        y79 y79Var = this.c;
        if (i == 0) {
            g79Var = new i79(y79Var, viewGroup.getContext());
            g79Var.setLayoutParams(new uf9(-1, bm.M(44.0f)));
        } else {
            g79Var = new g79(viewGroup.getContext(), y79Var.a);
            g79Var.setLayoutParams(new uf9(-1, -2));
        }
        return new e79(g79Var);
    }
}
