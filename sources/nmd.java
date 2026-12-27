// default package

import android.graphics.Rect;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class nmd extends oe4 {
    public final Rect o;
    public final /* synthetic */ pmd p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nmd(pmd pmdVar, pmd pmdVar2) {
        super(pmdVar2);
        this.p = pmdVar;
        this.o = new Rect();
    }

    @Override // oe4
    public final int g(float f, float f2) {
        int i;
        pmd pmdVar = this.p;
        int childCount = pmdVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            imd e = pmdVar.e(i2);
            if (e.k > 0 && (i = e.l) > 0) {
                if (f >= e.p && f < r5 + r3) {
                    if (f2 >= e.q && f2 < r2 + i) {
                        return i2;
                    }
                }
            }
        }
        return TLObject.FLAG_31;
    }

    @Override // oe4
    public final void h(ArrayList arrayList) {
        pmd pmdVar = this.p;
        int childCount = pmdVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            imd e = pmdVar.e(i);
            if (e.k > 0 && e.l > 0) {
                arrayList.add(Integer.valueOf(i));
            }
        }
    }

    @Override // oe4
    public final void l(int i, v4 v4Var) {
        Rect rect = this.o;
        if (i >= 0) {
            pmd pmdVar = this.p;
            if (i < pmdVar.getChildCount()) {
                imd e = pmdVar.e(i);
                int i2 = e.p;
                int i3 = e.q;
                rect.set(i2, i3, e.k + i2, e.l + i3);
                v4Var.h(rect);
                v4Var.i("android.widget.TextView");
                v4Var.a.setEnabled(true);
                hmd hmdVar = e.b;
                CharSequence text = hmdVar != null ? hmdVar.getText() : null;
                if (text == null || text.length() == 0) {
                    text = " ";
                }
                v4Var.o(text);
                TL_iv.pageTableCell pagetablecell = e.c;
                if (pagetablecell == null || !pagetablecell.header) {
                    return;
                }
                v4Var.k(true);
                return;
            }
        }
        rect.set(0, 0, 1, 1);
        v4Var.h(rect);
        v4Var.p(false);
        v4Var.j("");
    }
}
