// default package

import android.graphics.Rect;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class mvb extends ia4 {
    public final Rect o;
    public final /* synthetic */ ovb p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mvb(ovb ovbVar, ovb ovbVar2) {
        super(ovbVar2);
        this.p = ovbVar;
        this.o = new Rect();
    }

    @Override // ia4
    public final int g(float f, float f2) {
        int i;
        ovb ovbVar = this.p;
        int childCount = ovbVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            hvb e = ovbVar.e(i2);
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

    @Override // ia4
    public final void h(ArrayList arrayList) {
        ovb ovbVar = this.p;
        int childCount = ovbVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            hvb e = ovbVar.e(i);
            if (e.k > 0 && e.l > 0) {
                arrayList.add(Integer.valueOf(i));
            }
        }
    }

    @Override // ia4
    public final void l(int i, v4 v4Var) {
        Rect rect = this.o;
        if (i >= 0) {
            ovb ovbVar = this.p;
            if (i < ovbVar.getChildCount()) {
                hvb e = ovbVar.e(i);
                int i2 = e.p;
                int i3 = e.q;
                rect.set(i2, i3, e.k + i2, e.l + i3);
                v4Var.h(rect);
                v4Var.i("android.widget.TextView");
                v4Var.a.setEnabled(true);
                gvb gvbVar = e.b;
                CharSequence text = gvbVar != null ? gvbVar.getText() : null;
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
