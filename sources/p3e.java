// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class p3e extends no9 {
    public final /* synthetic */ q3e c;

    public p3e(q3e q3eVar) {
        this.c = q3eVar;
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        int i = pp9Var.f;
        return i == 3 || i == 2;
    }

    @Override // to9
    public final int b() {
        q3e q3eVar = this.c;
        if (q3eVar.r0) {
            return 0;
        }
        return q3eVar.q0;
    }

    @Override // to9
    public final int d(int i) {
        q3e q3eVar = this.c;
        if (i == q3eVar.n0 || i == q3eVar.k0) {
            return 1;
        }
        if (i < q3eVar.l0 || i >= q3eVar.m0) {
            return (i < q3eVar.o0 || i >= q3eVar.p0) ? 0 : 3;
        }
        return 2;
    }

    @Override // to9
    public final void t(pp9 pp9Var, int i) {
        int i2;
        View view = pp9Var.a;
        q3e q3eVar = this.c;
        u3e u3eVar = q3eVar.z0;
        if (d(i) == 1) {
            mh5 mh5Var = (mh5) view;
            if (i == q3eVar.k0) {
                mh5Var.setText(qo6.M0(2131743445, null));
            }
            if (i == q3eVar.n0) {
                mh5Var.setText(qo6.M0(2131745318, null));
            }
        }
        if (d(i) == 2) {
            d2e d2eVar = (d2e) view;
            d2eVar.setTopic((TLRPC.TL_forumTopic) q3eVar.i0.get(i - q3eVar.l0));
            d2eVar.d = i != q3eVar.m0 - 1;
        }
        if (d(i) == 3) {
            vh7 vh7Var = (vh7) q3eVar.j0.get(i - q3eVar.o0);
            r3e r3eVar = (r3e) view;
            r3eVar.e5 = i != q3eVar.p0 - 1;
            i2 = ((e) u3eVar).currentAccount;
            long i22 = vh7.i2(i2, vh7Var.k, true, false);
            if (i22 == 0) {
                i22 = 1;
            }
            TLRPC.TL_forumTopic g = u3eVar.s.g(u3eVar.a, i22);
            if (g != null) {
                r3eVar.d0(g, vh7.E0(vh7Var.k), vh7Var, false, false);
                r3eVar.setTopicIcon(g);
            } else {
                mk4.b("cant find topic " + i22);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v4, types: [r3e, vl3] */
    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        boolean z;
        u3e u3eVar = this.c.z0;
        if (i == 1) {
            frameLayout = new mh5(viewGroup.getContext(), null);
        } else if (i == 2) {
            frameLayout = new d2e(viewGroup.getContext());
        } else {
            if (i != 3) {
                ar4.i("unsupported view type");
                return null;
            }
            ?? r3eVar = new r3e(u3eVar, viewGroup.getContext(), true);
            z = ((e) u3eVar).inPreviewMode;
            r3eVar.n0 = z;
            frameLayout = r3eVar;
        }
        frameLayout.setLayoutParams(new bp9(-1, -2));
        return new yn9(frameLayout);
    }
}
