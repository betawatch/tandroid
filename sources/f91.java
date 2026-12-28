// default package

import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class f91 extends b91 {
    public final ArrayList f;
    public final /* synthetic */ p91 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f91(p91 p91Var) {
        super(0);
        this.h = p91Var;
        this.f = new ArrayList();
    }

    @Override // jf9
    public final boolean D(kg9 kg9Var) {
        return true;
    }

    @Override // b91
    public final void F() {
        ArrayList arrayList = this.f;
        arrayList.clear();
        ArrayList arrayList2 = this.e;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        p91 p91Var = this.h;
        if (p91Var.h != null) {
            for (int i = 0; i < p91Var.h.b.size(); i++) {
                l81 l81Var = (l81) p91Var.h.b.get(i);
                i91 i91Var = new i91(1, true);
                i91Var.c = l81Var;
                arrayList2.add(i91Var);
            }
        }
        E(arrayList, arrayList2);
    }

    @Override // of9
    public final void t(kg9 kg9Var, int i) {
        String G;
        if (kg9Var.f == 1) {
            r81 r81Var = (r81) kg9Var.a;
            ArrayList arrayList = this.e;
            l81 l81Var = ((i91) arrayList.get(i)).c;
            p91 p91Var = this.h;
            TLObject f2 = p91Var.e.getMessagesController().f2(l81Var.a);
            l81 l81Var2 = r81Var.a;
            boolean z = l81Var2 != null && l81Var2.a == l81Var.a;
            if (l81Var.a == Long.MAX_VALUE) {
                G = ki6.M0(2131752590, null);
                r81Var.getImageView().getAvatarDrawable().f(14);
                r81Var.getImageView().g(null, r81Var.getImageView().getAvatarDrawable());
            } else {
                cg0 imageView = r81Var.getImageView();
                G = imageView != null ? fj3.G(imageView.getImageReceiver(), imageView.getAvatarDrawable(), f2) : fj3.G(null, null, f2);
            }
            r81Var.a = l81Var;
            r81Var.getImageView().setRoundRadius(nm.M(((f2 instanceof tub) && ((tub) f2).forum) ? 12.0f : 19.0f));
            String j0 = nm.j0(l81Var.c, false, false);
            boolean z2 = i < arrayList.size() - 1;
            TextView textView = r81Var.c;
            textView.setText(nz3.m(G, textView.getPaint().getFontMetricsInt(), false, null, 0));
            vo voVar = r81Var.d;
            voVar.c(j0, false, true);
            voVar.setVisibility(0);
            r81Var.f = z2;
            r81Var.setWillNotDraw(!z2);
            r81Var.requestLayout();
            boolean contains = p91Var.h.l.contains(Long.valueOf(l81Var.a));
            if (r81Var.n == null) {
                if (!contains) {
                    return;
                }
                ji2 ji2Var = new ji2(21, r81Var.b, r81Var.getContext());
                r81Var.n = ji2Var;
                ji2Var.b(-1, aje.X5, aje.e7);
                r81Var.n.setDrawUnchecked(false);
                r81Var.n.setDrawBackgroundAsArc(3);
                r81Var.addView(r81Var.n, nqh.d(24, 24.0f, (ki6.a0 ? 5 : 3) | 48, 38.0f, 25.0f, 38.0f, 0.0f));
            }
            r81Var.n.a(contains, z);
        }
    }

    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        return new ue9(i == 1 ? new r81(this.h.getContext(), null) : null);
    }
}
