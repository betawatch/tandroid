// default package

import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class u81 extends q81 {
    public final ArrayList f;
    public final /* synthetic */ e91 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u81(e91 e91Var) {
        super(0);
        this.h = e91Var;
        this.f = new ArrayList();
    }

    @Override // qb9
    public final boolean D(rc9 rc9Var) {
        return true;
    }

    @Override // q81
    public final void F() {
        ArrayList arrayList = this.f;
        arrayList.clear();
        ArrayList arrayList2 = this.e;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        e91 e91Var = this.h;
        if (e91Var.h != null) {
            for (int i = 0; i < e91Var.h.b.size(); i++) {
                a81 a81Var = (a81) e91Var.h.b.get(i);
                x81 x81Var = new x81(1, true);
                x81Var.c = a81Var;
                arrayList2.add(x81Var);
            }
        }
        E(arrayList, arrayList2);
    }

    @Override // vb9
    public final void t(rc9 rc9Var, int i) {
        String G;
        if (rc9Var.f == 1) {
            g81 g81Var = (g81) rc9Var.a;
            ArrayList arrayList = this.e;
            a81 a81Var = ((x81) arrayList.get(i)).c;
            e91 e91Var = this.h;
            TLObject f2 = e91Var.e.getMessagesController().f2(a81Var.a);
            a81 a81Var2 = g81Var.a;
            boolean z = a81Var2 != null && a81Var2.a == a81Var.a;
            if (a81Var.a == Long.MAX_VALUE) {
                G = rf6.M0(2131752590, null);
                g81Var.getImageView().getAvatarDrawable().f(14);
                g81Var.getImageView().g(null, g81Var.getImageView().getAvatarDrawable());
            } else {
                wf0 imageView = g81Var.getImageView();
                G = imageView != null ? nth.G(imageView.getImageReceiver(), imageView.getAvatarDrawable(), f2) : nth.G(null, null, f2);
            }
            g81Var.a = a81Var;
            g81Var.getImageView().setRoundRadius(pm.M(((f2 instanceof iqb) && ((iqb) f2).forum) ? 12.0f : 19.0f));
            String j0 = pm.j0(a81Var.c, false, false);
            boolean z2 = i < arrayList.size() - 1;
            TextView textView = g81Var.c;
            textView.setText(wx3.m(G, textView.getPaint().getFontMetricsInt(), false, null, 0));
            xo xoVar = g81Var.d;
            xoVar.c(j0, false, true);
            xoVar.setVisibility(0);
            g81Var.f = z2;
            g81Var.setWillNotDraw(!z2);
            g81Var.requestLayout();
            boolean contains = e91Var.h.l.contains(Long.valueOf(a81Var.a));
            if (g81Var.n == null) {
                if (!contains) {
                    return;
                }
                xg2 xg2Var = new xg2(21, g81Var.b, g81Var.getContext());
                g81Var.n = xg2Var;
                xg2Var.b(-1, ave.X5, ave.e7);
                g81Var.n.setDrawUnchecked(false);
                g81Var.n.setDrawBackgroundAsArc(3);
                g81Var.addView(g81Var.n, g2i.d(24, 24.0f, (rf6.a0 ? 5 : 3) | 48, 38.0f, 25.0f, 38.0f, 0.0f));
            }
            g81Var.n.a(contains, z);
        }
    }

    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        return new bb9(i == 1 ? new g81(this.h.getContext(), null) : null);
    }
}
