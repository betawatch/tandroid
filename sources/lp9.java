// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class lp9 implements ut9 {
    public final /* synthetic */ cq9 a;

    public lp9(cq9 cq9Var) {
        this.a = cq9Var;
    }

    public final int a(wl0 wl0Var) {
        int i;
        ArrayList arrayList = this.a.u3;
        int indexOf = arrayList.indexOf(wl0Var);
        return am.M((indexOf < 0 || (i = indexOf + 1) >= arrayList.size() || ((wl0) arrayList.get(i)).c <= 0) ? 11.0f : 5.0f);
    }

    public final int b(wl0 wl0Var) {
        ArrayList arrayList = this.a.u3;
        int indexOf = arrayList.indexOf(wl0Var);
        return am.M((indexOf <= 0 || ((wl0) arrayList.get(indexOf + (-1))).c <= 0) ? 8.0f : 2.0f);
    }

    public final void c(wl0 wl0Var, int i) {
        cq9 cq9Var = this.a;
        aq9 aq9Var = cq9Var.q3;
        if (i == 7) {
            cq9Var.b5(wl0Var, new TL_iv.pageBlockButtonRow(), 0, 0, false, false);
        }
        cq9Var.k4 = null;
        cq9Var.l4 = wl0Var;
        oo9 oo9Var = cq9Var.S3;
        if (oo9Var != null) {
            oo9Var.d();
        }
        if (wl0Var != null) {
            xt9.c(wl0Var.b, "");
            View J1 = cq9Var.J1(wl0Var);
            if (J1 instanceof xt9) {
                ((xt9) J1).getEditText().setTextSilently("");
            }
        }
        oo9 oo9Var2 = cq9Var.S3;
        if (oo9Var2 != null) {
            oo9Var2.h();
        }
        switch (i) {
            case 1:
                aq9Var.c(3);
                break;
            case 2:
                aq9Var.c(6);
                break;
            case 3:
                q92.o0(cq9Var.getContext(), "", new vn7(cq9Var, (byte) 29), cq9Var.p3);
                break;
            case 4:
            case 5:
                aq9Var.c(1);
                break;
            case 6:
                cq9Var.w3();
                break;
        }
    }

    public final void d(wl0 wl0Var, TL_iv.PageBlock pageBlock, int i, int i2, boolean z, boolean z2) {
        boolean z3 = pageBlock instanceof TL_iv.pageBlockBlockquote;
        cq9 cq9Var = this.a;
        if (!z3) {
            cq9Var.b5(wl0Var, pageBlock, i, i2, z, z2);
            return;
        }
        if (wl0Var == null) {
            wl0Var = cq9Var.h5();
        }
        if (wl0Var != null) {
            ArrayList arrayList = wl0Var.k;
            if (cq9Var.u3.indexOf(wl0Var) < 0 || cq9.A3(wl0Var) || wl0Var.i) {
                return;
            }
            oo9 oo9Var = cq9Var.S3;
            if (oo9Var != null) {
                oo9Var.d();
            }
            boolean z4 = arrayList.isEmpty() && !xt9.n(wl0Var.b);
            if (z4) {
                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                pageblockblockquote.caption = new TL_iv.textEmpty();
                wl0Var.b = pageblockblockquote;
            } else {
                if (xt9.n(wl0Var.b)) {
                    long a = zm9.a();
                    TL_iv.RichText h = xt9.h(wl0Var.b);
                    if (h != null && !(h instanceof TL_iv.textEmpty)) {
                        cq9Var.v3.put(Long.valueOf(a), h);
                    }
                    arrayList.add(Long.valueOf(a));
                }
                wl0Var.b = new TL_iv.pageBlockParagraph();
                arrayList.add(Long.valueOf(zm9.a()));
            }
            cq9Var.A4();
            if (z4 && (cq9Var.findFocus() instanceof pn9)) {
                cq9Var.a2();
                oo9 oo9Var2 = cq9Var.S3;
                if (oo9Var2 != null) {
                    oo9Var2.h();
                }
                cq9Var.g3(wl0Var);
                return;
            }
            cq9Var.h3.O(false);
            oo9 oo9Var3 = cq9Var.S3;
            if (oo9Var3 != null) {
                oo9Var3.h();
            }
            cq9Var.post(new fp9(cq9Var, wl0Var, (byte) 5));
        }
    }
}
