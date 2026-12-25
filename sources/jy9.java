// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class jy9 implements s2a {
    public final /* synthetic */ az9 a;

    public jy9(az9 az9Var) {
        this.a = az9Var;
    }

    public final int a(mn0 mn0Var) {
        int i;
        ArrayList arrayList = this.a.w3;
        int indexOf = arrayList.indexOf(mn0Var);
        return cn.M((indexOf < 0 || (i = indexOf + 1) >= arrayList.size() || ((mn0) arrayList.get(i)).c <= 0) ? 11.0f : 5.0f);
    }

    public final int b(mn0 mn0Var) {
        ArrayList arrayList = this.a.w3;
        int indexOf = arrayList.indexOf(mn0Var);
        return cn.M((indexOf <= 0 || ((mn0) arrayList.get(indexOf + (-1))).c <= 0) ? 8.0f : 2.0f);
    }

    public final void c(mn0 mn0Var, int i) {
        az9 az9Var = this.a;
        yy9 yy9Var = az9Var.s3;
        if (i == 7) {
            az9Var.d5(mn0Var, new TL_iv.pageBlockButtonRow(), 0, 0, false, false);
        }
        az9Var.m4 = null;
        az9Var.n4 = mn0Var;
        ox9 ox9Var = az9Var.U3;
        if (ox9Var != null) {
            ox9Var.d();
        }
        if (mn0Var != null) {
            v2a.c(mn0Var.b, "");
            View L1 = az9Var.L1(mn0Var);
            if (L1 instanceof v2a) {
                ((v2a) L1).getEditText().setTextSilently("");
            }
        }
        ox9 ox9Var2 = az9Var.U3;
        if (ox9Var2 != null) {
            ox9Var2.h();
        }
        byte b = 1;
        switch (i) {
            case 1:
                yy9Var.k(3);
                break;
            case 2:
                yy9Var.k(6);
                break;
            case 3:
                ob2.o0(az9Var.getContext(), "", new yw9(az9Var, b), az9Var.r3);
                break;
            case 4:
            case 5:
                yy9Var.k(1);
                break;
            case 6:
                az9Var.y3();
                break;
        }
    }

    public final void d(mn0 mn0Var, TL_iv.PageBlock pageBlock, int i, int i2, boolean z, boolean z2) {
        boolean z3 = pageBlock instanceof TL_iv.pageBlockBlockquote;
        az9 az9Var = this.a;
        if (!z3) {
            az9Var.d5(mn0Var, pageBlock, i, i2, z, z2);
            return;
        }
        if (mn0Var == null) {
            mn0Var = az9Var.j5();
        }
        if (mn0Var != null) {
            ArrayList arrayList = mn0Var.k;
            if (az9Var.w3.indexOf(mn0Var) < 0 || az9.C3(mn0Var) || mn0Var.i) {
                return;
            }
            ox9 ox9Var = az9Var.U3;
            if (ox9Var != null) {
                ox9Var.d();
            }
            boolean z4 = arrayList.isEmpty() && !v2a.n(mn0Var.b);
            if (z4) {
                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                pageblockblockquote.caption = new TL_iv.textEmpty();
                mn0Var.b = pageblockblockquote;
            } else {
                if (v2a.n(mn0Var.b)) {
                    long a = zv9.a();
                    TL_iv.RichText i3 = v2a.i(mn0Var.b);
                    if (i3 != null && !(i3 instanceof TL_iv.textEmpty)) {
                        az9Var.x3.put(Long.valueOf(a), i3);
                    }
                    arrayList.add(Long.valueOf(a));
                }
                mn0Var.b = new TL_iv.pageBlockParagraph();
                arrayList.add(Long.valueOf(zv9.a()));
            }
            az9Var.C4();
            if (z4 && (az9Var.findFocus() instanceof pw9)) {
                az9Var.c2();
                ox9 ox9Var2 = az9Var.U3;
                if (ox9Var2 != null) {
                    ox9Var2.h();
                }
                az9Var.i3(mn0Var);
                return;
            }
            az9Var.j3.O(false);
            ox9 ox9Var3 = az9Var.U3;
            if (ox9Var3 != null) {
                ox9Var3.h();
            }
            az9Var.post(new ey9(az9Var, mn0Var, (byte) 5));
        }
    }
}
