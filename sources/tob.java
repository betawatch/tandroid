// default package

import android.graphics.Rect;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class tob extends n94 {
    public final Rect o;
    public final /* synthetic */ vob p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tob(vob vobVar, vob vobVar2) {
        super(vobVar2);
        this.p = vobVar;
        this.o = new Rect();
    }

    @Override // n94
    public final int g(float f, float f2) {
        int i;
        vob vobVar = this.p;
        int childCount = vobVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            oob e = vobVar.e(i2);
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

    @Override // n94
    public final void h(ArrayList arrayList) {
        vob vobVar = this.p;
        int childCount = vobVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            oob e = vobVar.e(i);
            if (e.k > 0 && e.l > 0) {
                arrayList.add(Integer.valueOf(i));
            }
        }
    }

    @Override // n94
    public final void l(int i, v4 v4Var) {
        Rect rect = this.o;
        if (i >= 0) {
            vob vobVar = this.p;
            if (i < vobVar.getChildCount()) {
                oob e = vobVar.e(i);
                int i2 = e.p;
                int i3 = e.q;
                rect.set(i2, i3, e.k + i2, e.l + i3);
                v4Var.h(rect);
                v4Var.i("android.widget.TextView");
                v4Var.a.setEnabled(true);
                nob nobVar = e.b;
                CharSequence text = nobVar != null ? nobVar.getText() : null;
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
