// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class bjc extends tn9 {
    public final /* synthetic */ cjc c;

    public bjc(cjc cjcVar) {
        this.c = cjcVar;
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        int i = vo9Var.f;
        return i == 3 || i == 2;
    }

    @Override // zn9
    public final int b() {
        cjc cjcVar = this.c;
        if (cjcVar.r0) {
            return 0;
        }
        return cjcVar.q0;
    }

    @Override // zn9
    public final int d(int i) {
        cjc cjcVar = this.c;
        if (i == cjcVar.n0 || i == cjcVar.k0) {
            return 1;
        }
        if (i < cjcVar.l0 || i >= cjcVar.m0) {
            return (i < cjcVar.o0 || i >= cjcVar.p0) ? 0 : 3;
        }
        return 2;
    }

    @Override // zn9
    public final void t(vo9 vo9Var, int i) {
        int i2;
        View view = vo9Var.a;
        cjc cjcVar = this.c;
        gjc gjcVar = cjcVar.z0;
        if (d(i) == 1) {
            rh5 rh5Var = (rh5) view;
            if (i == cjcVar.k0) {
                rh5Var.setText(uo6.M0(2131743445, null));
            }
            if (i == cjcVar.n0) {
                rh5Var.setText(uo6.M0(2131745318, null));
            }
        }
        if (d(i) == 2) {
            phc phcVar = (phc) view;
            phcVar.setTopic((TLRPC.TL_forumTopic) cjcVar.i0.get(i - cjcVar.l0));
            phcVar.d = i != cjcVar.m0 - 1;
        }
        if (d(i) == 3) {
            qh7 qh7Var = (qh7) cjcVar.j0.get(i - cjcVar.o0);
            djc djcVar = (djc) view;
            djcVar.d5 = i != cjcVar.p0 - 1;
            i2 = ((e) gjcVar).currentAccount;
            long i22 = qh7.i2(i2, qh7Var.k, true, false);
            if (i22 == 0) {
                i22 = 1;
            }
            TLRPC.TL_forumTopic g = gjcVar.s.g(gjcVar.a, i22);
            if (g != null) {
                djcVar.d0(g, qh7.E0(qh7Var.k), qh7Var, false, false);
                djcVar.setTopicIcon(g);
            } else {
                rk4.b("cant find topic " + i22);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v4, types: [am3, djc] */
    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        boolean z;
        gjc gjcVar = this.c.z0;
        if (i == 1) {
            frameLayout = new rh5(viewGroup.getContext(), null);
        } else if (i == 2) {
            frameLayout = new phc(viewGroup.getContext());
        } else {
            if (i != 3) {
                hr4.g("unsupported view type");
                return null;
            }
            ?? djcVar = new djc(gjcVar, viewGroup.getContext(), true);
            z = ((e) gjcVar).inPreviewMode;
            djcVar.n0 = z;
            frameLayout = djcVar;
        }
        frameLayout.setLayoutParams(new ho9(-1, -2));
        return new en9(frameLayout);
    }
}
