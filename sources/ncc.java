// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class ncc extends ai9 {
    public final /* synthetic */ occ c;

    public ncc(occ occVar) {
        this.c = occVar;
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        int i = cj9Var.f;
        return i == 3 || i == 2;
    }

    @Override // gi9
    public final int b() {
        occ occVar = this.c;
        if (occVar.o0) {
            return 0;
        }
        return occVar.n0;
    }

    @Override // gi9
    public final int d(int i) {
        occ occVar = this.c;
        if (i == occVar.k0 || i == occVar.h0) {
            return 1;
        }
        if (i < occVar.i0 || i >= occVar.j0) {
            return (i < occVar.l0 || i >= occVar.m0) ? 0 : 3;
        }
        return 2;
    }

    @Override // gi9
    public final void t(cj9 cj9Var, int i) {
        int i2;
        View view = cj9Var.a;
        occ occVar = this.c;
        scc sccVar = occVar.w0;
        if (d(i) == 1) {
            ec5 ec5Var = (ec5) view;
            if (i == occVar.h0) {
                ec5Var.setText(wi6.M0(2131743473, null));
            }
            if (i == occVar.k0) {
                ec5Var.setText(wi6.M0(2131745346, null));
            }
        }
        if (d(i) == 2) {
            bbc bbcVar = (bbc) view;
            bbcVar.setTopic((TLRPC.TL_forumTopic) occVar.f0.get(i - occVar.i0));
            bbcVar.d = i != occVar.j0 - 1;
        }
        if (d(i) == 3) {
            fc7 fc7Var = (fc7) occVar.g0.get(i - occVar.l0);
            pcc pccVar = (pcc) view;
            pccVar.a5 = i != occVar.m0 - 1;
            i2 = ((e) sccVar).currentAccount;
            long f2 = fc7.f2(i2, fc7Var.k, true, false);
            if (f2 == 0) {
                f2 = 1;
            }
            TLRPC.TL_forumTopic g = sccVar.s.g(sccVar.a, f2);
            if (g != null) {
                pccVar.e0(g, fc7.E0(fc7Var.k), fc7Var, false, false);
                pccVar.setTopicIcon(g);
            } else {
                zf4.b("cant find topic " + f2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v4, types: [ii3, pcc] */
    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        boolean z;
        scc sccVar = this.c.w0;
        if (i == 1) {
            frameLayout = new ec5(viewGroup.getContext(), null);
        } else if (i == 2) {
            frameLayout = new bbc(viewGroup.getContext());
        } else {
            if (i != 3) {
                nm4.j("unsupported view type");
                return null;
            }
            ?? pccVar = new pcc(sccVar, viewGroup.getContext(), true);
            z = ((e) sccVar).inPreviewMode;
            pccVar.k0 = z;
            frameLayout = pccVar;
        }
        frameLayout.setLayoutParams(new oi9(-1, -2));
        return new lh9(frameLayout);
    }
}
