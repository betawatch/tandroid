// default package

import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class oa1 extends ka1 {
    public final ArrayList f;
    public final /* synthetic */ ya1 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oa1(ya1 ya1Var) {
        super(0);
        this.h = ya1Var;
        this.f = new ArrayList();
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        return true;
    }

    @Override // ka1
    public final void F() {
        ArrayList arrayList = this.f;
        arrayList.clear();
        ArrayList arrayList2 = this.e;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        ya1 ya1Var = this.h;
        if (ya1Var.h != null) {
            for (int i = 0; i < ya1Var.h.b.size(); i++) {
                u91 u91Var = (u91) ya1Var.h.b.get(i);
                ra1 ra1Var = new ra1(1, true);
                ra1Var.c = u91Var;
                arrayList2.add(ra1Var);
            }
        }
        E(arrayList, arrayList2);
    }

    @Override // zn9
    public final void t(vo9 vo9Var, int i) {
        String G;
        if (vo9Var.f == 1) {
            aa1 aa1Var = (aa1) vo9Var.a;
            ArrayList arrayList = this.e;
            u91 u91Var = ((ra1) arrayList.get(i)).c;
            ya1 ya1Var = this.h;
            TLObject f2 = ya1Var.e.getMessagesController().f2(u91Var.a);
            u91 u91Var2 = aa1Var.a;
            boolean z = u91Var2 != null && u91Var2.a == u91Var.a;
            if (u91Var.a == Long.MAX_VALUE) {
                G = uo6.M0(2131752590, null);
                aa1Var.getImageView().getAvatarDrawable().f(14);
                aa1Var.getImageView().g(null, aa1Var.getImageView().getAvatarDrawable());
            } else {
                yg0 imageView = aa1Var.getImageView();
                G = imageView != null ? im3.G(imageView.getImageReceiver(), imageView.getAvatarDrawable(), f2) : im3.G(null, null, f2);
            }
            aa1Var.a = u91Var;
            aa1Var.getImageView().setRoundRadius(cn.M(((f2 instanceof TLRPC.Chat) && ((TLRPC.Chat) f2).forum) ? 12.0f : 19.0f));
            String j0 = cn.j0(u91Var.c, false, false);
            boolean z2 = i < arrayList.size() - 1;
            TextView textView = aa1Var.c;
            textView.setText(s24.m(G, textView.getPaint().getFontMetricsInt(), false, null, 0));
            kp kpVar = aa1Var.d;
            kpVar.c(j0, false, true);
            kpVar.setVisibility(0);
            aa1Var.f = z2;
            aa1Var.setWillNotDraw(!z2);
            aa1Var.requestLayout();
            boolean contains = ya1Var.h.l.contains(Long.valueOf(u91Var.a));
            if (aa1Var.n == null) {
                if (!contains) {
                    return;
                }
                dl2 dl2Var = new dl2(21, aa1Var.b, aa1Var.getContext());
                aa1Var.n = dl2Var;
                dl2Var.b(-1, d7c.X5, d7c.e7);
                aa1Var.n.setDrawUnchecked(false);
                aa1Var.n.setDrawBackgroundAsArc(3);
                aa1Var.addView(aa1Var.n, eff.d(24, 24.0f, (uo6.a0 ? 5 : 3) | 48, 38.0f, 25.0f, 38.0f, 0.0f));
            }
            aa1Var.n.a(contains, z);
        }
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        return new en9(i == 1 ? new aa1(this.h.getContext(), null) : null);
    }
}
