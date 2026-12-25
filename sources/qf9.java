// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class qf9 extends zn9 {
    public final /* synthetic */ lg9 c;

    public qf9(lg9 lg9Var) {
        this.c = lg9Var;
    }

    @Override // zn9
    public final int b() {
        return this.c.s;
    }

    @Override // zn9
    public final int d(int i) {
        lg9 lg9Var = this.c;
        uf9 uf9Var = (uf9) lg9Var.n.get(lg9Var.f(i));
        return (uf9Var.b == null || i != uf9Var.d) ? 1 : 0;
    }

    @Override // zn9
    public final void t(vo9 vo9Var, int i) {
        lg9 lg9Var = this.c;
        uf9 uf9Var = (uf9) lg9Var.n.get(lg9Var.f(i));
        int i2 = vo9Var.f;
        View view = vo9Var.a;
        if (i2 != 0) {
            ((rf9) view).set((TLRPC.Document) uf9Var.c.get((i - uf9Var.d) - (uf9Var.b == null ? 0 : 1)));
            return;
        }
        tf9 tf9Var = (tf9) view;
        String str = uf9Var.b;
        int i3 = (lg9Var.x || uf9Var.a != 2) ? 0 : 1;
        TextView textView = tf9Var.b;
        TextView textView2 = tf9Var.a;
        textView2.setText(str != null ? str.replace('\n', ' ') : null);
        textView2.setTextColor(tf9Var.c.y);
        textView.setVisibility(i3 != 0 ? 0 : 8);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textView2.getLayoutParams();
        int M = cn.M(15.0f) + (i3 != 0 ? cn.M(6.0f) + cn.M(20.0f) + cn.M(12.0f) + ((int) Math.ceil(k09.e(textView, textView.getPaint()))) : 0);
        if (layoutParams.rightMargin != M) {
            layoutParams.rightMargin = M;
            textView2.setLayoutParams(layoutParams);
        }
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        View rf9Var;
        lg9 lg9Var = this.c;
        if (i == 0) {
            rf9Var = new tf9(lg9Var, viewGroup.getContext());
            rf9Var.setLayoutParams(new ho9(-1, cn.M(44.0f)));
        } else {
            rf9Var = new rf9(viewGroup.getContext(), lg9Var.a);
            rf9Var.setLayoutParams(new ho9(-1, -2));
        }
        return new pf9(rf9Var);
    }
}
