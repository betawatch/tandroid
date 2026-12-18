// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class gic extends an9 {
    public final /* synthetic */ hic c;

    public gic(hic hicVar) {
        this.c = hicVar;
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        int i = co9Var.f;
        return i == 3 || i == 2;
    }

    @Override // gn9
    public final int b() {
        hic hicVar = this.c;
        if (hicVar.r0) {
            return 0;
        }
        return hicVar.q0;
    }

    @Override // gn9
    public final int d(int i) {
        hic hicVar = this.c;
        if (i == hicVar.n0 || i == hicVar.k0) {
            return 1;
        }
        if (i < hicVar.l0 || i >= hicVar.m0) {
            return (i < hicVar.o0 || i >= hicVar.p0) ? 0 : 3;
        }
        return 2;
    }

    @Override // gn9
    public final void t(co9 co9Var, int i) {
        int i2;
        View view = co9Var.a;
        hic hicVar = this.c;
        lic licVar = hicVar.z0;
        if (d(i) == 1) {
            og5 og5Var = (og5) view;
            if (i == hicVar.k0) {
                og5Var.setText(on6.M0(2131743518, null));
            }
            if (i == hicVar.n0) {
                og5Var.setText(on6.M0(2131745360, null));
            }
        }
        if (d(i) == 2) {
            tgc tgcVar = (tgc) view;
            tgcVar.setTopic((TLRPC.TL_forumTopic) hicVar.i0.get(i - hicVar.l0));
            tgcVar.d = i != hicVar.m0 - 1;
        }
        if (d(i) == 3) {
            ug7 ug7Var = (ug7) hicVar.j0.get(i - hicVar.o0);
            iic iicVar = (iic) view;
            iicVar.d5 = i != hicVar.p0 - 1;
            i2 = ((e) licVar).currentAccount;
            long e2 = ug7.e2(i2, ug7Var.k, true, false);
            if (e2 == 0) {
                e2 = 1;
            }
            TLRPC.TL_forumTopic f = licVar.s.f(licVar.a, e2);
            if (f != null) {
                iicVar.e0(f, ug7.B0(ug7Var.k), ug7Var, false, false);
                iicVar.setTopicIcon(f);
            } else {
                pj4.b("cant find topic " + e2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v4, types: [iic, yk3] */
    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        boolean z;
        lic licVar = this.c.z0;
        if (i == 1) {
            frameLayout = new og5(viewGroup.getContext(), null);
        } else if (i == 2) {
            frameLayout = new tgc(viewGroup.getContext());
        } else {
            if (i != 3) {
                cq4.i("unsupported view type");
                return null;
            }
            ?? iicVar = new iic(licVar, viewGroup.getContext(), true);
            z = ((e) licVar).inPreviewMode;
            iicVar.n0 = z;
            frameLayout = iicVar;
        }
        frameLayout.setLayoutParams(new on9(-1, -2));
        return new lm9(frameLayout);
    }
}
