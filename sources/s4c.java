// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class s4c extends tb9 {
    public final /* synthetic */ u4c c;

    public s4c(u4c u4cVar) {
        this.c = u4cVar;
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        int i = zc9Var.f;
        return i == 3 || i == 2;
    }

    @Override // cc9
    public final int b() {
        u4c u4cVar = this.c;
        if (u4cVar.o0) {
            return 0;
        }
        return u4cVar.n0;
    }

    @Override // cc9
    public final int d(int i) {
        u4c u4cVar = this.c;
        if (i == u4cVar.k0 || i == u4cVar.h0) {
            return 1;
        }
        if (i < u4cVar.i0 || i >= u4cVar.j0) {
            return (i < u4cVar.l0 || i >= u4cVar.m0) ? 0 : 3;
        }
        return 2;
    }

    @Override // cc9
    public final void t(zc9 zc9Var, int i) {
        int i2;
        View view = zc9Var.a;
        u4c u4cVar = this.c;
        y4c y4cVar = u4cVar.w0;
        if (d(i) == 1) {
            m85 m85Var = (m85) view;
            if (i == u4cVar.h0) {
                m85Var.setText(ue6.M0(2131743638, null));
            }
            if (i == u4cVar.k0) {
                m85Var.setText(ue6.M0(2131745471, null));
            }
        }
        if (d(i) == 2) {
            g3c g3cVar = (g3c) view;
            g3cVar.setTopic((TLRPC.TL_forumTopic) u4cVar.f0.get(i - u4cVar.i0));
            g3cVar.d = i != u4cVar.j0 - 1;
        }
        if (d(i) == 3) {
            z77 z77Var = (z77) u4cVar.g0.get(i - u4cVar.l0);
            v4c v4cVar = (v4c) view;
            v4cVar.b5 = i != u4cVar.m0 - 1;
            i2 = ((e) y4cVar).currentAccount;
            long b2 = z77.b2(i2, z77Var.k, true, false);
            if (b2 == 0) {
                b2 = 1;
            }
            TLRPC.TL_forumTopic f = y4cVar.s.f(y4cVar.a, b2);
            if (f != null) {
                v4cVar.g0(f, z77.B0(z77Var.k), z77Var, false, false);
                v4cVar.setTopicIcon(f);
            } else {
                zd4.b("cant find topic " + b2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v4, types: [tg3, v4c] */
    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        boolean z;
        y4c y4cVar = this.c.w0;
        if (i == 1) {
            frameLayout = new m85(viewGroup.getContext(), null);
        } else if (i == 2) {
            frameLayout = new g3c(viewGroup.getContext());
        } else {
            if (i != 3) {
                kk4.i("unsupported view type");
                return null;
            }
            ?? v4cVar = new v4c(y4cVar, viewGroup.getContext(), true);
            z = ((e) y4cVar).inPreviewMode;
            v4cVar.l0 = z;
            frameLayout = v4cVar;
        }
        frameLayout.setLayoutParams(new lc9(-1, -2));
        return new eb9(frameLayout);
    }
}
