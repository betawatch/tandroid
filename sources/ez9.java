// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class ez9 implements m3a {
    public final /* synthetic */ uz9 a;

    public ez9(uz9 uz9Var) {
        this.a = uz9Var;
    }

    public final int a(jn0 jn0Var) {
        int i;
        ArrayList arrayList = this.a.w3;
        int indexOf = arrayList.indexOf(jn0Var);
        return an.M((indexOf < 0 || (i = indexOf + 1) >= arrayList.size() || ((jn0) arrayList.get(i)).c <= 0) ? 11.0f : 5.0f);
    }

    public final int b(jn0 jn0Var) {
        ArrayList arrayList = this.a.w3;
        int indexOf = arrayList.indexOf(jn0Var);
        return an.M((indexOf <= 0 || ((jn0) arrayList.get(indexOf + (-1))).c <= 0) ? 8.0f : 2.0f);
    }

    public final void c(jn0 jn0Var, int i) {
        uz9 uz9Var = this.a;
        sz9 sz9Var = uz9Var.s3;
        if (i == 7) {
            uz9Var.d5(jn0Var, new TL_iv.pageBlockButtonRow(), 0, 0, false, false);
        }
        uz9Var.m4 = null;
        uz9Var.n4 = jn0Var;
        iy9 iy9Var = uz9Var.U3;
        if (iy9Var != null) {
            iy9Var.d();
        }
        if (jn0Var != null) {
            p3a.c(jn0Var.b, "");
            View L1 = uz9Var.L1(jn0Var);
            if (L1 instanceof p3a) {
                ((p3a) L1).getEditText().setTextSilently("");
            }
        }
        iy9 iy9Var2 = uz9Var.U3;
        if (iy9Var2 != null) {
            iy9Var2.h();
        }
        byte b = 1;
        switch (i) {
            case 1:
                sz9Var.L(3);
                break;
            case 2:
                sz9Var.L(6);
                break;
            case 3:
                ib2.p0(uz9Var.getContext(), "", new rx9(uz9Var, b), uz9Var.r3);
                break;
            case 4:
            case 5:
                sz9Var.L(1);
                break;
            case 6:
                uz9Var.y3();
                break;
        }
    }

    public final void d(jn0 jn0Var, TL_iv.PageBlock pageBlock, int i, int i2, boolean z, boolean z2) {
        boolean z3 = pageBlock instanceof TL_iv.pageBlockBlockquote;
        uz9 uz9Var = this.a;
        if (!z3) {
            uz9Var.d5(jn0Var, pageBlock, i, i2, z, z2);
            return;
        }
        if (jn0Var == null) {
            jn0Var = uz9Var.j5();
        }
        if (jn0Var != null) {
            ArrayList arrayList = jn0Var.k;
            if (uz9Var.w3.indexOf(jn0Var) < 0 || uz9.C3(jn0Var) || jn0Var.i) {
                return;
            }
            iy9 iy9Var = uz9Var.U3;
            if (iy9Var != null) {
                iy9Var.d();
            }
            boolean z4 = arrayList.isEmpty() && !p3a.n(jn0Var.b);
            if (z4) {
                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                pageblockblockquote.caption = new TL_iv.textEmpty();
                jn0Var.b = pageblockblockquote;
            } else {
                if (p3a.n(jn0Var.b)) {
                    long a = sw9.a();
                    TL_iv.RichText i3 = p3a.i(jn0Var.b);
                    if (i3 != null && !(i3 instanceof TL_iv.textEmpty)) {
                        uz9Var.x3.put(Long.valueOf(a), i3);
                    }
                    arrayList.add(Long.valueOf(a));
                }
                jn0Var.b = new TL_iv.pageBlockParagraph();
                arrayList.add(Long.valueOf(sw9.a()));
            }
            uz9Var.C4();
            if (z4 && (uz9Var.findFocus() instanceof ix9)) {
                uz9Var.c2();
                iy9 iy9Var2 = uz9Var.U3;
                if (iy9Var2 != null) {
                    iy9Var2.h();
                }
                uz9Var.i3(jn0Var);
                return;
            }
            uz9Var.j3.O(false);
            iy9 iy9Var3 = uz9Var.U3;
            if (iy9Var3 != null) {
                iy9Var3.h();
            }
            uz9Var.post(new zy9(uz9Var, jn0Var, (byte) 5));
        }
    }
}
