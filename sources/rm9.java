// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class rm9 implements ar9 {
    public final /* synthetic */ hn9 a;

    public rm9(hn9 hn9Var) {
        this.a = hn9Var;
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
        hn9 hn9Var = this.a;
        fn9 fn9Var = hn9Var.p3;
        if (i == 7) {
            hn9Var.a5(xk0Var, new TL_iv.pageBlockButtonRow(), 0, 0, false, false);
        }
        hn9Var.j4 = null;
        hn9Var.k4 = xk0Var;
        ul9 ul9Var = hn9Var.R3;
        if (ul9Var != null) {
            ul9Var.d();
        }
        if (xk0Var != null) {
            dr9.c(xk0Var.b, "");
            View I1 = hn9Var.I1(xk0Var);
            if (I1 instanceof dr9) {
                ((dr9) I1).getEditText().setTextSilently("");
            }
        }
        ul9 ul9Var2 = hn9Var.R3;
        if (ul9Var2 != null) {
            ul9Var2.h();
        }
        switch (i) {
            case 1:
                fn9Var.c(3);
                break;
            case 2:
                fn9Var.c(6);
                break;
            case 3:
                w82.o0(hn9Var.getContext(), "", new km9(hn9Var, (byte) 0), hn9Var.o3);
                break;
            case 4:
            case 5:
                fn9Var.c(1);
                break;
            case 6:
                hn9Var.v3();
                break;
        }
    }

    public final void d(xk0 xk0Var, TL_iv.PageBlock pageBlock, int i, int i2, boolean z, boolean z2) {
        boolean z3 = pageBlock instanceof TL_iv.pageBlockBlockquote;
        hn9 hn9Var = this.a;
        if (!z3) {
            hn9Var.a5(xk0Var, pageBlock, i, i2, z, z2);
            return;
        }
        if (xk0Var == null) {
            xk0Var = hn9Var.g5();
        }
        if (xk0Var != null) {
            ArrayList arrayList = xk0Var.k;
            if (hn9Var.t3.indexOf(xk0Var) < 0 || hn9.z3(xk0Var) || xk0Var.i) {
                return;
            }
            ul9 ul9Var = hn9Var.R3;
            if (ul9Var != null) {
                ul9Var.d();
            }
            boolean z4 = arrayList.isEmpty() && !dr9.n(xk0Var.b);
            if (z4) {
                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                pageblockblockquote.caption = new TL_iv.textEmpty();
                xk0Var.b = pageblockblockquote;
            } else {
                if (dr9.n(xk0Var.b)) {
                    long a = gk9.a();
                    TL_iv.RichText h = dr9.h(xk0Var.b);
                    if (h != null && !(h instanceof TL_iv.textEmpty)) {
                        hn9Var.u3.put(Long.valueOf(a), h);
                    }
                    arrayList.add(Long.valueOf(a));
                }
                xk0Var.b = new TL_iv.pageBlockParagraph();
                arrayList.add(Long.valueOf(gk9.a()));
            }
            hn9Var.z4();
            if (z4 && (hn9Var.findFocus() instanceof wk9)) {
                hn9Var.Z1();
                ul9 ul9Var2 = hn9Var.R3;
                if (ul9Var2 != null) {
                    ul9Var2.h();
                }
                hn9Var.f3(xk0Var);
                return;
            }
            hn9Var.g3.O(false);
            ul9 ul9Var3 = hn9Var.R3;
            if (ul9Var3 != null) {
                ul9Var3.h();
            }
            hn9Var.post(new lm9(hn9Var, xk0Var, (byte) 5));
        }
    }
}
