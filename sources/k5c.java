// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class k5c extends kc9 {
    public final /* synthetic */ m5c c;

    public k5c(m5c m5cVar) {
        this.c = m5cVar;
    }

    @Override // kc9
    public final boolean D(od9 od9Var) {
        int i = od9Var.f;
        return i == 3 || i == 2;
    }

    @Override // rc9
    public final int b() {
        m5c m5cVar = this.c;
        if (m5cVar.o0) {
            return 0;
        }
        return m5cVar.n0;
    }

    @Override // rc9
    public final int d(int i) {
        m5c m5cVar = this.c;
        if (i == m5cVar.k0 || i == m5cVar.h0) {
            return 1;
        }
        if (i < m5cVar.i0 || i >= m5cVar.j0) {
            return (i < m5cVar.l0 || i >= m5cVar.m0) ? 0 : 3;
        }
        return 2;
    }

    @Override // rc9
    public final void t(od9 od9Var, int i) {
        int i2;
        View view = od9Var.a;
        m5c m5cVar = this.c;
        q5c q5cVar = m5cVar.w0;
        if (d(i) == 1) {
            g95 g95Var = (g95) view;
            if (i == m5cVar.h0) {
                g95Var.setText(of6.M0(2131743637, null));
            }
            if (i == m5cVar.k0) {
                g95Var.setText(of6.M0(2131745471, null));
            }
        }
        if (d(i) == 2) {
            y3c y3cVar = (y3c) view;
            y3cVar.setTopic((TLRPC.TL_forumTopic) m5cVar.f0.get(i - m5cVar.i0));
            y3cVar.d = i != m5cVar.j0 - 1;
        }
        if (d(i) == 3) {
            s87 s87Var = (s87) m5cVar.g0.get(i - m5cVar.l0);
            n5c n5cVar = (n5c) view;
            n5cVar.b5 = i != m5cVar.m0 - 1;
            i2 = ((e) q5cVar).currentAccount;
            long b2 = s87.b2(i2, s87Var.k, true, false);
            if (b2 == 0) {
                b2 = 1;
            }
            TLRPC.TL_forumTopic f = q5cVar.s.f(q5cVar.a, b2);
            if (f != null) {
                n5cVar.h0(f, s87.B0(s87Var.k), s87Var, false, false);
                n5cVar.setTopicIcon(f);
            } else {
                ue4.b("cant find topic " + b2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v4, types: [mh3, n5c] */
    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        boolean z;
        q5c q5cVar = this.c.w0;
        if (i == 1) {
            frameLayout = new g95(viewGroup.getContext(), null);
        } else if (i == 2) {
            frameLayout = new y3c(viewGroup.getContext());
        } else {
            if (i != 3) {
                dl4.i("unsupported view type");
                return null;
            }
            ?? n5cVar = new n5c(q5cVar, viewGroup.getContext(), true);
            z = ((e) q5cVar).inPreviewMode;
            n5cVar.l0 = z;
            frameLayout = n5cVar;
        }
        frameLayout.setLayoutParams(new ad9(-1, -2));
        return new vb9(frameLayout);
    }
}
