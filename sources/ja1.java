// default package

import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ja1 extends fa1 {
    public final ArrayList f;
    public final /* synthetic */ ta1 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ja1(ta1 ta1Var) {
        super(0);
        this.h = ta1Var;
        this.f = new ArrayList();
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        return true;
    }

    @Override // fa1
    public final void F() {
        ArrayList arrayList = this.f;
        arrayList.clear();
        ArrayList arrayList2 = this.e;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        ta1 ta1Var = this.h;
        if (ta1Var.h != null) {
            for (int i = 0; i < ta1Var.h.b.size(); i++) {
                p91 p91Var = (p91) ta1Var.h.b.get(i);
                ma1 ma1Var = new ma1(1, true);
                ma1Var.c = p91Var;
                arrayList2.add(ma1Var);
            }
        }
        E(arrayList, arrayList2);
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        String G;
        if (qo9Var.f == 1) {
            v91 v91Var = (v91) qo9Var.a;
            ArrayList arrayList = this.e;
            p91 p91Var = ((ma1) arrayList.get(i)).c;
            ta1 ta1Var = this.h;
            TLObject f2 = ta1Var.e.getMessagesController().f2(p91Var.a);
            p91 p91Var2 = v91Var.a;
            boolean z = p91Var2 != null && p91Var2.a == p91Var.a;
            if (p91Var.a == Long.MAX_VALUE) {
                G = oo6.M0(2131752590, null);
                v91Var.getImageView().getAvatarDrawable().f(14);
                v91Var.getImageView().g(null, v91Var.getImageView().getAvatarDrawable());
            } else {
                vg0 imageView = v91Var.getImageView();
                G = imageView != null ? cm3.G(imageView.getImageReceiver(), imageView.getAvatarDrawable(), f2) : cm3.G(null, null, f2);
            }
            v91Var.a = p91Var;
            v91Var.getImageView().setRoundRadius(an.M(((f2 instanceof TLRPC.Chat) && ((TLRPC.Chat) f2).forum) ? 12.0f : 19.0f));
            String j0 = an.j0(p91Var.c, false, false);
            boolean z2 = i < arrayList.size() - 1;
            TextView textView = v91Var.c;
            textView.setText(o24.m(G, textView.getPaint().getFontMetricsInt(), false, null, 0));
            ip ipVar = v91Var.d;
            ipVar.c(j0, false, true);
            ipVar.setVisibility(0);
            v91Var.f = z2;
            v91Var.setWillNotDraw(!z2);
            v91Var.requestLayout();
            boolean contains = ta1Var.h.l.contains(Long.valueOf(p91Var.a));
            if (v91Var.n == null) {
                if (!contains) {
                    return;
                }
                vk2 vk2Var = new vk2(21, v91Var.b, v91Var.getContext());
                v91Var.n = vk2Var;
                vk2Var.b(-1, fqd.X5, fqd.e7);
                v91Var.n.setDrawUnchecked(false);
                v91Var.n.setDrawBackgroundAsArc(3);
                v91Var.addView(v91Var.n, hyg.d(24, 24.0f, (oo6.a0 ? 5 : 3) | 48, 38.0f, 25.0f, 38.0f, 0.0f));
            }
            v91Var.n.a(contains, z);
        }
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        return new zm9(i == 1 ? new v91(this.h.getContext(), null) : null);
    }
}
