// default package

import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class n81 extends i81 {
    public final ArrayList f;
    public final /* synthetic */ x81 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n81(x81 x81Var) {
        super(0);
        this.h = x81Var;
        this.f = new ArrayList();
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        return true;
    }

    @Override // i81
    public final void F() {
        ArrayList arrayList = this.f;
        arrayList.clear();
        ArrayList arrayList2 = this.e;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        x81 x81Var = this.h;
        if (x81Var.h != null) {
            for (int i = 0; i < x81Var.h.b.size(); i++) {
                t71 t71Var = (t71) x81Var.h.b.get(i);
                q81 q81Var = new q81(1, true);
                q81Var.c = t71Var;
                arrayList2.add(q81Var);
            }
        }
        E(arrayList, arrayList2);
    }

    @Override // aa9
    public final void t(xa9 xa9Var, int i) {
        String G;
        if (xa9Var.f == 1) {
            y71 y71Var = (y71) xa9Var.a;
            ArrayList arrayList = this.e;
            t71 t71Var = ((q81) arrayList.get(i)).c;
            x81 x81Var = this.h;
            TLObject c2 = x81Var.e.getMessagesController().c2(t71Var.a);
            t71 t71Var2 = y71Var.a;
            boolean z = t71Var2 != null && t71Var2.a == t71Var.a;
            if (t71Var.a == Long.MAX_VALUE) {
                G = nd6.M0(2131752596, null);
                y71Var.getImageView().getAvatarDrawable().f(14);
                y71Var.getImageView().g(null, y71Var.getImageView().getAvatarDrawable());
            } else {
                df0 imageView = y71Var.getImageView();
                G = imageView != null ? fh3.G(imageView.getImageReceiver(), imageView.getAvatarDrawable(), c2) : fh3.G(null, null, c2);
            }
            y71Var.a = t71Var;
            y71Var.getImageView().setRoundRadius(hm.L(((c2 instanceof TLRPC.Chat) && ((TLRPC.Chat) c2).forum) ? 12.0f : 19.0f));
            String i0 = hm.i0(t71Var.c, false, false);
            boolean z2 = i < arrayList.size() - 1;
            TextView textView = y71Var.c;
            textView.setText(uw3.m(G, textView.getPaint().getFontMetricsInt(), false, null, 0));
            jo joVar = y71Var.d;
            joVar.c(i0, false, true);
            joVar.setVisibility(0);
            y71Var.f = z2;
            y71Var.setWillNotDraw(!z2);
            y71Var.requestLayout();
            boolean contains = x81Var.h.l.contains(Long.valueOf(t71Var.a));
            if (y71Var.n == null) {
                if (!contains) {
                    return;
                }
                vh2 vh2Var = new vh2(21, y71Var.b, y71Var.getContext());
                y71Var.n = vh2Var;
                vh2Var.b(-1, brb.d6, brb.k7);
                y71Var.n.setDrawUnchecked(false);
                y71Var.n.setDrawBackgroundAsArc(3);
                y71Var.addView(y71Var.n, dve.d(24, 24.0f, (nd6.a0 ? 5 : 3) | 48, 38.0f, 25.0f, 38.0f, 0.0f));
            }
            y71Var.n.a(contains, z);
        }
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        return new e99(i == 1 ? new y71(this.h.getContext(), null) : null);
    }
}
