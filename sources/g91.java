// default package

import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class g91 extends c91 {
    public final ArrayList f;
    public final /* synthetic */ q91 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g91(q91 q91Var) {
        super(0);
        this.h = q91Var;
        this.f = new ArrayList();
    }

    @Override // bh9
    public final boolean D(ci9 ci9Var) {
        return true;
    }

    @Override // c91
    public final void F() {
        ArrayList arrayList = this.f;
        arrayList.clear();
        ArrayList arrayList2 = this.e;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        q91 q91Var = this.h;
        if (q91Var.h != null) {
            for (int i = 0; i < q91Var.h.b.size(); i++) {
                m81 m81Var = (m81) q91Var.h.b.get(i);
                j91 j91Var = new j91(1, true);
                j91Var.c = m81Var;
                arrayList2.add(j91Var);
            }
        }
        E(arrayList, arrayList2);
    }

    @Override // gh9
    public final void t(ci9 ci9Var, int i) {
        String G;
        if (ci9Var.f == 1) {
            s81 s81Var = (s81) ci9Var.a;
            ArrayList arrayList = this.e;
            m81 m81Var = ((j91) arrayList.get(i)).c;
            q91 q91Var = this.h;
            TLObject f2 = q91Var.e.getMessagesController().f2(m81Var.a);
            m81 m81Var2 = s81Var.a;
            boolean z = m81Var2 != null && m81Var2.a == m81Var.a;
            if (m81Var.a == Long.MAX_VALUE) {
                G = fj6.M0(2131752590, null);
                s81Var.getImageView().getAvatarDrawable().f(14);
                s81Var.getImageView().g(null, s81Var.getImageView().getAvatarDrawable());
            } else {
                cg0 imageView = s81Var.getImageView();
                G = imageView != null ? gj3.G(imageView.getImageReceiver(), imageView.getAvatarDrawable(), f2) : gj3.G(null, null, f2);
            }
            s81Var.a = m81Var;
            s81Var.getImageView().setRoundRadius(nm.M(((f2 instanceof bxb) && ((bxb) f2).forum) ? 12.0f : 19.0f));
            String j0 = nm.j0(m81Var.c, false, false);
            boolean z2 = i < arrayList.size() - 1;
            TextView textView = s81Var.c;
            textView.setText(oz3.m(G, textView.getPaint().getFontMetricsInt(), false, null, 0));
            vo voVar = s81Var.d;
            voVar.c(j0, false, true);
            voVar.setVisibility(0);
            s81Var.f = z2;
            s81Var.setWillNotDraw(!z2);
            s81Var.requestLayout();
            boolean contains = q91Var.h.l.contains(Long.valueOf(m81Var.a));
            if (s81Var.n == null) {
                if (!contains) {
                    return;
                }
                ki2 ki2Var = new ki2(21, s81Var.b, s81Var.getContext());
                s81Var.n = ki2Var;
                ki2Var.b(-1, yle.X5, yle.e7);
                s81Var.n.setDrawUnchecked(false);
                s81Var.n.setDrawBackgroundAsArc(3);
                s81Var.addView(s81Var.n, euh.d(24, 24.0f, (fj6.a0 ? 5 : 3) | 48, 38.0f, 25.0f, 38.0f, 0.0f));
            }
            s81Var.n.a(contains, z);
        }
    }

    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        return new mg9(i == 1 ? new s81(this.h.getContext(), null) : null);
    }
}
