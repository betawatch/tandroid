// default package

import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class n71 extends j71 {
    public final ArrayList f;
    public final /* synthetic */ x71 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n71(x71 x71Var) {
        super(0);
        this.h = x71Var;
        this.f = new ArrayList();
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        return true;
    }

    @Override // j71
    public final void F() {
        ArrayList arrayList = this.f;
        arrayList.clear();
        ArrayList arrayList2 = this.e;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        x71 x71Var = this.h;
        if (x71Var.h != null) {
            for (int i = 0; i < x71Var.h.b.size(); i++) {
                u61 u61Var = (u61) x71Var.h.b.get(i);
                q71 q71Var = new q71(1, true);
                q71Var.c = u61Var;
                arrayList2.add(q71Var);
            }
        }
        E(arrayList, arrayList2);
    }

    @Override // r99
    public final void t(na9 na9Var, int i) {
        String G;
        if (na9Var.f == 1) {
            z61 z61Var = (z61) na9Var.a;
            ArrayList arrayList = this.e;
            u61 u61Var = ((q71) arrayList.get(i)).c;
            x71 x71Var = this.h;
            TLObject b2 = x71Var.e.getMessagesController().b2(u61Var.a);
            u61 u61Var2 = z61Var.a;
            boolean z = u61Var2 != null && u61Var2.a == u61Var.a;
            if (u61Var.a == Long.MAX_VALUE) {
                G = sc6.M0(2131752620, null);
                z61Var.getImageView().getAvatarDrawable().f(14);
                z61Var.getImageView().g(null, z61Var.getImageView().getAvatarDrawable());
            } else {
                de0 imageView = z61Var.getImageView();
                G = imageView != null ? fg3.G(imageView.getImageReceiver(), imageView.getAvatarDrawable(), b2) : fg3.G(null, null, b2);
            }
            z61Var.a = u61Var;
            z61Var.getImageView().setRoundRadius(gl.M(((b2 instanceof TLRPC.Chat) && ((TLRPC.Chat) b2).forum) ? 12.0f : 19.0f));
            String j0 = gl.j0(u61Var.c, false, false);
            boolean z2 = i < arrayList.size() - 1;
            TextView textView = z61Var.c;
            textView.setText(yv3.m(G, textView.getPaint().getFontMetricsInt(), false, null, 0));
            hn hnVar = z61Var.d;
            hnVar.c(j0, false, true);
            hnVar.setVisibility(0);
            z61Var.f = z2;
            z61Var.setWillNotDraw(!z2);
            z61Var.requestLayout();
            boolean contains = x71Var.h.l.contains(Long.valueOf(u61Var.a));
            if (z61Var.n == null) {
                if (!contains) {
                    return;
                }
                xg2 xg2Var = new xg2(21, z61Var.b, z61Var.getContext());
                z61Var.n = xg2Var;
                xg2Var.b(-1, pqb.d6, pqb.k7);
                z61Var.n.setDrawUnchecked(false);
                z61Var.n.setDrawBackgroundAsArc(3);
                z61Var.addView(z61Var.n, que.d(24, 24.0f, (sc6.a0 ? 5 : 3) | 48, 38.0f, 25.0f, 38.0f, 0.0f));
            }
            z61Var.n.a(contains, z);
        }
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        return new v89(i == 1 ? new z61(this.h.getContext(), null) : null);
    }
}
