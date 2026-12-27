// default package

import android.graphics.Rect;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class eld extends ne4 {
    public final Rect o;
    public final /* synthetic */ gld p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eld(gld gldVar, gld gldVar2) {
        super(gldVar2);
        this.p = gldVar;
        this.o = new Rect();
    }

    @Override // ne4
    public final int g(float f, float f2) {
        int i;
        gld gldVar = this.p;
        int childCount = gldVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            zkd e = gldVar.e(i2);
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

    @Override // ne4
    public final void h(ArrayList arrayList) {
        gld gldVar = this.p;
        int childCount = gldVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            zkd e = gldVar.e(i);
            if (e.k > 0 && e.l > 0) {
                arrayList.add(Integer.valueOf(i));
            }
        }
    }

    @Override // ne4
    public final void l(int i, v4 v4Var) {
        Rect rect = this.o;
        if (i >= 0) {
            gld gldVar = this.p;
            if (i < gldVar.getChildCount()) {
                zkd e = gldVar.e(i);
                int i2 = e.p;
                int i3 = e.q;
                rect.set(i2, i3, e.k + i2, e.l + i3);
                v4Var.h(rect);
                v4Var.i("android.widget.TextView");
                v4Var.a.setEnabled(true);
                ykd ykdVar = e.b;
                CharSequence text = ykdVar != null ? ykdVar.getText() : null;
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
