// default package

import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class qa1 extends ma1 {
    public final ArrayList f;
    public final /* synthetic */ ab1 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qa1(ab1 ab1Var) {
        super(0);
        this.h = ab1Var;
        this.f = new ArrayList();
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        return true;
    }

    @Override // ma1
    public final void F() {
        ArrayList arrayList = this.f;
        arrayList.clear();
        ArrayList arrayList2 = this.e;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        ab1 ab1Var = this.h;
        if (ab1Var.h != null) {
            for (int i = 0; i < ab1Var.h.b.size(); i++) {
                w91 w91Var = (w91) ab1Var.h.b.get(i);
                ta1 ta1Var = new ta1(1, true);
                ta1Var.c = w91Var;
                arrayList2.add(ta1Var);
            }
        }
        E(arrayList, arrayList2);
    }

    @Override // zo9
    public final void t(vp9 vp9Var, int i) {
        String G;
        if (vp9Var.f == 1) {
            ca1 ca1Var = (ca1) vp9Var.a;
            ArrayList arrayList = this.e;
            w91 w91Var = ((ta1) arrayList.get(i)).c;
            ab1 ab1Var = this.h;
            TLObject e2 = ab1Var.e.getMessagesController().e2(w91Var.a);
            w91 w91Var2 = ca1Var.a;
            boolean z = w91Var2 != null && w91Var2.a == w91Var.a;
            if (w91Var.a == Long.MAX_VALUE) {
                G = xo6.M0(2131752590, null);
                ca1Var.getImageView().getAvatarDrawable().f(14);
                ca1Var.getImageView().g(null, ca1Var.getImageView().getAvatarDrawable());
            } else {
                yg0 imageView = ca1Var.getImageView();
                G = imageView != null ? km3.G(imageView.getImageReceiver(), imageView.getAvatarDrawable(), e2) : km3.G(null, null, e2);
            }
            ca1Var.a = w91Var;
            ca1Var.getImageView().setRoundRadius(cn.M(((e2 instanceof TLRPC.Chat) && ((TLRPC.Chat) e2).forum) ? 12.0f : 19.0f));
            String j0 = cn.j0(w91Var.c, false, false);
            boolean z2 = i < arrayList.size() - 1;
            TextView textView = ca1Var.c;
            textView.setText(u24.m(G, textView.getPaint().getFontMetricsInt(), false, null, 0));
            kp kpVar = ca1Var.d;
            kpVar.c(j0, false, true);
            kpVar.setVisibility(0);
            ca1Var.f = z2;
            ca1Var.setWillNotDraw(!z2);
            ca1Var.requestLayout();
            boolean contains = ab1Var.h.l.contains(Long.valueOf(w91Var.a));
            if (ca1Var.n == null) {
                if (!contains) {
                    return;
                }
                fl2 fl2Var = new fl2(21, ca1Var.b, ca1Var.getContext());
                ca1Var.n = fl2Var;
                fl2Var.b(-1, l8c.X5, l8c.e7);
                ca1Var.n.setDrawUnchecked(false);
                ca1Var.n.setDrawBackgroundAsArc(3);
                ca1Var.addView(ca1Var.n, mgf.d(24, 24.0f, (xo6.a0 ? 5 : 3) | 48, 38.0f, 25.0f, 38.0f, 0.0f));
            }
            ca1Var.n.a(contains, z);
        }
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        return new eo9(i == 1 ? new ca1(this.h.getContext(), null) : null);
    }
}
