// default package

import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class l81 extends h81 {
    public final ArrayList f;
    public final /* synthetic */ v81 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l81(v81 v81Var) {
        super(0);
        this.h = v81Var;
        this.f = new ArrayList();
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        return true;
    }

    @Override // h81
    public final void F() {
        ArrayList arrayList = this.f;
        arrayList.clear();
        ArrayList arrayList2 = this.e;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        v81 v81Var = this.h;
        if (v81Var.h != null) {
            for (int i = 0; i < v81Var.h.b.size(); i++) {
                s71 s71Var = (s71) v81Var.h.b.get(i);
                o81 o81Var = new o81(1, true);
                o81Var.c = s71Var;
                arrayList2.add(o81Var);
            }
        }
        E(arrayList, arrayList2);
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        String G;
        if (pd9Var.f == 1) {
            x71 x71Var = (x71) pd9Var.a;
            ArrayList arrayList = this.e;
            s71 s71Var = ((o81) arrayList.get(i)).c;
            v81 v81Var = this.h;
            TLObject b2 = v81Var.e.getMessagesController().b2(s71Var.a);
            s71 s71Var2 = x71Var.a;
            boolean z = s71Var2 != null && s71Var2.a == s71Var.a;
            if (s71Var.a == Long.MAX_VALUE) {
                G = qf6.M0(2131752620, null);
                x71Var.getImageView().getAvatarDrawable().f(14);
                x71Var.getImageView().g(null, x71Var.getImageView().getAvatarDrawable());
            } else {
                bf0 imageView = x71Var.getImageView();
                G = imageView != null ? vh3.G(imageView.getImageReceiver(), imageView.getAvatarDrawable(), b2) : vh3.G(null, null, b2);
            }
            x71Var.a = s71Var;
            x71Var.getImageView().setRoundRadius(pl.M(((b2 instanceof TLRPC.Chat) && ((TLRPC.Chat) b2).forum) ? 12.0f : 19.0f));
            String j0 = pl.j0(s71Var.c, false, false);
            boolean z2 = i < arrayList.size() - 1;
            TextView textView = x71Var.c;
            textView.setText(tx3.m(G, textView.getPaint().getFontMetricsInt(), false, null, 0));
            vn vnVar = x71Var.d;
            vnVar.c(j0, false, true);
            vnVar.setVisibility(0);
            x71Var.f = z2;
            x71Var.setWillNotDraw(!z2);
            x71Var.requestLayout();
            boolean contains = v81Var.h.l.contains(Long.valueOf(s71Var.a));
            if (x71Var.n == null) {
                if (!contains) {
                    return;
                }
                ei2 ei2Var = new ei2(21, x71Var.b, x71Var.getContext());
                x71Var.n = ei2Var;
                ei2Var.b(-1, wtb.d6, wtb.k7);
                x71Var.n.setDrawUnchecked(false);
                x71Var.n.setDrawBackgroundAsArc(3);
                x71Var.addView(x71Var.n, sye.d(24, 24.0f, (qf6.a0 ? 5 : 3) | 48, 38.0f, 25.0f, 38.0f, 0.0f));
            }
            x71Var.n.a(contains, z);
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        return new wb9(i == 1 ? new x71(this.h.getContext(), null) : null);
    }
}
