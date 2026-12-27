// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class ey9 implements n2a {
    public final /* synthetic */ uy9 a;

    public ey9(uy9 uy9Var) {
        this.a = uy9Var;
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
        uy9 uy9Var = this.a;
        sy9 sy9Var = uy9Var.s3;
        if (i == 7) {
            uy9Var.d5(jn0Var, new TL_iv.pageBlockButtonRow(), 0, 0, false, false);
        }
        uy9Var.m4 = null;
        uy9Var.n4 = jn0Var;
        jx9 jx9Var = uy9Var.U3;
        if (jx9Var != null) {
            jx9Var.d();
        }
        if (jn0Var != null) {
            q2a.c(jn0Var.b, "");
            View L1 = uy9Var.L1(jn0Var);
            if (L1 instanceof q2a) {
                ((q2a) L1).getEditText().setTextSilently("");
            }
        }
        jx9 jx9Var2 = uy9Var.U3;
        if (jx9Var2 != null) {
            jx9Var2.h();
        }
        byte b = 1;
        switch (i) {
            case 1:
                sy9Var.L(3);
                break;
            case 2:
                sy9Var.L(6);
                break;
            case 3:
                hb2.p0(uy9Var.getContext(), "", new sw9(uy9Var, b), uy9Var.r3);
                break;
            case 4:
            case 5:
                sy9Var.L(1);
                break;
            case 6:
                uy9Var.y3();
                break;
        }
    }

    public final void d(jn0 jn0Var, TL_iv.PageBlock pageBlock, int i, int i2, boolean z, boolean z2) {
        boolean z3 = pageBlock instanceof TL_iv.pageBlockBlockquote;
        uy9 uy9Var = this.a;
        if (!z3) {
            uy9Var.d5(jn0Var, pageBlock, i, i2, z, z2);
            return;
        }
        if (jn0Var == null) {
            jn0Var = uy9Var.j5();
        }
        if (jn0Var != null) {
            ArrayList arrayList = jn0Var.k;
            if (uy9Var.w3.indexOf(jn0Var) < 0 || uy9.C3(jn0Var) || jn0Var.i) {
                return;
            }
            jx9 jx9Var = uy9Var.U3;
            if (jx9Var != null) {
                jx9Var.d();
            }
            boolean z4 = arrayList.isEmpty() && !q2a.n(jn0Var.b);
            if (z4) {
                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                pageblockblockquote.caption = new TL_iv.textEmpty();
                jn0Var.b = pageblockblockquote;
            } else {
                if (q2a.n(jn0Var.b)) {
                    long a = tv9.a();
                    TL_iv.RichText i3 = q2a.i(jn0Var.b);
                    if (i3 != null && !(i3 instanceof TL_iv.textEmpty)) {
                        uy9Var.x3.put(Long.valueOf(a), i3);
                    }
                    arrayList.add(Long.valueOf(a));
                }
                jn0Var.b = new TL_iv.pageBlockParagraph();
                arrayList.add(Long.valueOf(tv9.a()));
            }
            uy9Var.C4();
            if (z4 && (uy9Var.findFocus() instanceof jw9)) {
                uy9Var.c2();
                jx9 jx9Var2 = uy9Var.U3;
                if (jx9Var2 != null) {
                    jx9Var2.h();
                }
                uy9Var.i3(jn0Var);
                return;
            }
            uy9Var.j3.O(false);
            jx9 jx9Var3 = uy9Var.U3;
            if (jx9Var3 != null) {
                jx9Var3.h();
            }
            uy9Var.post(new zx9(uy9Var, jn0Var, (byte) 5));
        }
    }
}
