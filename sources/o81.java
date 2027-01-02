// default package

import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class o81 extends k81 {
    public final ArrayList f;
    public final /* synthetic */ y81 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o81(y81 y81Var) {
        super(0);
        this.h = y81Var;
        this.f = new ArrayList();
    }

    @Override // z79
    public final boolean D(z89 z89Var) {
        return true;
    }

    @Override // k81
    public final void F() {
        ArrayList arrayList = this.f;
        arrayList.clear();
        ArrayList arrayList2 = this.e;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        y81 y81Var = this.h;
        if (y81Var.h != null) {
            for (int i = 0; i < y81Var.h.b.size(); i++) {
                u71 u71Var = (u71) y81Var.h.b.get(i);
                r81 r81Var = new r81(1, true);
                r81Var.c = u71Var;
                arrayList2.add(r81Var);
            }
        }
        E(arrayList, arrayList2);
    }

    @Override // d89
    public final void t(z89 z89Var, int i) {
        String G;
        if (z89Var.f == 1) {
            a81 a81Var = (a81) z89Var.a;
            ArrayList arrayList = this.e;
            u71 u71Var = ((r81) arrayList.get(i)).c;
            y81 y81Var = this.h;
            TLObject f2 = y81Var.e.getMessagesController().f2(u71Var.a);
            u71 u71Var2 = a81Var.a;
            boolean z = u71Var2 != null && u71Var2.a == u71Var.a;
            if (u71Var.a == Long.MAX_VALUE) {
                G = md6.M0(2131752590, null);
                a81Var.getImageView().getAvatarDrawable().f(14);
                a81Var.getImageView().h(null, a81Var.getImageView().getAvatarDrawable());
            } else {
                vf0 imageView = a81Var.getImageView();
                G = imageView != null ? pth.G(imageView.getImageReceiver(), imageView.getAvatarDrawable(), f2) : pth.G(null, null, f2);
            }
            a81Var.a = u71Var;
            a81Var.getImageView().setRoundRadius(pm.M(((f2 instanceof jlb) && ((jlb) f2).forum) ? 12.0f : 19.0f));
            String j0 = pm.j0(u71Var.c, false, false);
            boolean z2 = i < arrayList.size() - 1;
            TextView textView = a81Var.c;
            textView.setText(lw3.m(G, textView.getPaint().getFontMetricsInt(), false, null, 0));
            xo xoVar = a81Var.d;
            xoVar.c(j0, false, true);
            xoVar.setVisibility(0);
            a81Var.f = z2;
            a81Var.setWillNotDraw(!z2);
            a81Var.requestLayout();
            boolean contains = y81Var.h.l.contains(Long.valueOf(u71Var.a));
            if (a81Var.n == null) {
                if (!contains) {
                    return;
                }
                cg2 cg2Var = new cg2(21, a81Var.b, a81Var.getContext());
                a81Var.n = cg2Var;
                cg2Var.b(-1, eve.X5, eve.e7);
                a81Var.n.setDrawUnchecked(false);
                a81Var.n.setDrawBackgroundAsArc(3);
                a81Var.addView(a81Var.n, f2i.d(24, 24.0f, (md6.a0 ? 5 : 3) | 48, 38.0f, 25.0f, 38.0f, 0.0f));
            }
            a81Var.n.a(contains, z);
        }
    }

    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        return new k79(i == 1 ? new a81(this.h.getContext(), null) : null);
    }
}
