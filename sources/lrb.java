// default package

import android.graphics.Rect;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class lrb extends v94 {
    public final Rect o;
    public final /* synthetic */ nrb p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lrb(nrb nrbVar, nrb nrbVar2) {
        super(nrbVar2);
        this.p = nrbVar;
        this.o = new Rect();
    }

    @Override // v94
    public final int g(float f, float f2) {
        int i;
        nrb nrbVar = this.p;
        int childCount = nrbVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            grb e = nrbVar.e(i2);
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

    @Override // v94
    public final void h(ArrayList arrayList) {
        nrb nrbVar = this.p;
        int childCount = nrbVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            grb e = nrbVar.e(i);
            if (e.k > 0 && e.l > 0) {
                arrayList.add(Integer.valueOf(i));
            }
        }
    }

    @Override // v94
    public final void l(int i, v4 v4Var) {
        Rect rect = this.o;
        if (i >= 0) {
            nrb nrbVar = this.p;
            if (i < nrbVar.getChildCount()) {
                grb e = nrbVar.e(i);
                int i2 = e.p;
                int i3 = e.q;
                rect.set(i2, i3, e.k + i2, e.l + i3);
                v4Var.h(rect);
                v4Var.i("android.widget.TextView");
                v4Var.a.setEnabled(true);
                frb frbVar = e.b;
                CharSequence text = frbVar != null ? frbVar.getText() : null;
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
