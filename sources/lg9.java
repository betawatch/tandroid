// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class lg9 extends to9 {
    public final /* synthetic */ fh9 c;

    public lg9(fh9 fh9Var) {
        this.c = fh9Var;
    }

    @Override // to9
    public final int b() {
        return this.c.s;
    }

    @Override // to9
    public final int d(int i) {
        fh9 fh9Var = this.c;
        pg9 pg9Var = (pg9) fh9Var.n.get(fh9Var.f(i));
        return (pg9Var.b == null || i != pg9Var.d) ? 1 : 0;
    }

    @Override // to9
    public final void t(pp9 pp9Var, int i) {
        fh9 fh9Var = this.c;
        pg9 pg9Var = (pg9) fh9Var.n.get(fh9Var.f(i));
        int i2 = pp9Var.f;
        View view = pp9Var.a;
        if (i2 != 0) {
            ((mg9) view).set((TLRPC.Document) pg9Var.c.get((i - pg9Var.d) - (pg9Var.b == null ? 0 : 1)));
            return;
        }
        og9 og9Var = (og9) view;
        String str = pg9Var.b;
        int i3 = (fh9Var.x || pg9Var.a != 2) ? 0 : 1;
        TextView textView = og9Var.b;
        TextView textView2 = og9Var.a;
        textView2.setText(str != null ? str.replace('\n', ' ') : null);
        textView2.setTextColor(og9Var.c.y);
        textView.setVisibility(i3 != 0 ? 0 : 8);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textView2.getLayoutParams();
        int M = an.M(15.0f) + (i3 != 0 ? an.M(6.0f) + an.M(20.0f) + an.M(12.0f) + ((int) Math.ceil(g19.e(textView, textView.getPaint()))) : 0);
        if (layoutParams.rightMargin != M) {
            layoutParams.rightMargin = M;
            textView2.setLayoutParams(layoutParams);
        }
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        View mg9Var;
        fh9 fh9Var = this.c;
        if (i == 0) {
            mg9Var = new og9(fh9Var, viewGroup.getContext());
            mg9Var.setLayoutParams(new bp9(-1, an.M(44.0f)));
        } else {
            mg9Var = new mg9(viewGroup.getContext(), fh9Var.a);
            mg9Var.setLayoutParams(new bp9(-1, -2));
        }
        return new kg9(mg9Var);
    }
}
