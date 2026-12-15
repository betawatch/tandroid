// default package

import android.graphics.Rect;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class tsb extends ia4 {
    public final Rect o;
    public final /* synthetic */ vsb p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tsb(vsb vsbVar, vsb vsbVar2) {
        super(vsbVar2);
        this.p = vsbVar;
        this.o = new Rect();
    }

    @Override // ia4
    public final int g(float f, float f2) {
        int i;
        vsb vsbVar = this.p;
        int childCount = vsbVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            osb e = vsbVar.e(i2);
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
        vsb vsbVar = this.p;
        int childCount = vsbVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            osb e = vsbVar.e(i);
            if (e.k > 0 && e.l > 0) {
                arrayList.add(Integer.valueOf(i));
            }
        }
    }

    @Override // ia4
    public final void l(int i, v4 v4Var) {
        Rect rect = this.o;
        if (i >= 0) {
            vsb vsbVar = this.p;
            if (i < vsbVar.getChildCount()) {
                osb e = vsbVar.e(i);
                int i2 = e.p;
                int i3 = e.q;
                rect.set(i2, i3, e.k + i2, e.l + i3);
                v4Var.h(rect);
                v4Var.i("android.widget.TextView");
                v4Var.a.setEnabled(true);
                nsb nsbVar = e.b;
                CharSequence text = nsbVar != null ? nsbVar.getText() : null;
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
