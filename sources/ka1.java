// default package

import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ka1 extends ga1 {
    public final ArrayList f;
    public final /* synthetic */ ua1 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ka1(ua1 ua1Var) {
        super(0);
        this.h = ua1Var;
        this.f = new ArrayList();
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        return true;
    }

    @Override // ga1
    public final void F() {
        ArrayList arrayList = this.f;
        arrayList.clear();
        ArrayList arrayList2 = this.e;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        ua1 ua1Var = this.h;
        if (ua1Var.h != null) {
            for (int i = 0; i < ua1Var.h.b.size(); i++) {
                q91 q91Var = (q91) ua1Var.h.b.get(i);
                na1 na1Var = new na1(1, true);
                na1Var.c = q91Var;
                arrayList2.add(na1Var);
            }
        }
        E(arrayList, arrayList2);
    }

    @Override // to9
    public final void t(pp9 pp9Var, int i) {
        String G;
        if (pp9Var.f == 1) {
            w91 w91Var = (w91) pp9Var.a;
            ArrayList arrayList = this.e;
            q91 q91Var = ((na1) arrayList.get(i)).c;
            ua1 ua1Var = this.h;
            TLObject f2 = ua1Var.e.getMessagesController().f2(q91Var.a);
            q91 q91Var2 = w91Var.a;
            boolean z = q91Var2 != null && q91Var2.a == q91Var.a;
            if (q91Var.a == Long.MAX_VALUE) {
                G = qo6.M0(2131752590, null);
                w91Var.getImageView().getAvatarDrawable().f(14);
                w91Var.getImageView().g(null, w91Var.getImageView().getAvatarDrawable());
            } else {
                vg0 imageView = w91Var.getImageView();
                G = imageView != null ? dm3.G(imageView.getImageReceiver(), imageView.getAvatarDrawable(), f2) : dm3.G(null, null, f2);
            }
            w91Var.a = q91Var;
            w91Var.getImageView().setRoundRadius(an.M(((f2 instanceof TLRPC.Chat) && ((TLRPC.Chat) f2).forum) ? 12.0f : 19.0f));
            String j0 = an.j0(q91Var.c, false, false);
            boolean z2 = i < arrayList.size() - 1;
            TextView textView = w91Var.c;
            textView.setText(p24.m(G, textView.getPaint().getFontMetricsInt(), false, null, 0));
            ip ipVar = w91Var.d;
            ipVar.c(j0, false, true);
            ipVar.setVisibility(0);
            w91Var.f = z2;
            w91Var.setWillNotDraw(!z2);
            w91Var.requestLayout();
            boolean contains = ua1Var.h.l.contains(Long.valueOf(q91Var.a));
            if (w91Var.n == null) {
                if (!contains) {
                    return;
                }
                wk2 wk2Var = new wk2(21, w91Var.b, w91Var.getContext());
                w91Var.n = wk2Var;
                wk2Var.b(-1, ord.X5, ord.e7);
                w91Var.n.setDrawUnchecked(false);
                w91Var.n.setDrawBackgroundAsArc(3);
                w91Var.addView(w91Var.n, tzg.d(24, 24.0f, (qo6.a0 ? 5 : 3) | 48, 38.0f, 25.0f, 38.0f, 0.0f));
            }
            w91Var.n.a(contains, z);
        }
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        return new yn9(i == 1 ? new w91(this.h.getContext(), null) : null);
    }
}
