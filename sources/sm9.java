// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final class sm9 implements br9 {
    public final /* synthetic */ in9 a;

    public sm9(in9 in9Var) {
        this.a = in9Var;
    }

    public final int a(xk0 xk0Var) {
        int i;
        ArrayList arrayList = this.a.t3;
        int indexOf = arrayList.indexOf(xk0Var);
        return gl.M((indexOf < 0 || (i = indexOf + 1) >= arrayList.size() || ((xk0) arrayList.get(i)).c <= 0) ? 11.0f : 5.0f);
    }

    public final int b(xk0 xk0Var) {
        ArrayList arrayList = this.a.t3;
        int indexOf = arrayList.indexOf(xk0Var);
        return gl.M((indexOf <= 0 || ((xk0) arrayList.get(indexOf + (-1))).c <= 0) ? 8.0f : 2.0f);
    }

    public final void c(xk0 xk0Var, int i) {
        in9 in9Var = this.a;
        gn9 gn9Var = in9Var.p3;
        if (i == 7) {
            in9Var.a5(xk0Var, new TL_iv.pageBlockButtonRow(), 0, 0, false, false);
        }
        in9Var.j4 = null;
        in9Var.k4 = xk0Var;
        vl9 vl9Var = in9Var.R3;
        if (vl9Var != null) {
            vl9Var.d();
        }
        if (xk0Var != null) {
            er9.c(xk0Var.b, "");
            View I1 = in9Var.I1(xk0Var);
            if (I1 instanceof er9) {
                ((er9) I1).getEditText().setTextSilently("");
            }
        }
        vl9 vl9Var2 = in9Var.R3;
        if (vl9Var2 != null) {
            vl9Var2.h();
        }
        switch (i) {
            case 1:
                gn9Var.c(3);
                break;
            case 2:
                gn9Var.c(6);
                break;
            case 3:
                w82.o0(in9Var.getContext(), "", new lm9(in9Var, (byte) 0), in9Var.o3);
                break;
            case 4:
            case 5:
                gn9Var.c(1);
                break;
            case 6:
                in9Var.v3();
                break;
        }
    }

    public final void d(xk0 xk0Var, TL_iv.PageBlock pageBlock, int i, int i2, boolean z, boolean z2) {
        boolean z3 = pageBlock instanceof TL_iv.pageBlockBlockquote;
        in9 in9Var = this.a;
        if (!z3) {
            in9Var.a5(xk0Var, pageBlock, i, i2, z, z2);
            return;
        }
        if (xk0Var == null) {
            xk0Var = in9Var.g5();
        }
        if (xk0Var != null) {
            ArrayList arrayList = xk0Var.k;
            if (in9Var.t3.indexOf(xk0Var) < 0 || in9.z3(xk0Var) || xk0Var.i) {
                return;
            }
            vl9 vl9Var = in9Var.R3;
            if (vl9Var != null) {
                vl9Var.d();
            }
            boolean z4 = arrayList.isEmpty() && !er9.n(xk0Var.b);
            if (z4) {
                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                pageblockblockquote.caption = new TL_iv.textEmpty();
                xk0Var.b = pageblockblockquote;
            } else {
                if (er9.n(xk0Var.b)) {
                    long a = hk9.a();
                    TL_iv.RichText h = er9.h(xk0Var.b);
                    if (h != null && !(h instanceof TL_iv.textEmpty)) {
                        in9Var.u3.put(Long.valueOf(a), h);
                    }
                    arrayList.add(Long.valueOf(a));
                }
                xk0Var.b = new TL_iv.pageBlockParagraph();
                arrayList.add(Long.valueOf(hk9.a()));
            }
            in9Var.z4();
            if (z4 && (in9Var.findFocus() instanceof xk9)) {
                in9Var.Z1();
                vl9 vl9Var2 = in9Var.R3;
                if (vl9Var2 != null) {
                    vl9Var2.h();
                }
                in9Var.f3(xk0Var);
                return;
            }
            in9Var.g3.O(false);
            vl9 vl9Var3 = in9Var.R3;
            if (vl9Var3 != null) {
                vl9Var3.h();
            }
            in9Var.post(new mm9(in9Var, xk0Var, (byte) 5));
        }
    }
}
