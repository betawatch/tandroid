// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class f99 extends gh9 {
    public final /* synthetic */ z99 c;

    public f99(z99 z99Var) {
        this.c = z99Var;
    }

    @Override // gh9
    public final int b() {
        return this.c.s;
    }

    @Override // gh9
    public final int d(int i) {
        z99 z99Var = this.c;
        j99 j99Var = (j99) z99Var.n.get(z99Var.f(i));
        return (j99Var.b == null || i != j99Var.d) ? 1 : 0;
    }

    @Override // gh9
    public final void t(ci9 ci9Var, int i) {
        z99 z99Var = this.c;
        j99 j99Var = (j99) z99Var.n.get(z99Var.f(i));
        int i2 = ci9Var.f;
        View view = ci9Var.a;
        if (i2 != 0) {
            ((g99) view).set((TLRPC.Document) j99Var.c.get((i - j99Var.d) - (j99Var.b == null ? 0 : 1)));
            return;
        }
        i99 i99Var = (i99) view;
        String str = j99Var.b;
        int i3 = (z99Var.x || j99Var.a != 2) ? 0 : 1;
        TextView textView = i99Var.b;
        TextView textView2 = i99Var.a;
        textView2.setText(str != null ? str.replace('\n', ' ') : null);
        textView2.setTextColor(i99Var.c.y);
        textView.setVisibility(i3 != 0 ? 0 : 8);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textView2.getLayoutParams();
        int M = nm.M(15.0f) + (i3 != 0 ? nm.M(6.0f) + nm.M(20.0f) + nm.M(12.0f) + ((int) Math.ceil(nu8.e(textView, textView.getPaint()))) : 0);
        if (layoutParams.rightMargin != M) {
            layoutParams.rightMargin = M;
            textView2.setLayoutParams(layoutParams);
        }
    }

    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        View g99Var;
        z99 z99Var = this.c;
        if (i == 0) {
            g99Var = new i99(z99Var, viewGroup.getContext());
            g99Var.setLayoutParams(new oh9(-1, nm.M(44.0f)));
        } else {
            g99Var = new g99(viewGroup.getContext(), z99Var.a);
            g99Var.setLayoutParams(new oh9(-1, -2));
        }
        return new e99(g99Var);
    }
}
