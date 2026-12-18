// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class tx9 implements d2a {
    public final /* synthetic */ ky9 a;

    public tx9(ky9 ky9Var) {
        this.a = ky9Var;
    }

    public final int a(mm0 mm0Var) {
        int i;
        ArrayList arrayList = this.a.x3;
        int indexOf = arrayList.indexOf(mm0Var);
        return cm.M((indexOf < 0 || (i = indexOf + 1) >= arrayList.size() || ((mm0) arrayList.get(i)).c <= 0) ? 11.0f : 5.0f);
    }

    public final int b(mm0 mm0Var) {
        ArrayList arrayList = this.a.x3;
        int indexOf = arrayList.indexOf(mm0Var);
        return cm.M((indexOf <= 0 || ((mm0) arrayList.get(indexOf + (-1))).c <= 0) ? 8.0f : 2.0f);
    }

    public final void c(mm0 mm0Var, int i) {
        ky9 ky9Var = this.a;
        iy9 iy9Var = ky9Var.t3;
        if (i == 7) {
            ky9Var.b5(mm0Var, new TL_iv.pageBlockButtonRow(), 0, 0, false, false);
        }
        ky9Var.n4 = null;
        ky9Var.o4 = mm0Var;
        xw9 xw9Var = ky9Var.V3;
        if (xw9Var != null) {
            xw9Var.d();
        }
        if (mm0Var != null) {
            g2a.c(mm0Var.b, "");
            View J1 = ky9Var.J1(mm0Var);
            if (J1 instanceof g2a) {
                ((g2a) J1).getEditText().setTextSilently("");
            }
        }
        xw9 xw9Var2 = ky9Var.V3;
        if (xw9Var2 != null) {
            xw9Var2.h();
        }
        switch (i) {
            case 1:
                iy9Var.m(3);
                break;
            case 2:
                iy9Var.m(6);
                break;
            case 3:
                ta2.o0(ky9Var.getContext(), "", new nx9(ky9Var, (byte) 0), ky9Var.s3);
                break;
            case 4:
            case 5:
                iy9Var.m(1);
                break;
            case 6:
                ky9Var.w3();
                break;
        }
    }

    public final void d(mm0 mm0Var, TL_iv.PageBlock pageBlock, int i, int i2, boolean z, boolean z2) {
        boolean z3 = pageBlock instanceof TL_iv.pageBlockBlockquote;
        ky9 ky9Var = this.a;
        if (!z3) {
            ky9Var.b5(mm0Var, pageBlock, i, i2, z, z2);
            return;
        }
        if (mm0Var == null) {
            mm0Var = ky9Var.h5();
        }
        if (mm0Var != null) {
            ArrayList arrayList = mm0Var.k;
            if (ky9Var.x3.indexOf(mm0Var) < 0 || ky9.A3(mm0Var) || mm0Var.i) {
                return;
            }
            xw9 xw9Var = ky9Var.V3;
            if (xw9Var != null) {
                xw9Var.d();
            }
            boolean z4 = arrayList.isEmpty() && !g2a.n(mm0Var.b);
            if (z4) {
                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                pageblockblockquote.caption = new TL_iv.textEmpty();
                mm0Var.b = pageblockblockquote;
            } else {
                if (g2a.n(mm0Var.b)) {
                    long a = hv9.a();
                    TL_iv.RichText h = g2a.h(mm0Var.b);
                    if (h != null && !(h instanceof TL_iv.textEmpty)) {
                        ky9Var.y3.put(Long.valueOf(a), h);
                    }
                    arrayList.add(Long.valueOf(a));
                }
                mm0Var.b = new TL_iv.pageBlockParagraph();
                arrayList.add(Long.valueOf(hv9.a()));
            }
            ky9Var.A4();
            if (z4 && (ky9Var.findFocus() instanceof yv9)) {
                ky9Var.a2();
                xw9 xw9Var2 = ky9Var.V3;
                if (xw9Var2 != null) {
                    xw9Var2.h();
                }
                ky9Var.g3(mm0Var);
                return;
            }
            ky9Var.k3.O(false);
            xw9 xw9Var3 = ky9Var.V3;
            if (xw9Var3 != null) {
                xw9Var3.h();
            }
            ky9Var.post(new ox9(ky9Var, mm0Var, (byte) 5));
        }
    }
}
