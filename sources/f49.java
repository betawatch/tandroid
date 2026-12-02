// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class f49 extends sc9 {
    public final /* synthetic */ a59 c;

    public f49(a59 a59Var) {
        this.c = a59Var;
    }

    @Override // sc9
    public final int b() {
        return this.c.s;
    }

    @Override // sc9
    public final int d(int i) {
        a59 a59Var = this.c;
        j49 j49Var = (j49) a59Var.n.get(a59Var.f(i));
        return (j49Var.b == null || i != j49Var.d) ? 1 : 0;
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        a59 a59Var = this.c;
        j49 j49Var = (j49) a59Var.n.get(a59Var.f(i));
        int i2 = pd9Var.f;
        View view = pd9Var.a;
        if (i2 != 0) {
            ((g49) view).set((TLRPC.Document) j49Var.c.get((i - j49Var.d) - (j49Var.b == null ? 0 : 1)));
            return;
        }
        i49 i49Var = (i49) view;
        String str = j49Var.b;
        int i3 = (a59Var.x || j49Var.a != 2) ? 0 : 1;
        TextView textView = i49Var.b;
        TextView textView2 = i49Var.a;
        textView2.setText(str != null ? str.replace('\n', ' ') : null);
        textView2.setTextColor(i49Var.c.y);
        textView.setVisibility(i3 != 0 ? 0 : 8);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textView2.getLayoutParams();
        int M = ol.M(15.0f) + (i3 != 0 ? ol.M(6.0f) + ol.M(20.0f) + ol.M(12.0f) + ((int) Math.ceil(textView.getPaint().measureText(textView.getText().toString()))) : 0);
        if (layoutParams.rightMargin != M) {
            layoutParams.rightMargin = M;
            textView2.setLayoutParams(layoutParams);
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        View g49Var;
        a59 a59Var = this.c;
        if (i == 0) {
            g49Var = new i49(a59Var, viewGroup.getContext());
            g49Var.setLayoutParams(new bd9(-1, ol.M(44.0f)));
        } else {
            g49Var = new g49(viewGroup.getContext(), a59Var.a);
            g49Var.setLayoutParams(new bd9(-1, -2));
        }
        return new e49(g49Var);
    }
}
