// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class pue extends jf9 {
    public final /* synthetic */ que c;

    public pue(que queVar) {
        this.c = queVar;
    }

    @Override // jf9
    public final boolean D(kg9 kg9Var) {
        int i = kg9Var.f;
        return i == 3 || i == 2;
    }

    @Override // of9
    public final int b() {
        que queVar = this.c;
        if (queVar.r0) {
            return 0;
        }
        return queVar.q0;
    }

    @Override // of9
    public final int d(int i) {
        que queVar = this.c;
        if (i == queVar.n0 || i == queVar.k0) {
            return 1;
        }
        if (i < queVar.l0 || i >= queVar.m0) {
            return (i < queVar.o0 || i >= queVar.p0) ? 0 : 3;
        }
        return 2;
    }

    @Override // of9
    public final void t(kg9 kg9Var, int i) {
        int i2;
        View view = kg9Var.a;
        que queVar = this.c;
        uue uueVar = queVar.z0;
        if (d(i) == 1) {
            id5 id5Var = (id5) view;
            if (i == queVar.k0) {
                id5Var.setText(ki6.M0(2131743445, null));
            }
            if (i == queVar.n0) {
                id5Var.setText(ki6.M0(2131745318, null));
            }
        }
        if (d(i) == 2) {
            cte cteVar = (cte) view;
            cteVar.setTopic((TLRPC.TL_forumTopic) queVar.i0.get(i - queVar.l0));
            cteVar.d = i != queVar.m0 - 1;
        }
        if (d(i) == 3) {
            xa7 xa7Var = (xa7) queVar.j0.get(i - queVar.o0);
            rue rueVar = (rue) view;
            rueVar.e5 = i != queVar.p0 - 1;
            i2 = ((e) uueVar).currentAccount;
            long j2 = xa7.j2(i2, xa7Var.k, true, false);
            if (j2 == 0) {
                j2 = 1;
            }
            TLRPC.TL_forumTopic g = uueVar.s.g(uueVar.a, j2);
            if (g != null) {
                rueVar.f0(g, xa7.E0(xa7Var.k), xa7Var, false, false);
                rueVar.setTopicIcon(g);
            } else {
                tg4.b("cant find topic " + j2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v4, types: [rue, xi3] */
    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        boolean z;
        uue uueVar = this.c.z0;
        if (i == 1) {
            frameLayout = new id5(viewGroup.getContext(), null);
        } else if (i == 2) {
            frameLayout = new cte(viewGroup.getContext());
        } else {
            if (i != 3) {
                fn4.g("unsupported view type");
                return null;
            }
            ?? rueVar = new rue(uueVar, viewGroup.getContext(), true);
            z = ((e) uueVar).inPreviewMode;
            rueVar.n0 = z;
            frameLayout = rueVar;
        }
        frameLayout.setLayoutParams(new wf9(-1, -2));
        return new ue9(frameLayout);
    }
}
