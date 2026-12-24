// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class qg9 extends zo9 {
    public final /* synthetic */ kh9 c;

    public qg9(kh9 kh9Var) {
        this.c = kh9Var;
    }

    @Override // zo9
    public final int b() {
        return this.c.s;
    }

    @Override // zo9
    public final int d(int i) {
        kh9 kh9Var = this.c;
        ug9 ug9Var = (ug9) kh9Var.n.get(kh9Var.f(i));
        return (ug9Var.b == null || i != ug9Var.d) ? 1 : 0;
    }

    @Override // zo9
    public final void t(vp9 vp9Var, int i) {
        kh9 kh9Var = this.c;
        ug9 ug9Var = (ug9) kh9Var.n.get(kh9Var.f(i));
        int i2 = vp9Var.f;
        View view = vp9Var.a;
        if (i2 != 0) {
            ((rg9) view).set((TLRPC.Document) ug9Var.c.get((i - ug9Var.d) - (ug9Var.b == null ? 0 : 1)));
            return;
        }
        tg9 tg9Var = (tg9) view;
        String str = ug9Var.b;
        int i3 = (kh9Var.x || ug9Var.a != 2) ? 0 : 1;
        TextView textView = tg9Var.b;
        TextView textView2 = tg9Var.a;
        textView2.setText(str != null ? str.replace('\n', ' ') : null);
        textView2.setTextColor(tg9Var.c.y);
        textView.setVisibility(i3 != 0 ? 0 : 8);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textView2.getLayoutParams();
        int M = cn.M(15.0f) + (i3 != 0 ? cn.M(6.0f) + cn.M(20.0f) + cn.M(12.0f) + ((int) Math.ceil(j19.e(textView, textView.getPaint()))) : 0);
        if (layoutParams.rightMargin != M) {
            layoutParams.rightMargin = M;
            textView2.setLayoutParams(layoutParams);
        }
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        View rg9Var;
        kh9 kh9Var = this.c;
        if (i == 0) {
            rg9Var = new tg9(kh9Var, viewGroup.getContext());
            rg9Var.setLayoutParams(new hp9(-1, cn.M(44.0f)));
        } else {
            rg9Var = new rg9(viewGroup.getContext(), kh9Var.a);
            rg9Var.setLayoutParams(new hp9(-1, -2));
        }
        return new pg9(rg9Var);
    }
}
