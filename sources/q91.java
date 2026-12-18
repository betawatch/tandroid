// default package

import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class q91 extends l91 {
    public final ArrayList f;
    public final /* synthetic */ aa1 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q91(aa1 aa1Var) {
        super(0);
        this.h = aa1Var;
        this.f = new ArrayList();
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        return true;
    }

    @Override // l91
    public final void F() {
        ArrayList arrayList = this.f;
        arrayList.clear();
        ArrayList arrayList2 = this.e;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        aa1 aa1Var = this.h;
        if (aa1Var.h != null) {
            for (int i = 0; i < aa1Var.h.b.size(); i++) {
                w81 w81Var = (w81) aa1Var.h.b.get(i);
                t91 t91Var = new t91(1, true);
                t91Var.c = w81Var;
                arrayList2.add(t91Var);
            }
        }
        E(arrayList, arrayList2);
    }

    @Override // gn9
    public final void t(co9 co9Var, int i) {
        String G;
        if (co9Var.f == 1) {
            b91 b91Var = (b91) co9Var.a;
            ArrayList arrayList = this.e;
            w81 w81Var = ((t91) arrayList.get(i)).c;
            aa1 aa1Var = this.h;
            TLObject b2 = aa1Var.e.getMessagesController().b2(w81Var.a);
            w81 w81Var2 = b91Var.a;
            boolean z = w81Var2 != null && w81Var2.a == w81Var.a;
            if (w81Var.a == Long.MAX_VALUE) {
                G = on6.M0(2131752622, null);
                b91Var.getImageView().getAvatarDrawable().f(14);
                b91Var.getImageView().g(null, b91Var.getImageView().getAvatarDrawable());
            } else {
                xf0 imageView = b91Var.getImageView();
                G = imageView != null ? gl3.G(imageView.getImageReceiver(), imageView.getAvatarDrawable(), b2) : gl3.G(null, null, b2);
            }
            b91Var.a = w81Var;
            b91Var.getImageView().setRoundRadius(cm.M(((b2 instanceof TLRPC.Chat) && ((TLRPC.Chat) b2).forum) ? 12.0f : 19.0f));
            String j0 = cm.j0(w81Var.c, false, false);
            boolean z2 = i < arrayList.size() - 1;
            TextView textView = b91Var.c;
            textView.setText(m14.m(G, textView.getPaint().getFontMetricsInt(), false, null, 0));
            ko koVar = b91Var.d;
            koVar.c(j0, false, true);
            koVar.setVisibility(0);
            b91Var.f = z2;
            b91Var.setWillNotDraw(!z2);
            b91Var.requestLayout();
            boolean contains = aa1Var.h.l.contains(Long.valueOf(w81Var.a));
            if (b91Var.n == null) {
                if (!contains) {
                    return;
                }
                ck2 ck2Var = new ck2(21, b91Var.b, b91Var.getContext());
                b91Var.n = ck2Var;
                ck2Var.b(-1, j6c.X5, j6c.e7);
                b91Var.n.setDrawUnchecked(false);
                b91Var.n.setDrawBackgroundAsArc(3);
                b91Var.addView(b91Var.n, zdf.d(24, 24.0f, (on6.a0 ? 5 : 3) | 48, 38.0f, 25.0f, 38.0f, 0.0f));
            }
            b91Var.n.a(contains, z);
        }
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        return new lm9(i == 1 ? new b91(this.h.getContext(), null) : null);
    }
}
