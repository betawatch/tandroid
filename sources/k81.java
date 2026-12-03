// default package

import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class k81 extends g81 {
    public final ArrayList f;
    public final /* synthetic */ u81 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k81(u81 u81Var) {
        super(0);
        this.h = u81Var;
        this.f = new ArrayList();
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        return true;
    }

    @Override // g81
    public final void F() {
        ArrayList arrayList = this.f;
        arrayList.clear();
        ArrayList arrayList2 = this.e;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        u81 u81Var = this.h;
        if (u81Var.h != null) {
            for (int i = 0; i < u81Var.h.b.size(); i++) {
                r71 r71Var = (r71) u81Var.h.b.get(i);
                n81 n81Var = new n81(1, true);
                n81Var.c = r71Var;
                arrayList2.add(n81Var);
            }
        }
        E(arrayList, arrayList2);
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        String G;
        if (pd9Var.f == 1) {
            w71 w71Var = (w71) pd9Var.a;
            ArrayList arrayList = this.e;
            r71 r71Var = ((n81) arrayList.get(i)).c;
            u81 u81Var = this.h;
            TLObject b2 = u81Var.e.getMessagesController().b2(r71Var.a);
            r71 r71Var2 = w71Var.a;
            boolean z = r71Var2 != null && r71Var2.a == r71Var.a;
            if (r71Var.a == Long.MAX_VALUE) {
                G = pf6.M0(2131752620, null);
                w71Var.getImageView().getAvatarDrawable().f(14);
                w71Var.getImageView().g(null, w71Var.getImageView().getAvatarDrawable());
            } else {
                af0 imageView = w71Var.getImageView();
                G = imageView != null ? uh3.G(imageView.getImageReceiver(), imageView.getAvatarDrawable(), b2) : uh3.G(null, null, b2);
            }
            w71Var.a = r71Var;
            w71Var.getImageView().setRoundRadius(ol.M(((b2 instanceof TLRPC.Chat) && ((TLRPC.Chat) b2).forum) ? 12.0f : 19.0f));
            String j0 = ol.j0(r71Var.c, false, false);
            boolean z2 = i < arrayList.size() - 1;
            TextView textView = w71Var.c;
            textView.setText(sx3.m(G, textView.getPaint().getFontMetricsInt(), false, null, 0));
            un unVar = w71Var.d;
            unVar.c(j0, false, true);
            unVar.setVisibility(0);
            w71Var.f = z2;
            w71Var.setWillNotDraw(!z2);
            w71Var.requestLayout();
            boolean contains = u81Var.h.l.contains(Long.valueOf(r71Var.a));
            if (w71Var.n == null) {
                if (!contains) {
                    return;
                }
                di2 di2Var = new di2(21, w71Var.b, w71Var.getContext());
                w71Var.n = di2Var;
                di2Var.b(-1, xtb.d6, xtb.k7);
                w71Var.n.setDrawUnchecked(false);
                w71Var.n.setDrawBackgroundAsArc(3);
                w71Var.addView(w71Var.n, tye.d(24, 24.0f, (pf6.a0 ? 5 : 3) | 48, 38.0f, 25.0f, 38.0f, 0.0f));
            }
            w71Var.n.a(contains, z);
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        return new wb9(i == 1 ? new w71(this.h.getContext(), null) : null);
    }
}
