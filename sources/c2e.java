// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class c2e extends on9 {
    public final /* synthetic */ d2e c;

    public c2e(d2e d2eVar) {
        this.c = d2eVar;
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        int i = qo9Var.f;
        return i == 3 || i == 2;
    }

    @Override // un9
    public final int b() {
        d2e d2eVar = this.c;
        if (d2eVar.r0) {
            return 0;
        }
        return d2eVar.q0;
    }

    @Override // un9
    public final int d(int i) {
        d2e d2eVar = this.c;
        if (i == d2eVar.n0 || i == d2eVar.k0) {
            return 1;
        }
        if (i < d2eVar.l0 || i >= d2eVar.m0) {
            return (i < d2eVar.o0 || i >= d2eVar.p0) ? 0 : 3;
        }
        return 2;
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        int i2;
        View view = qo9Var.a;
        d2e d2eVar = this.c;
        h2e h2eVar = d2eVar.z0;
        if (d(i) == 1) {
            kh5 kh5Var = (kh5) view;
            if (i == d2eVar.k0) {
                kh5Var.setText(oo6.M0(2131743445, null));
            }
            if (i == d2eVar.n0) {
                kh5Var.setText(oo6.M0(2131745318, null));
            }
        }
        if (d(i) == 2) {
            q0e q0eVar = (q0e) view;
            q0eVar.setTopic((TLRPC.TL_forumTopic) d2eVar.i0.get(i - d2eVar.l0));
            q0eVar.d = i != d2eVar.m0 - 1;
        }
        if (d(i) == 3) {
            hh7 hh7Var = (hh7) d2eVar.j0.get(i - d2eVar.o0);
            e2e e2eVar = (e2e) view;
            e2eVar.e5 = i != d2eVar.p0 - 1;
            i2 = ((e) h2eVar).currentAccount;
            long i22 = hh7.i2(i2, hh7Var.k, true, false);
            if (i22 == 0) {
                i22 = 1;
            }
            TLRPC.TL_forumTopic g = h2eVar.s.g(h2eVar.a, i22);
            if (g != null) {
                e2eVar.d0(g, hh7.E0(hh7Var.k), hh7Var, false, false);
                e2eVar.setTopicIcon(g);
            } else {
                lk4.b("cant find topic " + i22);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v4, types: [e2e, ul3] */
    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        boolean z;
        h2e h2eVar = this.c.z0;
        if (i == 1) {
            frameLayout = new kh5(viewGroup.getContext(), null);
        } else if (i == 2) {
            frameLayout = new q0e(viewGroup.getContext());
        } else {
            if (i != 3) {
                zq4.h("unsupported view type");
                return null;
            }
            ?? e2eVar = new e2e(h2eVar, viewGroup.getContext(), true);
            z = ((e) h2eVar).inPreviewMode;
            e2eVar.n0 = z;
            frameLayout = e2eVar;
        }
        frameLayout.setLayoutParams(new co9(-1, -2));
        return new zm9(frameLayout);
    }
}
