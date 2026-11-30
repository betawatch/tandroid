// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class k3c extends qa9 {
    public final /* synthetic */ m3c c;

    public k3c(m3c m3cVar) {
        this.c = m3cVar;
    }

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        int i = ub9Var.f;
        return i == 3 || i == 2;
    }

    @Override // xa9
    public final int b() {
        m3c m3cVar = this.c;
        if (m3cVar.o0) {
            return 0;
        }
        return m3cVar.n0;
    }

    @Override // xa9
    public final int d(int i) {
        m3c m3cVar = this.c;
        if (i == m3cVar.k0 || i == m3cVar.h0) {
            return 1;
        }
        if (i < m3cVar.i0 || i >= m3cVar.j0) {
            return (i < m3cVar.l0 || i >= m3cVar.m0) ? 0 : 3;
        }
        return 2;
    }

    @Override // xa9
    public final void t(ub9 ub9Var, int i) {
        int i2;
        View view = ub9Var.a;
        m3c m3cVar = this.c;
        r3c r3cVar = m3cVar.w0;
        if (d(i) == 1) {
            p75 p75Var = (p75) view;
            if (i == m3cVar.h0) {
                p75Var.setText(xd6.M0(2131743643, null));
            }
            if (i == m3cVar.k0) {
                p75Var.setText(xd6.M0(2131745476, null));
            }
        }
        if (d(i) == 2) {
            x1c x1cVar = (x1c) view;
            x1cVar.setTopic((TLRPC.TL_forumTopic) m3cVar.f0.get(i - m3cVar.i0));
            x1cVar.d = i != m3cVar.j0 - 1;
        }
        if (d(i) == 3) {
            a77 a77Var = (a77) m3cVar.g0.get(i - m3cVar.l0);
            n3c n3cVar = (n3c) view;
            n3cVar.b5 = i != m3cVar.m0 - 1;
            i2 = ((e) r3cVar).currentAccount;
            long b2 = a77.b2(i2, a77Var.k, true, false);
            if (b2 == 0) {
                b2 = 1;
            }
            TLRPC.TL_forumTopic f = r3cVar.s.f(r3cVar.a, b2);
            if (f != null) {
                n3cVar.h0(f, a77.B0(a77Var.k), a77Var, false, false);
                n3cVar.setTopicIcon(f);
            } else {
                ed4.b("cant find topic " + b2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v4, types: [ag3, n3c] */
    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        boolean z;
        r3c r3cVar = this.c.w0;
        if (i == 1) {
            frameLayout = new p75(viewGroup.getContext(), null);
        } else if (i == 2) {
            frameLayout = new x1c(viewGroup.getContext());
        } else {
            if (i != 3) {
                oj4.i("unsupported view type");
                return null;
            }
            ?? n3cVar = new n3c(r3cVar, viewGroup.getContext(), true);
            z = ((e) r3cVar).inPreviewMode;
            n3cVar.l0 = z;
            frameLayout = n3cVar;
        }
        frameLayout.setLayoutParams(new gb9(-1, -2));
        return new ba9(frameLayout);
    }
}
