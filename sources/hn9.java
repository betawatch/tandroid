// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class hn9 implements rr9 {
    public final /* synthetic */ xn9 a;

    public hn9(xn9 xn9Var) {
        this.a = xn9Var;
    }

    public final int a(kl0 kl0Var) {
        int i;
        ArrayList arrayList = this.a.t3;
        int indexOf = arrayList.indexOf(kl0Var);
        return pl.M((indexOf < 0 || (i = indexOf + 1) >= arrayList.size() || ((kl0) arrayList.get(i)).c <= 0) ? 11.0f : 5.0f);
    }

    public final int b(kl0 kl0Var) {
        ArrayList arrayList = this.a.t3;
        int indexOf = arrayList.indexOf(kl0Var);
        return pl.M((indexOf <= 0 || ((kl0) arrayList.get(indexOf + (-1))).c <= 0) ? 8.0f : 2.0f);
    }

    public final void c(kl0 kl0Var, int i) {
        xn9 xn9Var = this.a;
        vn9 vn9Var = xn9Var.p3;
        if (i == 7) {
            xn9Var.b5(kl0Var, new TL_iv.pageBlockButtonRow(), 0, 0, false, false);
        }
        xn9Var.j4 = null;
        xn9Var.k4 = kl0Var;
        lm9 lm9Var = xn9Var.R3;
        if (lm9Var != null) {
            lm9Var.d();
        }
        if (kl0Var != null) {
            ur9.c(kl0Var.b, "");
            View J1 = xn9Var.J1(kl0Var);
            if (J1 instanceof ur9) {
                ((ur9) J1).getEditText().setTextSilently("");
            }
        }
        lm9 lm9Var2 = xn9Var.R3;
        if (lm9Var2 != null) {
            lm9Var2.h();
        }
        switch (i) {
            case 1:
                vn9Var.c(3);
                break;
            case 2:
                vn9Var.c(6);
                break;
            case 3:
                k92.o0(xn9Var.getContext(), "", new bn9(xn9Var, (byte) 0), xn9Var.o3);
                break;
            case 4:
            case 5:
                vn9Var.c(1);
                break;
            case 6:
                xn9Var.w3();
                break;
        }
    }

    public final void d(kl0 kl0Var, TL_iv.PageBlock pageBlock, int i, int i2, boolean z, boolean z2) {
        boolean z3 = pageBlock instanceof TL_iv.pageBlockBlockquote;
        xn9 xn9Var = this.a;
        if (!z3) {
            xn9Var.b5(kl0Var, pageBlock, i, i2, z, z2);
            return;
        }
        if (kl0Var == null) {
            kl0Var = xn9Var.h5();
        }
        if (kl0Var != null) {
            ArrayList arrayList = kl0Var.k;
            if (xn9Var.t3.indexOf(kl0Var) < 0 || xn9.A3(kl0Var) || kl0Var.i) {
                return;
            }
            lm9 lm9Var = xn9Var.R3;
            if (lm9Var != null) {
                lm9Var.d();
            }
            boolean z4 = arrayList.isEmpty() && !ur9.n(kl0Var.b);
            if (z4) {
                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                pageblockblockquote.caption = new TL_iv.textEmpty();
                kl0Var.b = pageblockblockquote;
            } else {
                if (ur9.n(kl0Var.b)) {
                    long a = xk9.a();
                    TL_iv.RichText h = ur9.h(kl0Var.b);
                    if (h != null && !(h instanceof TL_iv.textEmpty)) {
                        xn9Var.u3.put(Long.valueOf(a), h);
                    }
                    arrayList.add(Long.valueOf(a));
                }
                kl0Var.b = new TL_iv.pageBlockParagraph();
                arrayList.add(Long.valueOf(xk9.a()));
            }
            xn9Var.A4();
            if (z4 && (xn9Var.findFocus() instanceof nl9)) {
                xn9Var.a2();
                lm9 lm9Var2 = xn9Var.R3;
                if (lm9Var2 != null) {
                    lm9Var2.h();
                }
                xn9Var.g3(kl0Var);
                return;
            }
            xn9Var.g3.O(false);
            lm9 lm9Var3 = xn9Var.R3;
            if (lm9Var3 != null) {
                lm9Var3.h();
            }
            xn9Var.post(new cn9(xn9Var, kl0Var, (byte) 5));
        }
    }
}
